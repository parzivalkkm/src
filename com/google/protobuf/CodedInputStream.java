// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodedInputStream.java

package com.google.protobuf;

import java.io.*;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            IterableByteBufferInputStream, InvalidProtocolBufferException, Internal, MessageLite, 
//            CodedInputStreamReader, CodedOutputStream, ExtensionRegistryLite, Parser, 
//            ByteString, WireFormat, UnsafeUtil, Utf8

public abstract class CodedInputStream
{
    private static final class IterableDirectByteBufferDecoder extends CodedInputStream
    {

        private void getNextByteBuffer()
            throws InvalidProtocolBufferException
        {
            if(!iterator.hasNext())
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                tryGetNextByteBuffer();
                return;
            }
        }

        private void tryGetNextByteBuffer()
        {
            currentByteBuffer = (ByteBuffer)iterator.next();
            totalBytesRead += (int)(currentByteBufferPos - currentByteBufferStartPos);
            currentByteBufferPos = currentByteBuffer.position();
            currentByteBufferStartPos = currentByteBufferPos;
            currentByteBufferLimit = currentByteBuffer.limit();
            currentAddress = UnsafeUtil.addressOffset(currentByteBuffer);
            currentByteBufferPos += currentAddress;
            currentByteBufferStartPos += currentAddress;
            currentByteBufferLimit += currentAddress;
        }

        public int readTag()
            throws IOException
        {
            if(isAtEnd())
            {
                lastTag = 0;
                return 0;
            }
            lastTag = readRawVarint32();
            if(WireFormat.getTagFieldNumber(lastTag) == 0)
                throw InvalidProtocolBufferException.invalidTag();
            else
                return lastTag;
        }

        public void checkLastTagWas(int value)
            throws InvalidProtocolBufferException
        {
            if(lastTag != value)
                throw InvalidProtocolBufferException.invalidEndTag();
            else
                return;
        }

        public int getLastTag()
        {
            return lastTag;
        }

        public boolean skipField(int tag)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                skipRawVarint();
                return true;

            case 1: // '\001'
                skipRawBytes(8);
                return true;

            case 2: // '\002'
                skipRawBytes(readRawVarint32());
                return true;

