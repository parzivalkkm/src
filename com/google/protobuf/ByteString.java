// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteString.java

package com.google.protobuf;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            NioByteString, Internal, RopeByteString, TextFormatEscaper, 
//            Android, ByteOutput, CodedInputStream, Utf8, 
//            CodedOutputStream

public abstract class ByteString
    implements Iterable, Serializable
{
    private static final class BoundedByteString extends LiteralByteString
    {

        public byte byteAt(int index)
        {
            checkIndex(index, size());
            return bytes[bytesOffset + index];
        }

        byte internalByteAt(int index)
        {
            return bytes[bytesOffset + index];
        }

        public int size()
        {
            return bytesLength;
        }

        protected int getOffsetIntoBytes()
        {
            return bytesOffset;
        }

        protected void copyToInternal(byte target[], int sourceOffset, int targetOffset, int numberToCopy)
        {
            System.arraycopy(bytes, getOffsetIntoBytes() + sourceOffset, target, targetOffset, numberToCopy);
        }

        Object writeReplace()
        {
            return ByteString.wrap(toByteArray());
        }

        private void readObject(ObjectInputStream in)
            throws IOException
        {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        private final int bytesOffset;
        private final int bytesLength;
        private static final long serialVersionUID = 1L;

        BoundedByteString(byte bytes[], int offset, int length)
        {
            super(bytes);
            checkRange(offset, offset + length, bytes.length);
            bytesOffset = offset;
            bytesLength = length;
        }
    }

    private static class LiteralByteString extends LeafByteString
    {

        public byte byteAt(int index)
        {
            return bytes[index];
        }

        byte internalByteAt(int index)
        {
            return bytes[index];
        }

        public int size()
        {
            return bytes.length;
        }

        public final ByteString substring(int beginIndex, int endIndex)
        {
            int length = checkRange(beginIndex, endIndex, size());
            if(length == 0)
                return ByteString.EMPTY;
            else
                return new BoundedByteString(bytes, getOffsetIntoBytes() + beginIndex, length);
        }

        protected void copyToInternal(byte target[], int sourceOffset, int targetOffset, int numberToCopy)
        {
            System.arraycopy(bytes, sourceOffset, target, targetOffset, numberToCopy);
        }

        public final void copyTo(ByteBuffer target)
        {
            target.put(bytes, getOffsetIntoBytes(), size());
        }

        public final ByteBuffer asReadOnlyByteBuffer()
        {
            return ByteBuffer.wrap(bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        public final List asReadOnlyByteBufferList()
        {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        public final void writeTo(OutputStream outputStream)
            throws IOException
        {
            outputStream.write(toByteArray());
        }

        final void writeToInternal(OutputStream outputStream, int sourceOffset, int numberToWrite)
            throws IOException
        {
            outputStream.write(bytes, getOffsetIntoBytes() + sourceOffset, numberToWrite);
        }

        final void writeTo(ByteOutput output)
            throws IOException
        {
            output.writeLazy(bytes, getOffsetIntoBytes(), size());
        }

        protected final String toStringInternal(Charset charset)
        {
            return new String(bytes, getOffsetIntoBytes(), size(), charset);
        }

        public final boolean isValidUtf8()
        {
            int offset = getOffsetIntoBytes();
            return Utf8.isValidUtf8(bytes, offset, offset + size());
        }

        protected final int partialIsValidUtf8(int state, int offset, int length)
        {
            int index = getOffsetIntoBytes() + offset;
            return Utf8.partialIsValidUtf8(state, bytes, index, index + length);
        }

        public final boolean equals(Object other)
        {
            if(other == this)
                return true;
            if(!(other instanceof ByteString))
                return false;
            if(size() != ((ByteString)other).size())
                return false;
            if(size() == 0)
                return true;
            if(other instanceof LiteralByteString)
            {
                LiteralByteString otherAsLiteral = (LiteralByteString)other;
                int thisHash = peekCachedHashCode();
                int thatHash = otherAsLiteral.peekCachedHashCode();
                if(thisHash != 0 && thatHash != 0 && thisHash != thatHash)
                    return false;
                else
                    return equalsRange((LiteralByteString)other, 0, size());
            } else
            {
                return other.equals(this);
            }
        }

        final boolean equalsRange(ByteString other, int offset, int length)
        {
            if(length > other.size())
                throw new IllegalArgumentException((new StringBuilder()).append("Length too large: ").append(length).append(size()).toString());
            if(offset + length > other.size())
                throw new IllegalArgumentException((new StringBuilder()).append("Ran off end of other: ").append(offset).append(", ").append(length).append(", ").append(other.size()).toString());
            if(other instanceof LiteralByteString)
            {
                LiteralByteString lbsOther = (LiteralByteString)other;
                byte thisBytes[] = bytes;
                byte otherBytes[] = lbsOther.bytes;
                int thisLimit = getOffsetIntoBytes() + length;
                int thisIndex = getOffsetIntoBytes();
                for(int otherIndex = lbsOther.getOffsetIntoBytes() + offset; thisIndex < thisLimit; otherIndex++)
                {
                    if(thisBytes[thisIndex] != otherBytes[otherIndex])
                        return false;
                    thisIndex++;
                }

                return true;
            } else
            {
                return other.substring(offset, offset + length).equals(substring(0, length));
            }
        }

        protected final int partialHash(int h, int offset, int length)
        {
            return Internal.partialHash(h, bytes, getOffsetIntoBytes() + offset, length);
        }

        public final InputStream newInput()
        {
            return new ByteArrayInputStream(bytes, getOffsetIntoBytes(), size());
        }

        public final CodedInputStream newCodedInput()
        {
            return CodedInputStream.newInstance(bytes, getOffsetIntoBytes(), size(), true);
        }

        protected int getOffsetIntoBytes()
        {
            return 0;
        }

        private static final long serialVersionUID = 1L;
        protected final byte bytes[];

        LiteralByteString(byte bytes[])
        {
            if(bytes == null)
            {
                throw new NullPointerException();
            } else
            {
                this.bytes = bytes;
                return;
            }
        }
    }

    static final class CodedBuilder
    {

        public ByteString build()
        {
            output.checkNoSpaceLeft();
            return new LiteralByteString(buffer);
        }

        public CodedOutputStream getCodedOutput()
        {
            return output;
        }

        private final CodedOutputStream output;
        private final byte buffer[];

        private CodedBuilder(int size)
        {
            buffer = new byte[size];
            output = CodedOutputStream.newInstance(buffer);
        }

    }

    public static final class Output extends OutputStream
    {

        public synchronized void write(int b)
        {
            if(bufferPos == buffer.length)
                flushFullBuffer(1);
            buffer[bufferPos++] = (byte)b;
        }

        public synchronized void write(byte b[], int offset, int length)
        {
            if(length <= buffer.length - bufferPos)
            {
                System.arraycopy(b, offset, buffer, bufferPos, length);
                bufferPos += length;
            } else
            {
                int copySize = buffer.length - bufferPos;
                System.arraycopy(b, offset, buffer, bufferPos, copySize);
                offset += copySize;
                length -= copySize;
                flushFullBuffer(length);
                System.arraycopy(b, offset, buffer, 0, length);
                bufferPos = length;
            }
        }

        public synchronized ByteString toByteString()
        {
            flushLastBuffer();
            return ByteString.copyFrom(flushedBuffers);
        }

        private byte[] copyArray(byte buffer[], int length)
        {
            byte result[] = new byte[length];
            System.arraycopy(buffer, 0, result, 0, Math.min(buffer.length, length));
            return result;
        }

        public void writeTo(OutputStream out)
            throws IOException
        {
            ByteString cachedFlushBuffers[];
            byte cachedBuffer[];
            int cachedBufferPos;
            synchronized(this)
            {
                cachedFlushBuffers = (ByteString[])flushedBuffers.toArray(new ByteString[flushedBuffers.size()]);
                cachedBuffer = buffer;
                cachedBufferPos = bufferPos;
            }
            ByteString abytestring[] = cachedFlushBuffers;
            int i = abytestring.length;
            for(int j = 0; j < i; j++)
            {
                ByteString byteString = abytestring[j];
                byteString.writeTo(out);
            }

            out.write(copyArray(cachedBuffer, cachedBufferPos));
        }

        public synchronized int size()
        {
            return flushedBuffersTotalBytes + bufferPos;
        }

        public synchronized void reset()
        {
            flushedBuffers.clear();
            flushedBuffersTotalBytes = 0;
            bufferPos = 0;
        }

        public String toString()
        {
            return String.format("<ByteString.Output@%s size=%d>", new Object[] {
                Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())
            });
        }

        private void flushFullBuffer(int minSize)
        {
            flushedBuffers.add(new LiteralByteString(buffer));
            flushedBuffersTotalBytes += buffer.length;
            int newSize = Math.max(initialCapacity, Math.max(minSize, flushedBuffersTotalBytes >>> 1));
            buffer = new byte[newSize];
            bufferPos = 0;
        }

        private void flushLastBuffer()
        {
            if(bufferPos < buffer.length)
            {
                if(bufferPos > 0)
                {
                    byte bufferCopy[] = copyArray(buffer, bufferPos);
                    flushedBuffers.add(new LiteralByteString(bufferCopy));
                }
            } else
            {
                flushedBuffers.add(new LiteralByteString(buffer));
                buffer = EMPTY_BYTE_ARRAY;
            }
            flushedBuffersTotalBytes += bufferPos;
            bufferPos = 0;
        }

        private static final byte EMPTY_BYTE_ARRAY[] = new byte[0];
        private final int initialCapacity;
        private final ArrayList flushedBuffers;
        private int flushedBuffersTotalBytes;
        private byte buffer[];
        private int bufferPos;


        Output(int initialCapacity)
        {
            if(initialCapacity < 0)
            {
                throw new IllegalArgumentException("Buffer size < 0");
            } else
            {
                this.initialCapacity = initialCapacity;
                flushedBuffers = new ArrayList();
                buffer = new byte[initialCapacity];
                return;
            }
        }
    }

    static abstract class LeafByteString extends ByteString
    {

        protected final int getTreeDepth()
        {
            return 0;
        }

        protected final boolean isBalanced()
        {
            return true;
        }

        void writeToReverse(ByteOutput byteOutput)
            throws IOException
        {
            writeTo(byteOutput);
        }

        abstract boolean equalsRange(ByteString bytestring, int i, int j);

        public volatile Iterator iterator()
        {
            return iterator();
        }

        LeafByteString()
        {
        }
    }

    static abstract class AbstractByteIterator
        implements ByteIterator
    {

        public final Byte next()
        {
            return Byte.valueOf(nextByte());
        }

        public final void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        AbstractByteIterator()
        {
        }
    }

    public static interface ByteIterator
        extends Iterator
    {

        public abstract byte nextByte();
    }

    private static final class ArraysByteArrayCopier
        implements ByteArrayCopier
    {

        public byte[] copyFrom(byte bytes[], int offset, int size)
        {
            return Arrays.copyOfRange(bytes, offset, offset + size);
        }

        private ArraysByteArrayCopier()
        {
        }

    }

    private static final class SystemByteArrayCopier
        implements ByteArrayCopier
    {

        public byte[] copyFrom(byte bytes[], int offset, int size)
        {
            byte copy[] = new byte[size];
            System.arraycopy(bytes, offset, copy, 0, size);
            return copy;
        }

        private SystemByteArrayCopier()
        {
        }

    }

    private static interface ByteArrayCopier
    {

        public abstract byte[] copyFrom(byte abyte0[], int i, int j);
    }


    ByteString()
    {
        hash = 0;
    }

    public abstract byte byteAt(int i);

    abstract byte internalByteAt(int i);

    public ByteIterator iterator()
    {
        return new AbstractByteIterator() {

            public boolean hasNext()
            {
                return position < limit;
            }

            public byte nextByte()
            {
                int currentPos = position;
                if(currentPos >= limit)
                {
                    throw new NoSuchElementException();
                } else
                {
                    position = currentPos + 1;
                    return internalByteAt(currentPos);
                }
            }

            private int position;
            private final int limit;
            final ByteString this$0;

            
            {
                this.this$0 = ByteString.this;
                super();
                position = 0;
                limit = size();
            }
        }
;
    }

    public abstract int size();

    public final boolean isEmpty()
    {
        return size() == 0;
    }

    public static final ByteString empty()
    {
        return EMPTY;
    }

    private static int toInt(byte value)
    {
        return value & 0xff;
    }

    private static int hexDigit(char c)
    {
        if(c >= '0' && c <= '9')
            return c - 48;
        if(c >= 'A' && c <= 'F')
            return (c - 65) + 10;
        if(c >= 'a' && c <= 'f')
            return (c - 97) + 10;
        else
            return -1;
    }

    private static int extractHexDigit(String hexString, int index)
    {
        int digit = hexDigit(hexString.charAt(index));
        if(digit == -1)
            throw new NumberFormatException((new StringBuilder()).append("Invalid hexString ").append(hexString).append(" must only contain [0-9a-fA-F] but contained ").append(hexString.charAt(index)).append(" at index ").append(index).toString());
        else
            return digit;
    }

    public static Comparator unsignedLexicographicalComparator()
    {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    public final ByteString substring(int beginIndex)
    {
        return substring(beginIndex, size());
    }

    public abstract ByteString substring(int i, int j);

    public final boolean startsWith(ByteString prefix)
    {
        return size() >= prefix.size() && substring(0, prefix.size()).equals(prefix);
    }

    public final boolean endsWith(ByteString suffix)
    {
        return size() >= suffix.size() && substring(size() - suffix.size()).equals(suffix);
    }

    public static ByteString fromHex(String hexString)
    {
        if(hexString.length() % 2 != 0)
            throw new NumberFormatException((new StringBuilder()).append("Invalid hexString ").append(hexString).append(" of length ").append(hexString.length()).append(" must be even.").toString());
        byte bytes[] = new byte[hexString.length() / 2];
        for(int i = 0; i < bytes.length; i++)
        {
            int d1 = extractHexDigit(hexString, 2 * i);
            int d2 = extractHexDigit(hexString, 2 * i + 1);
            bytes[i] = (byte)(d1 << 4 | d2);
        }

        return new LiteralByteString(bytes);
    }

    public static ByteString copyFrom(byte bytes[], int offset, int size)
    {
        checkRange(offset, offset + size, bytes.length);
        return new LiteralByteString(byteArrayCopier.copyFrom(bytes, offset, size));
    }

    public static ByteString copyFrom(byte bytes[])
    {
        return copyFrom(bytes, 0, bytes.length);
    }

    static ByteString wrap(ByteBuffer buffer)
    {
        if(buffer.hasArray())
        {
            int offset = buffer.arrayOffset();
            return wrap(buffer.array(), offset + buffer.position(), buffer.remaining());
        } else
        {
            return new NioByteString(buffer);
        }
    }

    static ByteString wrap(byte bytes[])
    {
        return new LiteralByteString(bytes);
    }

    static ByteString wrap(byte bytes[], int offset, int length)
    {
        return new BoundedByteString(bytes, offset, length);
    }

    public static ByteString copyFrom(ByteBuffer bytes, int size)
    {
        checkRange(0, size, bytes.remaining());
        byte copy[] = new byte[size];
        bytes.get(copy);
        return new LiteralByteString(copy);
    }

    public static ByteString copyFrom(ByteBuffer bytes)
    {
        return copyFrom(bytes, bytes.remaining());
    }

    public static ByteString copyFrom(String text, String charsetName)
        throws UnsupportedEncodingException
    {
        return new LiteralByteString(text.getBytes(charsetName));
    }

    public static ByteString copyFrom(String text, Charset charset)
    {
        return new LiteralByteString(text.getBytes(charset));
    }

    public static ByteString copyFromUtf8(String text)
    {
        return new LiteralByteString(text.getBytes(Internal.UTF_8));
    }

    public static ByteString readFrom(InputStream streamToDrain)
        throws IOException
    {
        return readFrom(streamToDrain, 256, 8192);
    }

    public static ByteString readFrom(InputStream streamToDrain, int chunkSize)
        throws IOException
    {
        return readFrom(streamToDrain, chunkSize, chunkSize);
    }

    public static ByteString readFrom(InputStream streamToDrain, int minChunkSize, int maxChunkSize)
        throws IOException
    {
        Collection results = new ArrayList();
        int chunkSize = minChunkSize;
        do
        {
            ByteString chunk = readChunk(streamToDrain, chunkSize);
            if(chunk != null)
            {
                results.add(chunk);
                chunkSize = Math.min(chunkSize * 2, maxChunkSize);
            } else
            {
                return copyFrom(results);
            }
        } while(true);
    }

    private static ByteString readChunk(InputStream in, int chunkSize)
        throws IOException
    {
        byte buf[] = new byte[chunkSize];
        int bytesRead = 0;
        do
        {
            if(bytesRead >= chunkSize)
                break;
            int count = in.read(buf, bytesRead, chunkSize - bytesRead);
            if(count == -1)
                break;
            bytesRead += count;
        } while(true);
        if(bytesRead == 0)
            return null;
        else
            return copyFrom(buf, 0, bytesRead);
    }

    public final ByteString concat(ByteString other)
    {
        if(0x7fffffff - size() < other.size())
            throw new IllegalArgumentException((new StringBuilder()).append("ByteString would be too long: ").append(size()).append("+").append(other.size()).toString());
        else
            return RopeByteString.concatenate(this, other);
    }

    public static ByteString copyFrom(Iterable byteStrings)
    {
        int size;
        if(!(byteStrings instanceof Collection))
        {
            int tempSize = 0;
            for(Iterator iter = byteStrings.iterator(); iter.hasNext();)
            {
                iter.next();
                tempSize++;
            }

            size = tempSize;
        } else
        {
            size = ((Collection)byteStrings).size();
        }
        if(size == 0)
            return EMPTY;
        else
            return balancedConcat(byteStrings.iterator(), size);
    }

    private static ByteString balancedConcat(Iterator iterator, int length)
    {
        if(length < 1)
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", new Object[] {
                Integer.valueOf(length)
            }));
        ByteString result;
        if(length == 1)
        {
            result = (ByteString)iterator.next();
        } else
        {
            int halfLength = length >>> 1;
            ByteString left = balancedConcat(iterator, halfLength);
            ByteString right = balancedConcat(iterator, length - halfLength);
            result = left.concat(right);
        }
        return result;
    }

    public void copyTo(byte target[], int offset)
    {
        copyTo(target, 0, offset, size());
    }

    /**
     * @deprecated Method copyTo is deprecated
     */

    public final void copyTo(byte target[], int sourceOffset, int targetOffset, int numberToCopy)
    {
        checkRange(sourceOffset, sourceOffset + numberToCopy, size());
        checkRange(targetOffset, targetOffset + numberToCopy, target.length);
        if(numberToCopy > 0)
            copyToInternal(target, sourceOffset, targetOffset, numberToCopy);
    }

    protected abstract void copyToInternal(byte abyte0[], int i, int j, int k);

    public abstract void copyTo(ByteBuffer bytebuffer);

    public final byte[] toByteArray()
    {
        int size = size();
        if(size == 0)
        {
            return Internal.EMPTY_BYTE_ARRAY;
        } else
        {
            byte result[] = new byte[size];
            copyToInternal(result, 0, 0, size);
            return result;
        }
    }

    public abstract void writeTo(OutputStream outputstream)
        throws IOException;

    final void writeTo(OutputStream out, int sourceOffset, int numberToWrite)
        throws IOException
    {
        checkRange(sourceOffset, sourceOffset + numberToWrite, size());
        if(numberToWrite > 0)
            writeToInternal(out, sourceOffset, numberToWrite);
    }

    abstract void writeToInternal(OutputStream outputstream, int i, int j)
        throws IOException;

    abstract void writeTo(ByteOutput byteoutput)
        throws IOException;

    abstract void writeToReverse(ByteOutput byteoutput)
        throws IOException;

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List asReadOnlyByteBufferList();

    public final String toString(String charsetName)
        throws UnsupportedEncodingException
    {
        try
        {
            return toString(Charset.forName(charsetName));
        }
        catch(UnsupportedCharsetException e)
        {
            UnsupportedEncodingException exception = new UnsupportedEncodingException(charsetName);
            exception.initCause(e);
            throw exception;
        }
    }

    public final String toString(Charset charset)
    {
        return size() != 0 ? toStringInternal(charset) : "";
    }

    protected abstract String toStringInternal(Charset charset);

    public final String toStringUtf8()
    {
        return toString(Internal.UTF_8);
    }

    public abstract boolean isValidUtf8();

    protected abstract int partialIsValidUtf8(int i, int j, int k);

    public abstract boolean equals(Object obj);

    public final int hashCode()
    {
        int h = hash;
        if(h == 0)
        {
            int size = size();
            h = partialHash(size, 0, size);
            if(h == 0)
                h = 1;
            hash = h;
        }
        return h;
    }

    public abstract InputStream newInput();

    public abstract CodedInputStream newCodedInput();

    public static Output newOutput(int initialCapacity)
    {
        return new Output(initialCapacity);
    }

    public static Output newOutput()
    {
        return new Output(128);
    }

    static CodedBuilder newCodedBuilder(int size)
    {
        return new CodedBuilder(size);
    }

    protected abstract int getTreeDepth();

    protected abstract boolean isBalanced();

    protected final int peekCachedHashCode()
    {
        return hash;
    }

    protected abstract int partialHash(int i, int j, int k);

    static void checkIndex(int index, int size)
    {
        if((index | size - (index + 1)) < 0)
        {
            if(index < 0)
                throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Index < 0: ").append(index).toString());
            else
                throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Index > length: ").append(index).append(", ").append(size).toString());
        } else
        {
            return;
        }
    }

    static int checkRange(int startIndex, int endIndex, int size)
    {
        int length = endIndex - startIndex;
        if((startIndex | endIndex | length | size - endIndex) < 0)
        {
            if(startIndex < 0)
                throw new IndexOutOfBoundsException((new StringBuilder()).append("Beginning index: ").append(startIndex).append(" < 0").toString());
            if(endIndex < startIndex)
                throw new IndexOutOfBoundsException((new StringBuilder()).append("Beginning index larger than ending index: ").append(startIndex).append(", ").append(endIndex).toString());
            else
                throw new IndexOutOfBoundsException((new StringBuilder()).append("End index: ").append(endIndex).append(" >= ").append(size).toString());
        } else
        {
            return length;
        }
    }

    public final String toString()
    {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", new Object[] {
            Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), truncateAndEscapeForDisplay()
        });
    }

    private String truncateAndEscapeForDisplay()
    {
        int limit = 50;
        return size() > 50 ? (new StringBuilder()).append(TextFormatEscaper.escapeBytes(substring(0, 47))).append("...").toString() : TextFormatEscaper.escapeBytes(this);
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    static final int CONCATENATE_BY_COPY_SIZE = 128;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    public static final ByteString EMPTY;
    private static final ByteArrayCopier byteArrayCopier = Android.isOnAndroidDevice() ? new SystemByteArrayCopier() : new ArraysByteArrayCopier();
    private int hash;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new Comparator() {

        public int compare(ByteString former, ByteString latter)
        {
            ByteIterator formerBytes = former.iterator();
            for(ByteIterator latterBytes = latter.iterator(); formerBytes.hasNext() && latterBytes.hasNext();)
            {
                int result = Integer.valueOf(ByteString.toInt(formerBytes.nextByte())).compareTo(Integer.valueOf(ByteString.toInt(latterBytes.nextByte())));
                if(result != 0)
                    return result;
            }

            return Integer.valueOf(former.size()).compareTo(Integer.valueOf(latter.size()));
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((ByteString)obj, (ByteString)obj1);
        }

    }
;

    static 
    {
        EMPTY = new LiteralByteString(Internal.EMPTY_BYTE_ARRAY);
    }

}