            case 3: // '\003'
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4));
                return true;

            case 4: // '\004'
                return false;

            case 5: // '\005'
                skipRawBytes(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public boolean skipField(int tag, CodedOutputStream output)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
            {
                long value = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(value);
                return true;
            }

            case 1: // '\001'
            {
                long value = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(value);
                return true;
            }

            case 2: // '\002'
            {
                ByteString value = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(value);
                return true;
            }

            case 3: // '\003'
            {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int endtag = WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeUInt32NoTag(endtag);
                return true;
            }

            case 4: // '\004'
            {
                return false;
            }

            case 5: // '\005'
            {
                int value = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(value);
                return true;
            }
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public void skipMessage()
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag));
        }

        public void skipMessage(CodedOutputStream output)
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag, output));
        }

        public double readDouble()
            throws IOException
        {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        public float readFloat()
            throws IOException
        {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        public long readUInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public long readInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public int readInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public long readFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public boolean readBool()
            throws IOException
        {
            return readRawVarint64() != 0L;
        }

        public String readString()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && (long)size <= currentByteBufferLimit - currentByteBufferPos)
            {
                byte bytes[] = new byte[size];
                UnsafeUtil.copyMemory(currentByteBufferPos, bytes, 0L, size);
                String result = new String(bytes, Internal.UTF_8);
                currentByteBufferPos += size;
                return result;
            }
            if(size > 0 && size <= remaining())
            {
                byte bytes[] = new byte[size];
                readRawBytesTo(bytes, 0, size);
                String result = new String(bytes, Internal.UTF_8);
                return result;
            }
            if(size == 0)
                return "";
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public String readStringRequireUtf8()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && (long)size <= currentByteBufferLimit - currentByteBufferPos)
            {
                int bufferPos = (int)(currentByteBufferPos - currentByteBufferStartPos);
                String result = Utf8.decodeUtf8(currentByteBuffer, bufferPos, size);
                currentByteBufferPos += size;
                return result;
            }
            if(size >= 0 && size <= remaining())
            {
                byte bytes[] = new byte[size];
                readRawBytesTo(bytes, 0, size);
                return Utf8.decodeUtf8(bytes, 0, size);
            }
            if(size == 0)
                return "";
            if(size <= 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public void readGroup(int fieldNumber, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
        }

        public MessageLite readGroup(int fieldNumber, Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
            return result;
        }

        /**
         * @deprecated Method readUnknownGroup is deprecated
         */

        public void readUnknownGroup(int fieldNumber, MessageLite.Builder builder)
            throws IOException
        {
            readGroup(fieldNumber, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return;
            }
        }

        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return result;
            }
        }

        public ByteString readBytes()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && (long)size <= currentByteBufferLimit - currentByteBufferPos)
                if(immutable && enableAliasing)
                {
                    int idx = (int)(currentByteBufferPos - currentAddress);
                    ByteString result = ByteString.wrap(slice(idx, idx + size));
                    currentByteBufferPos += size;
                    return result;
                } else
                {
                    byte bytes[] = new byte[size];
                    UnsafeUtil.copyMemory(currentByteBufferPos, bytes, 0L, size);
                    currentByteBufferPos += size;
                    return ByteString.wrap(bytes);
                }
            if(size > 0 && size <= remaining())
                if(immutable && enableAliasing)
                {
                    ArrayList byteStrings = new ArrayList();
                    for(int l = size; l > 0;)
                    {
                        if(currentRemaining() == 0L)
                            getNextByteBuffer();
                        int bytesToCopy = Math.min(l, (int)currentRemaining());
                        int idx = (int)(currentByteBufferPos - currentAddress);
                        byteStrings.add(ByteString.wrap(slice(idx, idx + bytesToCopy)));
                        l -= bytesToCopy;
                        currentByteBufferPos += bytesToCopy;
                    }

                    return ByteString.copyFrom(byteStrings);
                } else
                {
                    byte temp[] = new byte[size];
                    readRawBytesTo(temp, 0, size);
                    return ByteString.wrap(temp);
                }
            if(size == 0)
                return ByteString.EMPTY;
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public byte[] readByteArray()
            throws IOException
        {
            return readRawBytes(readRawVarint32());
        }

        public ByteBuffer readByteBuffer()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && (long)size <= currentRemaining())
                if(!immutable && enableAliasing)
                {
                    currentByteBufferPos += size;
                    return slice((int)(currentByteBufferPos - currentAddress - (long)size), (int)(currentByteBufferPos - currentAddress));
                } else
                {
                    byte bytes[] = new byte[size];
                    UnsafeUtil.copyMemory(currentByteBufferPos, bytes, 0L, size);
                    currentByteBufferPos += size;
                    return ByteBuffer.wrap(bytes);
                }
            if(size > 0 && size <= remaining())
            {
                byte temp[] = new byte[size];
                readRawBytesTo(temp, 0, size);
                return ByteBuffer.wrap(temp);
            }
            if(size == 0)
                return Internal.EMPTY_BYTE_BUFFER;
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public int readUInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readEnum()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readSFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public long readSFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readSInt32()
            throws IOException
        {
            return decodeZigZag32(readRawVarint32());
        }

        public long readSInt64()
            throws IOException
        {
            return decodeZigZag64(readRawVarint64());
        }

        public int readRawVarint32()
            throws IOException
        {
label0:
            {
                long tempPos = currentByteBufferPos;
                if(currentByteBufferLimit == currentByteBufferPos)
                    break label0;
                int x;
                if((x = UnsafeUtil.getByte(tempPos++)) >= 0)
                {
                    currentByteBufferPos++;
                    return x;
                }
                if(currentByteBufferLimit - currentByteBufferPos < 10L)
                    break label0;
                if((x ^= UnsafeUtil.getByte(tempPos++) << 7) < 0)
                    x ^= 0xffffff80;
                else
                if((x ^= UnsafeUtil.getByte(tempPos++) << 14) >= 0)
                    x ^= 0x3f80;
                else
                if((x ^= UnsafeUtil.getByte(tempPos++) << 21) < 0)
                {
                    x ^= 0xffe03f80;
                } else
                {
                    int y = UnsafeUtil.getByte(tempPos++);
                    x ^= y << 28;
                    x ^= 0xfe03f80;
                    if(y < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0)
                        break label0;
                }
                currentByteBufferPos = tempPos;
                return x;
            }
            return (int)readRawVarint64SlowPath();
        }

        public long readRawVarint64()
            throws IOException
        {
label0:
            {
                long tempPos = currentByteBufferPos;
                if(currentByteBufferLimit == currentByteBufferPos)
                    break label0;
                int y;
                if((y = UnsafeUtil.getByte(tempPos++)) >= 0)
                {
                    currentByteBufferPos++;
                    return (long)y;
                }
                if(currentByteBufferLimit - currentByteBufferPos < 10L)
                    break label0;
                long x;
                if((y ^= UnsafeUtil.getByte(tempPos++) << 7) < 0)
                    x = y ^ 0xffffff80;
                else
                if((y ^= UnsafeUtil.getByte(tempPos++) << 14) >= 0)
                    x = y ^ 0x3f80;
                else
                if((y ^= UnsafeUtil.getByte(tempPos++) << 21) < 0)
                    x = y ^ 0xffe03f80;
                else
                if((x = (long)y ^ (long)UnsafeUtil.getByte(tempPos++) << 28) >= 0L)
                    x ^= 0xfe03f80L;
                else
                if((x ^= (long)UnsafeUtil.getByte(tempPos++) << 35) < 0L)
                    x ^= 0xfffffff80fe03f80L;
                else
                if((x ^= (long)UnsafeUtil.getByte(tempPos++) << 42) >= 0L)
                    x ^= 0x3f80fe03f80L;
                else
                if((x ^= (long)UnsafeUtil.getByte(tempPos++) << 49) < 0L)
                {
                    x ^= 0xfffe03f80fe03f80L;
                } else
                {
                    x ^= (long)UnsafeUtil.getByte(tempPos++) << 56;
                    x ^= 0xfe03f80fe03f80L;
                    if(x < 0L && (long)UnsafeUtil.getByte(tempPos++) < 0L)
                        break label0;
                }
                currentByteBufferPos = tempPos;
                return x;
            }
            return readRawVarint64SlowPath();
        }

        long readRawVarint64SlowPath()
            throws IOException
        {
            long result = 0L;
            for(int shift = 0; shift < 64; shift += 7)
            {
                byte b = readRawByte();
                result |= (long)(b & 0x7f) << shift;
                if((b & 0x80) == 0)
                    return result;
            }

            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int readRawLittleEndian32()
            throws IOException
        {
            if(currentRemaining() >= 4L)
            {
                long tempPos = currentByteBufferPos;
                currentByteBufferPos += 4L;
                return UnsafeUtil.getByte(tempPos) & 0xff | (UnsafeUtil.getByte(tempPos + 1L) & 0xff) << 8 | (UnsafeUtil.getByte(tempPos + 2L) & 0xff) << 16 | (UnsafeUtil.getByte(tempPos + 3L) & 0xff) << 24;
            } else
            {
                return readRawByte() & 0xff | (readRawByte() & 0xff) << 8 | (readRawByte() & 0xff) << 16 | (readRawByte() & 0xff) << 24;
            }
        }

        public long readRawLittleEndian64()
            throws IOException
        {
            if(currentRemaining() >= 8L)
            {
                long tempPos = currentByteBufferPos;
                currentByteBufferPos += 8L;
                return (long)UnsafeUtil.getByte(tempPos) & 255L | ((long)UnsafeUtil.getByte(tempPos + 1L) & 255L) << 8 | ((long)UnsafeUtil.getByte(tempPos + 2L) & 255L) << 16 | ((long)UnsafeUtil.getByte(tempPos + 3L) & 255L) << 24 | ((long)UnsafeUtil.getByte(tempPos + 4L) & 255L) << 32 | ((long)UnsafeUtil.getByte(tempPos + 5L) & 255L) << 40 | ((long)UnsafeUtil.getByte(tempPos + 6L) & 255L) << 48 | ((long)UnsafeUtil.getByte(tempPos + 7L) & 255L) << 56;
            } else
            {
                return (long)readRawByte() & 255L | ((long)readRawByte() & 255L) << 8 | ((long)readRawByte() & 255L) << 16 | ((long)readRawByte() & 255L) << 24 | ((long)readRawByte() & 255L) << 32 | ((long)readRawByte() & 255L) << 40 | ((long)readRawByte() & 255L) << 48 | ((long)readRawByte() & 255L) << 56;
            }
        }

        public void enableAliasing(boolean enabled)
        {
            enableAliasing = enabled;
        }

        public void resetSizeCounter()
        {
            startOffset = (int)(((long)totalBytesRead + currentByteBufferPos) - currentByteBufferStartPos);
        }

        public int pushLimit(int byteLimit)
            throws InvalidProtocolBufferException
        {
            if(byteLimit < 0)
                throw InvalidProtocolBufferException.negativeSize();
            byteLimit += getTotalBytesRead();
            int oldLimit = currentLimit;
            if(byteLimit > oldLimit)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                currentLimit = byteLimit;
                recomputeBufferSizeAfterLimit();
                return oldLimit;
            }
        }

        private void recomputeBufferSizeAfterLimit()
        {
            totalBufferSize += bufferSizeAfterCurrentLimit;
            int bufferEnd = totalBufferSize - startOffset;
            if(bufferEnd > currentLimit)
            {
                bufferSizeAfterCurrentLimit = bufferEnd - currentLimit;
                totalBufferSize -= bufferSizeAfterCurrentLimit;
            } else
            {
                bufferSizeAfterCurrentLimit = 0;
            }
        }

        public void popLimit(int oldLimit)
        {
            currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        public int getBytesUntilLimit()
        {
            if(currentLimit == 0x7fffffff)
                return -1;
            else
                return currentLimit - getTotalBytesRead();
        }

        public boolean isAtEnd()
            throws IOException
        {
            return ((long)totalBytesRead + currentByteBufferPos) - currentByteBufferStartPos == (long)totalBufferSize;
        }

        public int getTotalBytesRead()
        {
            return (int)(((long)(totalBytesRead - startOffset) + currentByteBufferPos) - currentByteBufferStartPos);
        }

        public byte readRawByte()
            throws IOException
        {
            if(currentRemaining() == 0L)
                getNextByteBuffer();
            return UnsafeUtil.getByte(currentByteBufferPos++);
        }

        public byte[] readRawBytes(int length)
            throws IOException
        {
            if(length >= 0 && (long)length <= currentRemaining())
            {
                byte bytes[] = new byte[length];
                UnsafeUtil.copyMemory(currentByteBufferPos, bytes, 0L, length);
                currentByteBufferPos += length;
                return bytes;
            }
            if(length >= 0 && length <= remaining())
            {
                byte bytes[] = new byte[length];
                readRawBytesTo(bytes, 0, length);
                return bytes;
            }
            if(length <= 0)
            {
                if(length == 0)
                    return Internal.EMPTY_BYTE_ARRAY;
                else
                    throw InvalidProtocolBufferException.negativeSize();
            } else
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void readRawBytesTo(byte bytes[], int offset, int length)
            throws IOException
        {
            if(length >= 0 && length <= remaining())
            {
                for(int l = length; l > 0;)
                {
                    if(currentRemaining() == 0L)
                        getNextByteBuffer();
                    int bytesToCopy = Math.min(l, (int)currentRemaining());
                    UnsafeUtil.copyMemory(currentByteBufferPos, bytes, (length - l) + offset, bytesToCopy);
                    l -= bytesToCopy;
                    currentByteBufferPos += bytesToCopy;
                }

                return;
            }
            if(length <= 0)
            {
                if(length == 0)
                    return;
                else
                    throw InvalidProtocolBufferException.negativeSize();
            } else
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public void skipRawBytes(int length)
            throws IOException
        {
            if(length >= 0 && (long)length <= ((long)(totalBufferSize - totalBytesRead) - currentByteBufferPos) + currentByteBufferStartPos)
            {
                for(int l = length; l > 0;)
                {
                    if(currentRemaining() == 0L)
                        getNextByteBuffer();
                    int rl = Math.min(l, (int)currentRemaining());
                    l -= rl;
                    currentByteBufferPos += rl;
                }

                return;
            }
            if(length < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        private void skipRawVarint()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(readRawByte() >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        private int remaining()
        {
            return (int)(((long)(totalBufferSize - totalBytesRead) - currentByteBufferPos) + currentByteBufferStartPos);
        }

        private long currentRemaining()
        {
            return currentByteBufferLimit - currentByteBufferPos;
        }

        private ByteBuffer slice(int begin, int end)
            throws IOException
        {
            int prevPos;
            int prevLimit;
            Buffer asBuffer;
            prevPos = currentByteBuffer.position();
            prevLimit = currentByteBuffer.limit();
            asBuffer = currentByteBuffer;
            ByteBuffer bytebuffer;
            try
            {
                asBuffer.position(begin);
                asBuffer.limit(end);
                bytebuffer = currentByteBuffer.slice();
            }
            catch(IllegalArgumentException e)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            asBuffer.position(prevPos);
            asBuffer.limit(prevLimit);
            return bytebuffer;
            Exception exception;
            exception;
            asBuffer.position(prevPos);
            asBuffer.limit(prevLimit);
            throw exception;
        }

        private final Iterable input;
        private final Iterator iterator;
        private ByteBuffer currentByteBuffer;
        private final boolean immutable;
        private boolean enableAliasing;
        private int totalBufferSize;
        private int bufferSizeAfterCurrentLimit;
        private int currentLimit;
        private int lastTag;
        private int totalBytesRead;
        private int startOffset;
        private long currentByteBufferPos;
        private long currentByteBufferStartPos;
        private long currentAddress;
        private long currentByteBufferLimit;

        private IterableDirectByteBufferDecoder(Iterable inputBufs, int size, boolean immutableFlag)
        {
            currentLimit = 0x7fffffff;
            totalBufferSize = size;
            input = inputBufs;
            iterator = input.iterator();
            immutable = immutableFlag;
            startOffset = totalBytesRead = 0;
            if(size == 0)
            {
                currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
                currentByteBufferPos = 0L;
                currentByteBufferStartPos = 0L;
                currentByteBufferLimit = 0L;
                currentAddress = 0L;
            } else
            {
                tryGetNextByteBuffer();
            }
        }

    }

    private static final class StreamDecoder extends CodedInputStream
    {
        private static interface RefillCallback
        {

            public abstract void onRefill();
        }

        private class SkippedDataSink
            implements RefillCallback
        {

            public void onRefill()
            {
                if(byteArrayStream == null)
                    byteArrayStream = new ByteArrayOutputStream();
                byteArrayStream.write(buffer, lastPos, pos - lastPos);
                lastPos = 0;
            }

            ByteBuffer getSkippedData()
            {
                if(byteArrayStream == null)
                {
                    return ByteBuffer.wrap(buffer, lastPos, pos - lastPos);
                } else
                {
                    byteArrayStream.write(buffer, lastPos, pos);
                    return ByteBuffer.wrap(byteArrayStream.toByteArray());
                }
            }

            private int lastPos;
            private ByteArrayOutputStream byteArrayStream;
            final StreamDecoder this$0;

            private SkippedDataSink()
            {
                this$0 = StreamDecoder.this;
                super();
                lastPos = pos;
            }
        }


        private static int read(InputStream input, byte data[], int offset, int length)
            throws IOException
        {
            try
            {
                return input.read(data, offset, length);
            }
            catch(InvalidProtocolBufferException e)
            {
                e.setThrownFromInputStream();
                throw e;
            }
        }

        private static long skip(InputStream input, long length)
            throws IOException
        {
            try
            {
                return input.skip(length);
            }
            catch(InvalidProtocolBufferException e)
            {
                e.setThrownFromInputStream();
                throw e;
            }
        }

        private static int available(InputStream input)
            throws IOException
        {
            try
            {
                return input.available();
            }
            catch(InvalidProtocolBufferException e)
            {
                e.setThrownFromInputStream();
                throw e;
            }
        }

        public int readTag()
            throws IOException
        {
            if(isAtEnd())
            {
                lastTag = 0;
                return 0;
            }
            lastTag = readRawVarint32();
            if(WireFormat.getTagFieldNumber(lastTag) == 0)
                throw InvalidProtocolBufferException.invalidTag();
            else
                return lastTag;
        }

        public void checkLastTagWas(int value)
            throws InvalidProtocolBufferException
        {
            if(lastTag != value)
                throw InvalidProtocolBufferException.invalidEndTag();
            else
                return;
        }

        public int getLastTag()
        {
            return lastTag;
        }

        public boolean skipField(int tag)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                skipRawVarint();
                return true;

            case 1: // '\001'
                skipRawBytes(8);
                return true;

            case 2: // '\002'
                skipRawBytes(readRawVarint32());
                return true;

            case 3: // '\003'
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4));
                return true;

            case 4: // '\004'
                return false;

            case 5: // '\005'
                skipRawBytes(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public boolean skipField(int tag, CodedOutputStream output)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
            {
                long value = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(value);
                return true;
            }

            case 1: // '\001'
            {
                long value = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(value);
                return true;
            }

            case 2: // '\002'
            {
                ByteString value = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(value);
                return true;
            }

            case 3: // '\003'
            {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int endtag = WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeUInt32NoTag(endtag);
                return true;
            }

            case 4: // '\004'
            {
                return false;
            }

            case 5: // '\005'
            {
                int value = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(value);
                return true;
            }
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public void skipMessage()
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag));
        }

        public void skipMessage(CodedOutputStream output)
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag, output));
        }

        public double readDouble()
            throws IOException
        {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        public float readFloat()
            throws IOException
        {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        public long readUInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public long readInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public int readInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public long readFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public boolean readBool()
            throws IOException
        {
            return readRawVarint64() != 0L;
        }

        public String readString()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= bufferSize - pos)
            {
                String result = new String(buffer, pos, size, Internal.UTF_8);
                pos += size;
                return result;
            }
            if(size == 0)
                return "";
            if(size <= bufferSize)
            {
                refillBuffer(size);
                String result = new String(buffer, pos, size, Internal.UTF_8);
                pos += size;
                return result;
            } else
            {
                return new String(readRawBytesSlowPath(size, false), Internal.UTF_8);
            }
        }

        public String readStringRequireUtf8()
            throws IOException
        {
            int size = readRawVarint32();
            int oldPos = pos;
            byte bytes[];
            int tempPos;
            if(size <= bufferSize - oldPos && size > 0)
            {
                bytes = buffer;
                pos = oldPos + size;
                tempPos = oldPos;
            } else
            {
                if(size == 0)
                    return "";
                if(size <= bufferSize)
                {
                    refillBuffer(size);
                    bytes = buffer;
                    tempPos = 0;
                    pos = tempPos + size;
                } else
                {
                    bytes = readRawBytesSlowPath(size, false);
                    tempPos = 0;
                }
            }
            return Utf8.decodeUtf8(bytes, tempPos, size);
        }

        public void readGroup(int fieldNumber, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
        }

        public MessageLite readGroup(int fieldNumber, Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
            return result;
        }

        /**
         * @deprecated Method readUnknownGroup is deprecated
         */

        public void readUnknownGroup(int fieldNumber, MessageLite.Builder builder)
            throws IOException
        {
            readGroup(fieldNumber, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return;
            }
        }

        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return result;
            }
        }

        public ByteString readBytes()
            throws IOException
        {
            int size = readRawVarint32();
            if(size <= bufferSize - pos && size > 0)
            {
                ByteString result = ByteString.copyFrom(buffer, pos, size);
                pos += size;
                return result;
            }
            if(size == 0)
                return ByteString.EMPTY;
            else
                return readBytesSlowPath(size);
        }

        public byte[] readByteArray()
            throws IOException
        {
            int size = readRawVarint32();
            if(size <= bufferSize - pos && size > 0)
            {
                byte result[] = Arrays.copyOfRange(buffer, pos, pos + size);
                pos += size;
                return result;
            } else
            {
                return readRawBytesSlowPath(size, false);
            }
        }

        public ByteBuffer readByteBuffer()
            throws IOException
        {
            int size = readRawVarint32();
            if(size <= bufferSize - pos && size > 0)
            {
                ByteBuffer result = ByteBuffer.wrap(Arrays.copyOfRange(buffer, pos, pos + size));
                pos += size;
                return result;
            }
            if(size == 0)
                return Internal.EMPTY_BYTE_BUFFER;
            else
                return ByteBuffer.wrap(readRawBytesSlowPath(size, true));
        }

        public int readUInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readEnum()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readSFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public long readSFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readSInt32()
            throws IOException
        {
            return decodeZigZag32(readRawVarint32());
        }

        public long readSInt64()
            throws IOException
        {
            return decodeZigZag64(readRawVarint64());
        }

        public int readRawVarint32()
            throws IOException
        {
label0:
            {
                int tempPos = pos;
                if(bufferSize == tempPos)
                    break label0;
                byte buffer[] = this.buffer;
                int x;
                if((x = buffer[tempPos++]) >= 0)
                {
                    pos = tempPos;
                    return x;
                }
                if(bufferSize - tempPos < 9)
                    break label0;
                if((x ^= buffer[tempPos++] << 7) < 0)
                    x ^= 0xffffff80;
                else
                if((x ^= buffer[tempPos++] << 14) >= 0)
                    x ^= 0x3f80;
                else
                if((x ^= buffer[tempPos++] << 21) < 0)
                {
                    x ^= 0xffe03f80;
                } else
                {
                    int y = buffer[tempPos++];
                    x ^= y << 28;
                    x ^= 0xfe03f80;
                    if(y < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0)
                        break label0;
                }
                pos = tempPos;
                return x;
            }
            return (int)readRawVarint64SlowPath();
        }

        private void skipRawVarint()
            throws IOException
        {
            if(bufferSize - pos >= 10)
                skipRawVarintFastPath();
            else
                skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(buffer[pos++] >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(readRawByte() >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        public long readRawVarint64()
            throws IOException
        {
label0:
            {
                int tempPos = pos;
                if(bufferSize == tempPos)
                    break label0;
                byte buffer[] = this.buffer;
                int y;
                if((y = buffer[tempPos++]) >= 0)
                {
                    pos = tempPos;
                    return (long)y;
                }
                if(bufferSize - tempPos < 9)
                    break label0;
                long x;
                if((y ^= buffer[tempPos++] << 7) < 0)
                    x = y ^ 0xffffff80;
                else
                if((y ^= buffer[tempPos++] << 14) >= 0)
                    x = y ^ 0x3f80;
                else
                if((y ^= buffer[tempPos++] << 21) < 0)
                    x = y ^ 0xffe03f80;
                else
                if((x = (long)y ^ (long)buffer[tempPos++] << 28) >= 0L)
                    x ^= 0xfe03f80L;
                else
                if((x ^= (long)buffer[tempPos++] << 35) < 0L)
                    x ^= 0xfffffff80fe03f80L;
                else
                if((x ^= (long)buffer[tempPos++] << 42) >= 0L)
                    x ^= 0x3f80fe03f80L;
                else
                if((x ^= (long)buffer[tempPos++] << 49) < 0L)
                {
                    x ^= 0xfffe03f80fe03f80L;
                } else
                {
                    x ^= (long)buffer[tempPos++] << 56;
                    x ^= 0xfe03f80fe03f80L;
                    if(x < 0L && (long)buffer[tempPos++] < 0L)
                        break label0;
                }
                pos = tempPos;
                return x;
            }
            return readRawVarint64SlowPath();
        }

        long readRawVarint64SlowPath()
            throws IOException
        {
            long result = 0L;
            for(int shift = 0; shift < 64; shift += 7)
            {
                byte b = readRawByte();
                result |= (long)(b & 0x7f) << shift;
                if((b & 0x80) == 0)
                    return result;
            }

            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int readRawLittleEndian32()
            throws IOException
        {
            int tempPos = pos;
            if(bufferSize - tempPos < 4)
            {
                refillBuffer(4);
                tempPos = pos;
            }
            byte buffer[] = this.buffer;
            pos = tempPos + 4;
            return buffer[tempPos] & 0xff | (buffer[tempPos + 1] & 0xff) << 8 | (buffer[tempPos + 2] & 0xff) << 16 | (buffer[tempPos + 3] & 0xff) << 24;
        }

        public long readRawLittleEndian64()
            throws IOException
        {
            int tempPos = pos;
            if(bufferSize - tempPos < 8)
            {
                refillBuffer(8);
                tempPos = pos;
            }
            byte buffer[] = this.buffer;
            pos = tempPos + 8;
            return (long)buffer[tempPos] & 255L | ((long)buffer[tempPos + 1] & 255L) << 8 | ((long)buffer[tempPos + 2] & 255L) << 16 | ((long)buffer[tempPos + 3] & 255L) << 24 | ((long)buffer[tempPos + 4] & 255L) << 32 | ((long)buffer[tempPos + 5] & 255L) << 40 | ((long)buffer[tempPos + 6] & 255L) << 48 | ((long)buffer[tempPos + 7] & 255L) << 56;
        }

        public void enableAliasing(boolean flag)
        {
        }

        public void resetSizeCounter()
        {
            totalBytesRetired = -pos;
        }

        public int pushLimit(int byteLimit)
            throws InvalidProtocolBufferException
        {
            if(byteLimit < 0)
                throw InvalidProtocolBufferException.negativeSize();
            byteLimit += totalBytesRetired + pos;
            int oldLimit = currentLimit;
            if(byteLimit > oldLimit)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                currentLimit = byteLimit;
                recomputeBufferSizeAfterLimit();
                return oldLimit;
            }
        }

        private void recomputeBufferSizeAfterLimit()
        {
            bufferSize += bufferSizeAfterLimit;
            int bufferEnd = totalBytesRetired + bufferSize;
            if(bufferEnd > currentLimit)
            {
                bufferSizeAfterLimit = bufferEnd - currentLimit;
                bufferSize -= bufferSizeAfterLimit;
            } else
            {
                bufferSizeAfterLimit = 0;
            }
        }

        public void popLimit(int oldLimit)
        {
            currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        public int getBytesUntilLimit()
        {
            if(currentLimit == 0x7fffffff)
            {
                return -1;
            } else
            {
                int currentAbsolutePosition = totalBytesRetired + pos;
                return currentLimit - currentAbsolutePosition;
            }
        }

        public boolean isAtEnd()
            throws IOException
        {
            return pos == bufferSize && !tryRefillBuffer(1);
        }

        public int getTotalBytesRead()
        {
            return totalBytesRetired + pos;
        }

        private void refillBuffer(int n)
            throws IOException
        {
            if(!tryRefillBuffer(n))
            {
                if(n > sizeLimit - totalBytesRetired - pos)
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                else
                    throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                return;
            }
        }

        private boolean tryRefillBuffer(int n)
            throws IOException
        {
            if(pos + n <= bufferSize)
                throw new IllegalStateException((new StringBuilder()).append("refillBuffer() called when ").append(n).append(" bytes were already available in buffer").toString());
            if(n > sizeLimit - totalBytesRetired - pos)
                return false;
            if(totalBytesRetired + pos + n > currentLimit)
                return false;
            if(refillCallback != null)
                refillCallback.onRefill();
            int tempPos = pos;
            if(tempPos > 0)
            {
                if(bufferSize > tempPos)
                    System.arraycopy(buffer, tempPos, buffer, 0, bufferSize - tempPos);
                totalBytesRetired += tempPos;
                bufferSize -= tempPos;
                pos = 0;
            }
            int bytesRead = read(input, buffer, bufferSize, Math.min(buffer.length - bufferSize, sizeLimit - totalBytesRetired - bufferSize));
            if(bytesRead == 0 || bytesRead < -1 || bytesRead > buffer.length)
                throw new IllegalStateException((new StringBuilder()).append(input.getClass()).append("#read(byte[]) returned invalid result: ").append(bytesRead).append("\nThe InputStream implementation is buggy.").toString());
            if(bytesRead > 0)
            {
                bufferSize += bytesRead;
                recomputeBufferSizeAfterLimit();
                return bufferSize < n ? tryRefillBuffer(n) : true;
            } else
            {
                return false;
            }
        }

        public byte readRawByte()
            throws IOException
        {
            if(pos == bufferSize)
                refillBuffer(1);
            return buffer[pos++];
        }

        public byte[] readRawBytes(int size)
            throws IOException
        {
            int tempPos = pos;
            if(size <= bufferSize - tempPos && size > 0)
            {
                pos = tempPos + size;
                return Arrays.copyOfRange(buffer, tempPos, tempPos + size);
            } else
            {
                return readRawBytesSlowPath(size, false);
            }
        }

        private byte[] readRawBytesSlowPath(int size, boolean ensureNoLeakedReferences)
            throws IOException
        {
            byte result[] = readRawBytesSlowPathOneChunk(size);
            if(result != null)
                return ensureNoLeakedReferences ? (byte[])result.clone() : result;
            int originalBufferPos = pos;
            int bufferedBytes = bufferSize - pos;
            totalBytesRetired += bufferSize;
            pos = 0;
            bufferSize = 0;
            int sizeLeft = size - bufferedBytes;
            List chunks = readRawBytesSlowPathRemainingChunks(sizeLeft);
            byte bytes[] = new byte[size];
            System.arraycopy(buffer, originalBufferPos, bytes, 0, bufferedBytes);
            int tempPos = bufferedBytes;
            for(Iterator iterator = chunks.iterator(); iterator.hasNext();)
            {
                byte chunk[] = (byte[])iterator.next();
                System.arraycopy(chunk, 0, bytes, tempPos, chunk.length);
                tempPos += chunk.length;
            }

            return bytes;
        }

        private byte[] readRawBytesSlowPathOneChunk(int size)
            throws IOException
        {
            if(size == 0)
                return Internal.EMPTY_BYTE_ARRAY;
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            int currentMessageSize = totalBytesRetired + pos + size;
            if(currentMessageSize - sizeLimit > 0)
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            if(currentMessageSize > currentLimit)
            {
                skipRawBytes(currentLimit - totalBytesRetired - pos);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int bufferedBytes = bufferSize - pos;
            int sizeLeft = size - bufferedBytes;
            if(sizeLeft < 4096 || sizeLeft <= available(input))
            {
                byte bytes[] = new byte[size];
                System.arraycopy(buffer, pos, bytes, 0, bufferedBytes);
                totalBytesRetired += bufferSize;
                pos = 0;
                bufferSize = 0;
                int n;
                for(int tempPos = bufferedBytes; tempPos < bytes.length; tempPos += n)
                {
                    n = read(input, bytes, tempPos, size - tempPos);
                    if(n == -1)
                        throw InvalidProtocolBufferException.truncatedMessage();
                    totalBytesRetired += n;
                }

                return bytes;
            } else
            {
                return null;
            }
        }

        private List readRawBytesSlowPathRemainingChunks(int sizeLeft)
            throws IOException
        {
            List chunks = new ArrayList();
            while(sizeLeft > 0) 
            {
                byte chunk[] = new byte[Math.min(sizeLeft, 4096)];
                int n;
                for(int tempPos = 0; tempPos < chunk.length; tempPos += n)
                {
                    n = input.read(chunk, tempPos, chunk.length - tempPos);
                    if(n == -1)
                        throw InvalidProtocolBufferException.truncatedMessage();
                    totalBytesRetired += n;
                }

                sizeLeft -= chunk.length;
                chunks.add(chunk);
            }
            return chunks;
        }

        private ByteString readBytesSlowPath(int size)
            throws IOException
        {
            byte result[] = readRawBytesSlowPathOneChunk(size);
            if(result != null)
                return ByteString.copyFrom(result);
            int originalBufferPos = pos;
            int bufferedBytes = bufferSize - pos;
            totalBytesRetired += bufferSize;
            pos = 0;
            bufferSize = 0;
            int sizeLeft = size - bufferedBytes;
            List chunks = readRawBytesSlowPathRemainingChunks(sizeLeft);
            byte bytes[] = new byte[size];
            System.arraycopy(buffer, originalBufferPos, bytes, 0, bufferedBytes);
            int tempPos = bufferedBytes;
            for(Iterator iterator = chunks.iterator(); iterator.hasNext();)
            {
                byte chunk[] = (byte[])iterator.next();
                System.arraycopy(chunk, 0, bytes, tempPos, chunk.length);
                tempPos += chunk.length;
            }

            return ByteString.wrap(bytes);
        }

        public void skipRawBytes(int size)
            throws IOException
        {
            if(size <= bufferSize - pos && size >= 0)
                pos += size;
            else
                skipRawBytesSlowPath(size);
        }

        private void skipRawBytesSlowPath(int size)
            throws IOException
        {
            int totalSkipped;
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            if(totalBytesRetired + pos + size > currentLimit)
            {
                skipRawBytes(currentLimit - totalBytesRetired - pos);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            totalSkipped = 0;
            if(refillCallback != null)
                break MISSING_BLOCK_LABEL_223;
            totalBytesRetired += pos;
            totalSkipped = bufferSize - pos;
            bufferSize = 0;
            pos = 0;
            do
            {
                if(totalSkipped >= size)
                    break;
                int toSkip = size - totalSkipped;
                long skipped = skip(input, toSkip);
                if(skipped < 0L || skipped > (long)toSkip)
                    throw new IllegalStateException((new StringBuilder()).append(input.getClass()).append("#skip returned invalid result: ").append(skipped).append("\nThe InputStream implementation is buggy.").toString());
                if(skipped == 0L)
                    break;
                totalSkipped += (int)skipped;
            } while(true);
            totalBytesRetired += totalSkipped;
            recomputeBufferSizeAfterLimit();
            break MISSING_BLOCK_LABEL_223;
            Exception exception;
            exception;
            totalBytesRetired += totalSkipped;
            recomputeBufferSizeAfterLimit();
            throw exception;
            if(totalSkipped < size)
            {
                int tempPos = bufferSize - pos;
                pos = bufferSize;
                refillBuffer(1);
                while(size - tempPos > bufferSize) 
                {
                    tempPos += bufferSize;
                    pos = bufferSize;
                    refillBuffer(1);
                }
                pos = size - tempPos;
            }
            return;
        }

        private final InputStream input;
        private final byte buffer[];
        private int bufferSize;
        private int bufferSizeAfterLimit;
        private int pos;
        private int lastTag;
        private int totalBytesRetired;
        private int currentLimit;
        private RefillCallback refillCallback;



        private StreamDecoder(InputStream input, int bufferSize)
        {
            currentLimit = 0x7fffffff;
            refillCallback = null;
            Internal.checkNotNull(input, "input");
            this.input = input;
            buffer = new byte[bufferSize];
            this.bufferSize = 0;
            pos = 0;
            totalBytesRetired = 0;
        }

    }

    private static final class UnsafeDirectNioDecoder extends CodedInputStream
    {

        static boolean isSupported()
        {
            return UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        public int readTag()
            throws IOException
        {
            if(isAtEnd())
            {
                lastTag = 0;
                return 0;
            }
            lastTag = readRawVarint32();
            if(WireFormat.getTagFieldNumber(lastTag) == 0)
                throw InvalidProtocolBufferException.invalidTag();
            else
                return lastTag;
        }

        public void checkLastTagWas(int value)
            throws InvalidProtocolBufferException
        {
            if(lastTag != value)
                throw InvalidProtocolBufferException.invalidEndTag();
            else
                return;
        }

        public int getLastTag()
        {
            return lastTag;
        }

        public boolean skipField(int tag)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                skipRawVarint();
                return true;

            case 1: // '\001'
                skipRawBytes(8);
                return true;

            case 2: // '\002'
                skipRawBytes(readRawVarint32());
                return true;

            case 3: // '\003'
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4));
                return true;

            case 4: // '\004'
                return false;

            case 5: // '\005'
                skipRawBytes(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public boolean skipField(int tag, CodedOutputStream output)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
            {
                long value = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(value);
                return true;
            }

            case 1: // '\001'
            {
                long value = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(value);
                return true;
            }

            case 2: // '\002'
            {
                ByteString value = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(value);
                return true;
            }

            case 3: // '\003'
            {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int endtag = WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeUInt32NoTag(endtag);
                return true;
            }

            case 4: // '\004'
            {
                return false;
            }

            case 5: // '\005'
            {
                int value = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(value);
                return true;
            }
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public void skipMessage()
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag));
        }

        public void skipMessage(CodedOutputStream output)
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag, output));
        }

        public double readDouble()
            throws IOException
        {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        public float readFloat()
            throws IOException
        {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        public long readUInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public long readInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public int readInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public long readFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public boolean readBool()
            throws IOException
        {
            return readRawVarint64() != 0L;
        }

        public String readString()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= remaining())
            {
                byte bytes[] = new byte[size];
                UnsafeUtil.copyMemory(pos, bytes, 0L, size);
                String result = new String(bytes, Internal.UTF_8);
                pos += size;
                return result;
            }
            if(size == 0)
                return "";
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public String readStringRequireUtf8()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= remaining())
            {
                int bufferPos = bufferPos(pos);
                String result = Utf8.decodeUtf8(buffer, bufferPos, size);
                pos += size;
                return result;
            }
            if(size == 0)
                return "";
            if(size <= 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public void readGroup(int fieldNumber, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
        }

        public MessageLite readGroup(int fieldNumber, Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
            return result;
        }

        /**
         * @deprecated Method readUnknownGroup is deprecated
         */

        public void readUnknownGroup(int fieldNumber, MessageLite.Builder builder)
            throws IOException
        {
            readGroup(fieldNumber, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return;
            }
        }

        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return result;
            }
        }

        public ByteString readBytes()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= remaining())
                if(immutable && enableAliasing)
                {
                    ByteBuffer result = slice(pos, pos + (long)size);
                    pos += size;
                    return ByteString.wrap(result);
                } else
                {
                    byte bytes[] = new byte[size];
                    UnsafeUtil.copyMemory(pos, bytes, 0L, size);
                    pos += size;
                    return ByteString.wrap(bytes);
                }
            if(size == 0)
                return ByteString.EMPTY;
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public byte[] readByteArray()
            throws IOException
        {
            return readRawBytes(readRawVarint32());
        }

        public ByteBuffer readByteBuffer()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= remaining())
                if(!immutable && enableAliasing)
                {
                    ByteBuffer result = slice(pos, pos + (long)size);
                    pos += size;
                    return result;
                } else
                {
                    byte bytes[] = new byte[size];
                    UnsafeUtil.copyMemory(pos, bytes, 0L, size);
                    pos += size;
                    return ByteBuffer.wrap(bytes);
                }
            if(size == 0)
                return Internal.EMPTY_BYTE_BUFFER;
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public int readUInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readEnum()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readSFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public long readSFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readSInt32()
            throws IOException
        {
            return decodeZigZag32(readRawVarint32());
        }

        public long readSInt64()
            throws IOException
        {
            return decodeZigZag64(readRawVarint64());
        }

        public int readRawVarint32()
            throws IOException
        {
label0:
            {
                long tempPos = pos;
                if(limit == tempPos)
                    break label0;
                int x;
                if((x = UnsafeUtil.getByte(tempPos++)) >= 0)
                {
                    pos = tempPos;
                    return x;
                }
                if(limit - tempPos < 9L)
                    break label0;
                if((x ^= UnsafeUtil.getByte(tempPos++) << 7) < 0)
                    x ^= 0xffffff80;
                else
                if((x ^= UnsafeUtil.getByte(tempPos++) << 14) >= 0)
                    x ^= 0x3f80;
                else
                if((x ^= UnsafeUtil.getByte(tempPos++) << 21) < 0)
                {
                    x ^= 0xffe03f80;
                } else
                {
                    int y = UnsafeUtil.getByte(tempPos++);
                    x ^= y << 28;
                    x ^= 0xfe03f80;
                    if(y < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0 && UnsafeUtil.getByte(tempPos++) < 0)
                        break label0;
                }
                pos = tempPos;
                return x;
            }
            return (int)readRawVarint64SlowPath();
        }

        private void skipRawVarint()
            throws IOException
        {
            if(remaining() >= 10)
                skipRawVarintFastPath();
            else
                skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(UnsafeUtil.getByte(pos++) >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(readRawByte() >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        public long readRawVarint64()
            throws IOException
        {
label0:
            {
                long tempPos = pos;
                if(limit == tempPos)
                    break label0;
                int y;
                if((y = UnsafeUtil.getByte(tempPos++)) >= 0)
                {
                    pos = tempPos;
                    return (long)y;
                }
                if(limit - tempPos < 9L)
                    break label0;
                long x;
                if((y ^= UnsafeUtil.getByte(tempPos++) << 7) < 0)
                    x = y ^ 0xffffff80;
                else
                if((y ^= UnsafeUtil.getByte(tempPos++) << 14) >= 0)
                    x = y ^ 0x3f80;
                else
                if((y ^= UnsafeUtil.getByte(tempPos++) << 21) < 0)
                    x = y ^ 0xffe03f80;
                else
                if((x = (long)y ^ (long)UnsafeUtil.getByte(tempPos++) << 28) >= 0L)
                    x ^= 0xfe03f80L;
                else
                if((x ^= (long)UnsafeUtil.getByte(tempPos++) << 35) < 0L)
                    x ^= 0xfffffff80fe03f80L;
                else
                if((x ^= (long)UnsafeUtil.getByte(tempPos++) << 42) >= 0L)
                    x ^= 0x3f80fe03f80L;
                else
                if((x ^= (long)UnsafeUtil.getByte(tempPos++) << 49) < 0L)
                {
                    x ^= 0xfffe03f80fe03f80L;
                } else
                {
                    x ^= (long)UnsafeUtil.getByte(tempPos++) << 56;
                    x ^= 0xfe03f80fe03f80L;
                    if(x < 0L && (long)UnsafeUtil.getByte(tempPos++) < 0L)
                        break label0;
                }
                pos = tempPos;
                return x;
            }
            return readRawVarint64SlowPath();
        }

        long readRawVarint64SlowPath()
            throws IOException
        {
            long result = 0L;
            for(int shift = 0; shift < 64; shift += 7)
            {
                byte b = readRawByte();
                result |= (long)(b & 0x7f) << shift;
                if((b & 0x80) == 0)
                    return result;
            }

            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int readRawLittleEndian32()
            throws IOException
        {
            long tempPos = pos;
            if(limit - tempPos < 4L)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                pos = tempPos + 4L;
                return UnsafeUtil.getByte(tempPos) & 0xff | (UnsafeUtil.getByte(tempPos + 1L) & 0xff) << 8 | (UnsafeUtil.getByte(tempPos + 2L) & 0xff) << 16 | (UnsafeUtil.getByte(tempPos + 3L) & 0xff) << 24;
            }
        }

        public long readRawLittleEndian64()
            throws IOException
        {
            long tempPos = pos;
            if(limit - tempPos < 8L)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                pos = tempPos + 8L;
                return (long)UnsafeUtil.getByte(tempPos) & 255L | ((long)UnsafeUtil.getByte(tempPos + 1L) & 255L) << 8 | ((long)UnsafeUtil.getByte(tempPos + 2L) & 255L) << 16 | ((long)UnsafeUtil.getByte(tempPos + 3L) & 255L) << 24 | ((long)UnsafeUtil.getByte(tempPos + 4L) & 255L) << 32 | ((long)UnsafeUtil.getByte(tempPos + 5L) & 255L) << 40 | ((long)UnsafeUtil.getByte(tempPos + 6L) & 255L) << 48 | ((long)UnsafeUtil.getByte(tempPos + 7L) & 255L) << 56;
            }
        }

        public void enableAliasing(boolean enabled)
        {
            enableAliasing = enabled;
        }

        public void resetSizeCounter()
        {
            startPos = pos;
        }

        public int pushLimit(int byteLimit)
            throws InvalidProtocolBufferException
        {
            if(byteLimit < 0)
                throw InvalidProtocolBufferException.negativeSize();
            byteLimit += getTotalBytesRead();
            int oldLimit = currentLimit;
            if(byteLimit > oldLimit)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                currentLimit = byteLimit;
                recomputeBufferSizeAfterLimit();
                return oldLimit;
            }
        }

        public void popLimit(int oldLimit)
        {
            currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        public int getBytesUntilLimit()
        {
            if(currentLimit == 0x7fffffff)
                return -1;
            else
                return currentLimit - getTotalBytesRead();
        }

        public boolean isAtEnd()
            throws IOException
        {
            return pos == limit;
        }

        public int getTotalBytesRead()
        {
            return (int)(pos - startPos);
        }

        public byte readRawByte()
            throws IOException
        {
            if(pos == limit)
                throw InvalidProtocolBufferException.truncatedMessage();
            else
                return UnsafeUtil.getByte(pos++);
        }

        public byte[] readRawBytes(int length)
            throws IOException
        {
            if(length >= 0 && length <= remaining())
            {
                byte bytes[] = new byte[length];
                slice(pos, pos + (long)length).get(bytes);
                pos += length;
                return bytes;
            }
            if(length <= 0)
            {
                if(length == 0)
                    return Internal.EMPTY_BYTE_ARRAY;
                else
                    throw InvalidProtocolBufferException.negativeSize();
            } else
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public void skipRawBytes(int length)
            throws IOException
        {
            if(length >= 0 && length <= remaining())
            {
                pos += length;
                return;
            }
            if(length < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        private void recomputeBufferSizeAfterLimit()
        {
            limit += bufferSizeAfterLimit;
            int bufferEnd = (int)(limit - startPos);
            if(bufferEnd > currentLimit)
            {
                bufferSizeAfterLimit = bufferEnd - currentLimit;
                limit -= bufferSizeAfterLimit;
            } else
            {
                bufferSizeAfterLimit = 0;
            }
        }

        private int remaining()
        {
            return (int)(limit - pos);
        }

        private int bufferPos(long pos)
        {
            return (int)(pos - address);
        }

        private ByteBuffer slice(long begin, long end)
            throws IOException
        {
            int prevPos;
            int prevLimit;
            Buffer asBuffer;
            prevPos = buffer.position();
            prevLimit = buffer.limit();
            asBuffer = buffer;
            ByteBuffer bytebuffer;
            try
            {
                asBuffer.position(bufferPos(begin));
                asBuffer.limit(bufferPos(end));
                bytebuffer = buffer.slice();
            }
            catch(IllegalArgumentException e)
            {
                InvalidProtocolBufferException ex = InvalidProtocolBufferException.truncatedMessage();
                ex.initCause(e);
                throw ex;
            }
            asBuffer.position(prevPos);
            asBuffer.limit(prevLimit);
            return bytebuffer;
            Exception exception;
            exception;
            asBuffer.position(prevPos);
            asBuffer.limit(prevLimit);
            throw exception;
        }

        private final ByteBuffer buffer;
        private final boolean immutable;
        private final long address;
        private long limit;
        private long pos;
        private long startPos;
        private int bufferSizeAfterLimit;
        private int lastTag;
        private boolean enableAliasing;
        private int currentLimit;

        private UnsafeDirectNioDecoder(ByteBuffer buffer, boolean immutable)
        {
            currentLimit = 0x7fffffff;
            this.buffer = buffer;
            address = UnsafeUtil.addressOffset(buffer);
            limit = address + (long)buffer.limit();
            pos = address + (long)buffer.position();
            startPos = pos;
            this.immutable = immutable;
        }

    }

    private static final class ArrayDecoder extends CodedInputStream
    {

        public int readTag()
            throws IOException
        {
            if(isAtEnd())
            {
                lastTag = 0;
                return 0;
            }
            lastTag = readRawVarint32();
            if(WireFormat.getTagFieldNumber(lastTag) == 0)
                throw InvalidProtocolBufferException.invalidTag();
            else
                return lastTag;
        }

        public void checkLastTagWas(int value)
            throws InvalidProtocolBufferException
        {
            if(lastTag != value)
                throw InvalidProtocolBufferException.invalidEndTag();
            else
                return;
        }

        public int getLastTag()
        {
            return lastTag;
        }

        public boolean skipField(int tag)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                skipRawVarint();
                return true;

            case 1: // '\001'
                skipRawBytes(8);
                return true;

            case 2: // '\002'
                skipRawBytes(readRawVarint32());
                return true;

            case 3: // '\003'
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4));
                return true;

            case 4: // '\004'
                return false;

            case 5: // '\005'
                skipRawBytes(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public boolean skipField(int tag, CodedOutputStream output)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
            {
                long value = readInt64();
                output.writeUInt32NoTag(tag);
                output.writeUInt64NoTag(value);
                return true;
            }

            case 1: // '\001'
            {
                long value = readRawLittleEndian64();
                output.writeUInt32NoTag(tag);
                output.writeFixed64NoTag(value);
                return true;
            }

            case 2: // '\002'
            {
                ByteString value = readBytes();
                output.writeUInt32NoTag(tag);
                output.writeBytesNoTag(value);
                return true;
            }

            case 3: // '\003'
            {
                output.writeUInt32NoTag(tag);
                skipMessage(output);
                int endtag = WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeUInt32NoTag(endtag);
                return true;
            }

            case 4: // '\004'
            {
                return false;
            }

            case 5: // '\005'
            {
                int value = readRawLittleEndian32();
                output.writeUInt32NoTag(tag);
                output.writeFixed32NoTag(value);
                return true;
            }
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public void skipMessage()
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag));
        }

        public void skipMessage(CodedOutputStream output)
            throws IOException
        {
            int tag;
            do
                tag = readTag();
            while(tag != 0 && skipField(tag, output));
        }

        public double readDouble()
            throws IOException
        {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        public float readFloat()
            throws IOException
        {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        public long readUInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public long readInt64()
            throws IOException
        {
            return readRawVarint64();
        }

        public int readInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public long readFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public boolean readBool()
            throws IOException
        {
            return readRawVarint64() != 0L;
        }

        public String readString()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= limit - pos)
            {
                String result = new String(buffer, pos, size, Internal.UTF_8);
                pos += size;
                return result;
            }
            if(size == 0)
                return "";
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public String readStringRequireUtf8()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= limit - pos)
            {
                String result = Utf8.decodeUtf8(buffer, pos, size);
                pos += size;
                return result;
            }
            if(size == 0)
                return "";
            if(size <= 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public void readGroup(int fieldNumber, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
        }

        public MessageLite readGroup(int fieldNumber, Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            checkRecursionLimit();
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            recursionDepth--;
            return result;
        }

        /**
         * @deprecated Method readUnknownGroup is deprecated
         */

        public void readUnknownGroup(int fieldNumber, MessageLite.Builder builder)
            throws IOException
        {
            readGroup(fieldNumber, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return;
            }
        }

        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int length = readRawVarint32();
            checkRecursionLimit();
            int oldLimit = pushLimit(length);
            recursionDepth++;
            MessageLite result = (MessageLite)parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            recursionDepth--;
            if(getBytesUntilLimit() != 0)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                popLimit(oldLimit);
                return result;
            }
        }

        public ByteString readBytes()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= limit - pos)
            {
                ByteString result = !immutable || !enableAliasing ? ByteString.copyFrom(buffer, pos, size) : ByteString.wrap(buffer, pos, size);
                pos += size;
                return result;
            }
            if(size == 0)
                return ByteString.EMPTY;
            else
                return ByteString.wrap(readRawBytes(size));
        }

        public byte[] readByteArray()
            throws IOException
        {
            int size = readRawVarint32();
            return readRawBytes(size);
        }

        public ByteBuffer readByteBuffer()
            throws IOException
        {
            int size = readRawVarint32();
            if(size > 0 && size <= limit - pos)
            {
                ByteBuffer result = immutable || !enableAliasing ? ByteBuffer.wrap(Arrays.copyOfRange(buffer, pos, pos + size)) : ByteBuffer.wrap(buffer, pos, size).slice();
                pos += size;
                return result;
            }
            if(size == 0)
                return Internal.EMPTY_BYTE_BUFFER;
            if(size < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        public int readUInt32()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readEnum()
            throws IOException
        {
            return readRawVarint32();
        }

        public int readSFixed32()
            throws IOException
        {
            return readRawLittleEndian32();
        }

        public long readSFixed64()
            throws IOException
        {
            return readRawLittleEndian64();
        }

        public int readSInt32()
            throws IOException
        {
            return decodeZigZag32(readRawVarint32());
        }

        public long readSInt64()
            throws IOException
        {
            return decodeZigZag64(readRawVarint64());
        }

        public int readRawVarint32()
            throws IOException
        {
label0:
            {
                int tempPos = pos;
                if(limit == tempPos)
                    break label0;
                byte buffer[] = this.buffer;
                int x;
                if((x = buffer[tempPos++]) >= 0)
                {
                    pos = tempPos;
                    return x;
                }
                if(limit - tempPos < 9)
                    break label0;
                if((x ^= buffer[tempPos++] << 7) < 0)
                    x ^= 0xffffff80;
                else
                if((x ^= buffer[tempPos++] << 14) >= 0)
                    x ^= 0x3f80;
                else
                if((x ^= buffer[tempPos++] << 21) < 0)
                {
                    x ^= 0xffe03f80;
                } else
                {
                    int y = buffer[tempPos++];
                    x ^= y << 28;
                    x ^= 0xfe03f80;
                    if(y < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0 && buffer[tempPos++] < 0)
                        break label0;
                }
                pos = tempPos;
                return x;
            }
            return (int)readRawVarint64SlowPath();
        }

        private void skipRawVarint()
            throws IOException
        {
            if(limit - pos >= 10)
                skipRawVarintFastPath();
            else
                skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(buffer[pos++] >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(readRawByte() >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        public long readRawVarint64()
            throws IOException
        {
label0:
            {
                int tempPos = pos;
                if(limit == tempPos)
                    break label0;
                byte buffer[] = this.buffer;
                int y;
                if((y = buffer[tempPos++]) >= 0)
                {
                    pos = tempPos;
                    return (long)y;
                }
                if(limit - tempPos < 9)
                    break label0;
                long x;
                if((y ^= buffer[tempPos++] << 7) < 0)
                    x = y ^ 0xffffff80;
                else
                if((y ^= buffer[tempPos++] << 14) >= 0)
                    x = y ^ 0x3f80;
                else
                if((y ^= buffer[tempPos++] << 21) < 0)
                    x = y ^ 0xffe03f80;
                else
                if((x = (long)y ^ (long)buffer[tempPos++] << 28) >= 0L)
                    x ^= 0xfe03f80L;
                else
                if((x ^= (long)buffer[tempPos++] << 35) < 0L)
                    x ^= 0xfffffff80fe03f80L;
                else
                if((x ^= (long)buffer[tempPos++] << 42) >= 0L)
                    x ^= 0x3f80fe03f80L;
                else
                if((x ^= (long)buffer[tempPos++] << 49) < 0L)
                {
                    x ^= 0xfffe03f80fe03f80L;
                } else
                {
                    x ^= (long)buffer[tempPos++] << 56;
                    x ^= 0xfe03f80fe03f80L;
                    if(x < 0L && (long)buffer[tempPos++] < 0L)
                        break label0;
                }
                pos = tempPos;
                return x;
            }
            return readRawVarint64SlowPath();
        }

        long readRawVarint64SlowPath()
            throws IOException
        {
            long result = 0L;
            for(int shift = 0; shift < 64; shift += 7)
            {
                byte b = readRawByte();
                result |= (long)(b & 0x7f) << shift;
                if((b & 0x80) == 0)
                    return result;
            }

            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int readRawLittleEndian32()
            throws IOException
        {
            int tempPos = pos;
            if(limit - tempPos < 4)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                byte buffer[] = this.buffer;
                pos = tempPos + 4;
                return buffer[tempPos] & 0xff | (buffer[tempPos + 1] & 0xff) << 8 | (buffer[tempPos + 2] & 0xff) << 16 | (buffer[tempPos + 3] & 0xff) << 24;
            }
        }

        public long readRawLittleEndian64()
            throws IOException
        {
            int tempPos = pos;
            if(limit - tempPos < 8)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                byte buffer[] = this.buffer;
                pos = tempPos + 8;
                return (long)buffer[tempPos] & 255L | ((long)buffer[tempPos + 1] & 255L) << 8 | ((long)buffer[tempPos + 2] & 255L) << 16 | ((long)buffer[tempPos + 3] & 255L) << 24 | ((long)buffer[tempPos + 4] & 255L) << 32 | ((long)buffer[tempPos + 5] & 255L) << 40 | ((long)buffer[tempPos + 6] & 255L) << 48 | ((long)buffer[tempPos + 7] & 255L) << 56;
            }
        }

        public void enableAliasing(boolean enabled)
        {
            enableAliasing = enabled;
        }

        public void resetSizeCounter()
        {
            startPos = pos;
        }

        public int pushLimit(int byteLimit)
            throws InvalidProtocolBufferException
        {
            if(byteLimit < 0)
                throw InvalidProtocolBufferException.negativeSize();
            byteLimit += getTotalBytesRead();
            if(byteLimit < 0)
                throw InvalidProtocolBufferException.parseFailure();
            int oldLimit = currentLimit;
            if(byteLimit > oldLimit)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else
            {
                currentLimit = byteLimit;
                recomputeBufferSizeAfterLimit();
                return oldLimit;
            }
        }

        private void recomputeBufferSizeAfterLimit()
        {
            limit += bufferSizeAfterLimit;
            int bufferEnd = limit - startPos;
            if(bufferEnd > currentLimit)
            {
                bufferSizeAfterLimit = bufferEnd - currentLimit;
                limit -= bufferSizeAfterLimit;
            } else
            {
                bufferSizeAfterLimit = 0;
            }
        }

        public void popLimit(int oldLimit)
        {
            currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        public int getBytesUntilLimit()
        {
            if(currentLimit == 0x7fffffff)
                return -1;
            else
                return currentLimit - getTotalBytesRead();
        }

        public boolean isAtEnd()
            throws IOException
        {
            return pos == limit;
        }

        public int getTotalBytesRead()
        {
            return pos - startPos;
        }

        public byte readRawByte()
            throws IOException
        {
            if(pos == limit)
                throw InvalidProtocolBufferException.truncatedMessage();
            else
                return buffer[pos++];
        }

        public byte[] readRawBytes(int length)
            throws IOException
        {
            if(length > 0 && length <= limit - pos)
            {
                int tempPos = pos;
                pos += length;
                return Arrays.copyOfRange(buffer, tempPos, pos);
            }
            if(length <= 0)
            {
                if(length == 0)
                    return Internal.EMPTY_BYTE_ARRAY;
                else
                    throw InvalidProtocolBufferException.negativeSize();
            } else
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public void skipRawBytes(int length)
            throws IOException
        {
            if(length >= 0 && length <= limit - pos)
            {
                pos += length;
                return;
            }
            if(length < 0)
                throw InvalidProtocolBufferException.negativeSize();
            else
                throw InvalidProtocolBufferException.truncatedMessage();
        }

        private final byte buffer[];
        private final boolean immutable;
        private int limit;
        private int bufferSizeAfterLimit;
        private int pos;
        private int startPos;
        private int lastTag;
        private boolean enableAliasing;
        private int currentLimit;

        private ArrayDecoder(byte buffer[], int offset, int len, boolean immutable)
        {
            currentLimit = 0x7fffffff;
            this.buffer = buffer;
            limit = offset + len;
            pos = offset;
            startPos = pos;
            this.immutable = immutable;
        }

    }


    public static CodedInputStream newInstance(InputStream input)
    {
        return newInstance(input, 4096);
    }

    public static CodedInputStream newInstance(InputStream input, int bufferSize)
    {
        if(bufferSize <= 0)
            throw new IllegalArgumentException("bufferSize must be > 0");
        if(input == null)
            return newInstance(Internal.EMPTY_BYTE_ARRAY);
        else
            return new StreamDecoder(input, bufferSize);
    }

    public static CodedInputStream newInstance(Iterable input)
    {
        if(!UnsafeDirectNioDecoder.isSupported())
            return newInstance(((InputStream) (new IterableByteBufferInputStream(input))));
        else
            return newInstance(input, false);
    }

    static CodedInputStream newInstance(Iterable bufs, boolean bufferIsImmutable)
    {
        int flag = 0;
        int totalSize = 0;
        for(Iterator iterator = bufs.iterator(); iterator.hasNext();)
        {
            ByteBuffer buf = (ByteBuffer)iterator.next();
            totalSize += buf.remaining();
            if(buf.hasArray())
                flag |= 1;
            else
            if(buf.isDirect())
                flag |= 2;
            else
                flag |= 4;
        }

        if(flag == 2)
            return new IterableDirectByteBufferDecoder(bufs, totalSize, bufferIsImmutable);
        else
            return newInstance(((InputStream) (new IterableByteBufferInputStream(bufs))));
    }

    public static CodedInputStream newInstance(byte buf[])
    {
        return newInstance(buf, 0, buf.length);
    }

    public static CodedInputStream newInstance(byte buf[], int off, int len)
    {
        return newInstance(buf, off, len, false);
    }

    static CodedInputStream newInstance(byte buf[], int off, int len, boolean bufferIsImmutable)
    {
        ArrayDecoder result = new ArrayDecoder(buf, off, len, bufferIsImmutable);
        try
        {
            result.pushLimit(len);
        }
        catch(InvalidProtocolBufferException ex)
        {
            throw new IllegalArgumentException(ex);
        }
        return result;
    }

    public static CodedInputStream newInstance(ByteBuffer buf)
    {
        return newInstance(buf, false);
    }

    static CodedInputStream newInstance(ByteBuffer buf, boolean bufferIsImmutable)
    {
        if(buf.hasArray())
            return newInstance(buf.array(), buf.arrayOffset() + buf.position(), buf.remaining(), bufferIsImmutable);
        if(buf.isDirect() && UnsafeDirectNioDecoder.isSupported())
        {
            return new UnsafeDirectNioDecoder(buf, bufferIsImmutable);
        } else
        {
            byte buffer[] = new byte[buf.remaining()];
            buf.duplicate().get(buffer);
            return newInstance(buffer, 0, buffer.length, true);
        }
    }

    public void checkRecursionLimit()
        throws InvalidProtocolBufferException
    {
        if(recursionDepth >= recursionLimit)
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        else
            return;
    }

    private CodedInputStream()
    {
        recursionLimit = defaultRecursionLimit;
        sizeLimit = 0x7fffffff;
        shouldDiscardUnknownFields = false;
    }

    public abstract int readTag()
        throws IOException;

    public abstract void checkLastTagWas(int i)
        throws InvalidProtocolBufferException;

    public abstract int getLastTag();

    public abstract boolean skipField(int i)
        throws IOException;

    /**
     * @deprecated Method skipField is deprecated
     */

    public abstract boolean skipField(int i, CodedOutputStream codedoutputstream)
        throws IOException;

    public abstract void skipMessage()
        throws IOException;

    public abstract void skipMessage(CodedOutputStream codedoutputstream)
        throws IOException;

    public abstract double readDouble()
        throws IOException;

    public abstract float readFloat()
        throws IOException;

    public abstract long readUInt64()
        throws IOException;

    public abstract long readInt64()
        throws IOException;

    public abstract int readInt32()
        throws IOException;

    public abstract long readFixed64()
        throws IOException;

    public abstract int readFixed32()
        throws IOException;

    public abstract boolean readBool()
        throws IOException;

    public abstract String readString()
        throws IOException;

    public abstract String readStringRequireUtf8()
        throws IOException;

    public abstract void readGroup(int i, MessageLite.Builder builder, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract MessageLite readGroup(int i, Parser parser, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    /**
     * @deprecated Method readUnknownGroup is deprecated
     */

    public abstract void readUnknownGroup(int i, MessageLite.Builder builder)
        throws IOException;

    public abstract void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract ByteString readBytes()
        throws IOException;

    public abstract byte[] readByteArray()
        throws IOException;

    public abstract ByteBuffer readByteBuffer()
        throws IOException;

    public abstract int readUInt32()
        throws IOException;

    public abstract int readEnum()
        throws IOException;

    public abstract int readSFixed32()
        throws IOException;

    public abstract long readSFixed64()
        throws IOException;

    public abstract int readSInt32()
        throws IOException;

    public abstract long readSInt64()
        throws IOException;

    public abstract int readRawVarint32()
        throws IOException;

    public abstract long readRawVarint64()
        throws IOException;

    abstract long readRawVarint64SlowPath()
        throws IOException;

    public abstract int readRawLittleEndian32()
        throws IOException;

    public abstract long readRawLittleEndian64()
        throws IOException;

    public abstract void enableAliasing(boolean flag);

    public final int setRecursionLimit(int limit)
    {
        if(limit < 0)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Recursion limit cannot be negative: ").append(limit).toString());
        } else
        {
            int oldLimit = recursionLimit;
            recursionLimit = limit;
            return oldLimit;
        }
    }

    public final int setSizeLimit(int limit)
    {
        if(limit < 0)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Size limit cannot be negative: ").append(limit).toString());
        } else
        {
            int oldLimit = sizeLimit;
            sizeLimit = limit;
            return oldLimit;
        }
    }

    final void discardUnknownFields()
    {
        shouldDiscardUnknownFields = true;
    }

    final void unsetDiscardUnknownFields()
    {
        shouldDiscardUnknownFields = false;
    }

    final boolean shouldDiscardUnknownFields()
    {
        return shouldDiscardUnknownFields;
    }

    public abstract void resetSizeCounter();

    public abstract int pushLimit(int i)
        throws InvalidProtocolBufferException;

    public abstract void popLimit(int i);

    public abstract int getBytesUntilLimit();

    public abstract boolean isAtEnd()
        throws IOException;

    public abstract int getTotalBytesRead();

    public abstract byte readRawByte()
        throws IOException;

    public abstract byte[] readRawBytes(int i)
        throws IOException;

    public abstract void skipRawBytes(int i)
        throws IOException;

    public static int decodeZigZag32(int n)
    {
        return n >>> 1 ^ -(n & 1);
    }

    public static long decodeZigZag64(long n)
    {
        return n >>> 1 ^ -(n & 1L);
    }

    public static int readRawVarint32(int firstByte, InputStream input)
        throws IOException
    {
        if((firstByte & 0x80) == 0)
            return firstByte;
        int result = firstByte & 0x7f;
        int offset;
        for(offset = 7; offset < 32; offset += 7)
        {
            int b = input.read();
            if(b == -1)
                throw InvalidProtocolBufferException.truncatedMessage();
            result |= (b & 0x7f) << offset;
            if((b & 0x80) == 0)
                return result;
        }

        for(; offset < 64; offset += 7)
        {
            int b = input.read();
            if(b == -1)
                throw InvalidProtocolBufferException.truncatedMessage();
            if((b & 0x80) == 0)
                return result;
        }

        throw InvalidProtocolBufferException.malformedVarint();
    }

    static int readRawVarint32(InputStream input)
        throws IOException
    {
        int firstByte = input.read();
        if(firstByte == -1)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return readRawVarint32(firstByte, input);
    }


    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_SIZE_LIMIT = 0x7fffffff;
    private static volatile int defaultRecursionLimit = 100;
    int recursionDepth;
    int recursionLimit;
    int sizeLimit;
    CodedInputStreamReader wrapper;
    private boolean shouldDiscardUnknownFields;

}
