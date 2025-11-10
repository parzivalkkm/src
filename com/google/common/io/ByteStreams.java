// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteStreams.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.util.*;

// Referenced classes of package com.google.common.io:
//            ByteProcessor, ByteArrayDataInput, ByteArrayDataOutput

public final class ByteStreams
{
    private static final class LimitedInputStream extends FilterInputStream
    {

        public int available()
            throws IOException
        {
            return (int)Math.min(in.available(), left);
        }

        public synchronized void mark(int readLimit)
        {
            in.mark(readLimit);
            mark = left;
        }

        public int read()
            throws IOException
        {
            if(left == 0L)
                return -1;
            int result = in.read();
            if(result != -1)
                left--;
            return result;
        }

        public int read(byte b[], int off, int len)
            throws IOException
        {
            if(left == 0L)
                return -1;
            len = (int)Math.min(len, left);
            int result = in.read(b, off, len);
            if(result != -1)
                left -= result;
            return result;
        }

        public synchronized void reset()
            throws IOException
        {
            if(!in.markSupported())
                throw new IOException("Mark not supported");
            if(mark == -1L)
            {
                throw new IOException("Mark not set");
            } else
            {
                in.reset();
                left = mark;
                return;
            }
        }

        public long skip(long n)
            throws IOException
        {
            n = Math.min(n, left);
            long skipped = in.skip(n);
            left -= skipped;
            return skipped;
        }

        private long left;
        private long mark;

        LimitedInputStream(InputStream in, long limit)
        {
            super(in);
            mark = -1L;
            Preconditions.checkNotNull(in);
            Preconditions.checkArgument(limit >= 0L, "limit must be non-negative");
            left = limit;
        }
    }

    private static class ByteArrayDataOutputStream
        implements ByteArrayDataOutput
    {

        public void write(int b)
        {
            try
            {
                output.write(b);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void write(byte b[])
        {
            try
            {
                output.write(b);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void write(byte b[], int off, int len)
        {
            try
            {
                output.write(b, off, len);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeBoolean(boolean v)
        {
            try
            {
                output.writeBoolean(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeByte(int v)
        {
            try
            {
                output.writeByte(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeBytes(String s)
        {
            try
            {
                output.writeBytes(s);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeChar(int v)
        {
            try
            {
                output.writeChar(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeChars(String s)
        {
            try
            {
                output.writeChars(s);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeDouble(double v)
        {
            try
            {
                output.writeDouble(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeFloat(float v)
        {
            try
            {
                output.writeFloat(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeInt(int v)
        {
            try
            {
                output.writeInt(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeLong(long v)
        {
            try
            {
                output.writeLong(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeShort(int v)
        {
            try
            {
                output.writeShort(v);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public void writeUTF(String s)
        {
            try
            {
                output.writeUTF(s);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public byte[] toByteArray()
        {
            return byteArrayOutputSteam.toByteArray();
        }

        final DataOutput output;
        final ByteArrayOutputStream byteArrayOutputSteam;

        ByteArrayDataOutputStream(ByteArrayOutputStream byteArrayOutputSteam)
        {
            this.byteArrayOutputSteam = byteArrayOutputSteam;
            output = new DataOutputStream(byteArrayOutputSteam);
        }
    }

    private static class ByteArrayDataInputStream
        implements ByteArrayDataInput
    {

        public void readFully(byte b[])
        {
            try
            {
                input.readFully(b);
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public void readFully(byte b[], int off, int len)
        {
            try
            {
                input.readFully(b, off, len);
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public int skipBytes(int n)
        {
            try
            {
                return input.skipBytes(n);
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public boolean readBoolean()
        {
            try
            {
                return input.readBoolean();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public byte readByte()
        {
            try
            {
                return input.readByte();
            }
            catch(EOFException e)
            {
                throw new IllegalStateException(e);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
        }

        public int readUnsignedByte()
        {
            try
            {
                return input.readUnsignedByte();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public short readShort()
        {
            try
            {
                return input.readShort();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public int readUnsignedShort()
        {
            try
            {
                return input.readUnsignedShort();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public char readChar()
        {
            try
            {
                return input.readChar();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public int readInt()
        {
            try
            {
                return input.readInt();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public long readLong()
        {
            try
            {
                return input.readLong();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public float readFloat()
        {
            try
            {
                return input.readFloat();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public double readDouble()
        {
            try
            {
                return input.readDouble();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public String readLine()
        {
            try
            {
                return input.readLine();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public String readUTF()
        {
            try
            {
                return input.readUTF();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        final DataInput input;

        ByteArrayDataInputStream(ByteArrayInputStream byteArrayInputStream)
        {
            input = new DataInputStream(byteArrayInputStream);
        }
    }


    static byte[] createBuffer()
    {
        return new byte[8192];
    }

    private ByteStreams()
    {
    }

    public static long copy(InputStream from, OutputStream to)
        throws IOException
    {
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        byte buf[] = createBuffer();
        long total = 0L;
        do
        {
            int r = from.read(buf);
            if(r != -1)
            {
                to.write(buf, 0, r);
                total += r;
            } else
            {
                return total;
            }
        } while(true);
    }

    public static long copy(ReadableByteChannel from, WritableByteChannel to)
        throws IOException
    {
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        if(from instanceof FileChannel)
        {
            FileChannel sourceChannel = (FileChannel)from;
            long oldPosition = sourceChannel.position();
            long position = oldPosition;
            long copied;
            do
            {
                copied = sourceChannel.transferTo(position, 0x80000L, to);
                position += copied;
                sourceChannel.position(position);
            } while(copied > 0L || position < sourceChannel.size());
            return position - oldPosition;
        }
        ByteBuffer buf = ByteBuffer.wrap(createBuffer());
        long total = 0L;
        for(; from.read(buf) != -1; buf.clear())
        {
            buf.flip();
            while(buf.hasRemaining()) 
                total += to.write(buf);
        }

        return total;
    }

    private static byte[] toByteArrayInternal(InputStream in, Deque bufs, int totalLen)
        throws IOException
    {
        for(int bufSize = 8192; totalLen < 0x7ffffff7; bufSize = IntMath.saturatedMultiply(bufSize, 2))
        {
            byte buf[] = new byte[Math.min(bufSize, 0x7ffffff7 - totalLen)];
            bufs.add(buf);
            for(int off = 0; off < buf.length;)
            {
                int r = in.read(buf, off, buf.length - off);
                if(r == -1)
                    return combineBuffers(bufs, totalLen);
                off += r;
                totalLen += r;
            }

        }

        if(in.read() == -1)
            return combineBuffers(bufs, 0x7ffffff7);
        else
            throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] combineBuffers(Deque bufs, int totalLen)
    {
        byte result[] = new byte[totalLen];
        int bytesToCopy;
        for(int remaining = totalLen; remaining > 0; remaining -= bytesToCopy)
        {
            byte buf[] = (byte[])bufs.removeFirst();
            bytesToCopy = Math.min(remaining, buf.length);
            int resultOffset = totalLen - remaining;
            System.arraycopy(buf, 0, result, resultOffset, bytesToCopy);
        }

        return result;
    }

    public static byte[] toByteArray(InputStream in)
        throws IOException
    {
        Preconditions.checkNotNull(in);
        return toByteArrayInternal(in, new ArrayDeque(20), 0);
    }

    static byte[] toByteArray(InputStream in, long expectedSize)
        throws IOException
    {
        Preconditions.checkArgument(expectedSize >= 0L, "expectedSize (%s) must be non-negative", expectedSize);
        if(expectedSize > 0x7ffffff7L)
            throw new OutOfMemoryError((new StringBuilder()).append(expectedSize).append(" bytes is too large to fit in a byte array").toString());
        byte bytes[] = new byte[(int)expectedSize];
        int read;
        for(int remaining = (int)expectedSize; remaining > 0; remaining -= read)
        {
            int off = (int)expectedSize - remaining;
            read = in.read(bytes, off, remaining);
            if(read == -1)
                return Arrays.copyOf(bytes, off);
        }

        int b = in.read();
        if(b == -1)
        {
            return bytes;
        } else
        {
            Deque bufs = new ArrayDeque(22);
            bufs.add(bytes);
            bufs.add(new byte[] {
                (byte)b
            });
            return toByteArrayInternal(in, bufs, bytes.length + 1);
        }
    }

    public static long exhaust(InputStream in)
        throws IOException
    {
        long total = 0L;
        byte buf[] = createBuffer();
        long read;
        while((read = in.read(buf)) != -1L) 
            total += read;
        return total;
    }

    public static ByteArrayDataInput newDataInput(byte bytes[])
    {
        return newDataInput(new ByteArrayInputStream(bytes));
    }

    public static ByteArrayDataInput newDataInput(byte bytes[], int start)
    {
        Preconditions.checkPositionIndex(start, bytes.length);
        return newDataInput(new ByteArrayInputStream(bytes, start, bytes.length - start));
    }

    public static ByteArrayDataInput newDataInput(ByteArrayInputStream byteArrayInputStream)
    {
        return new ByteArrayDataInputStream((ByteArrayInputStream)Preconditions.checkNotNull(byteArrayInputStream));
    }

    public static ByteArrayDataOutput newDataOutput()
    {
        return newDataOutput(new ByteArrayOutputStream());
    }

    public static ByteArrayDataOutput newDataOutput(int size)
    {
        if(size < 0)
            throw new IllegalArgumentException(String.format("Invalid size: %s", new Object[] {
                Integer.valueOf(size)
            }));
        else
            return newDataOutput(new ByteArrayOutputStream(size));
    }

    public static ByteArrayDataOutput newDataOutput(ByteArrayOutputStream byteArrayOutputSteam)
    {
        return new ByteArrayDataOutputStream((ByteArrayOutputStream)Preconditions.checkNotNull(byteArrayOutputSteam));
    }

    public static OutputStream nullOutputStream()
    {
        return NULL_OUTPUT_STREAM;
    }

    public static InputStream limit(InputStream in, long limit)
    {
        return new LimitedInputStream(in, limit);
    }

    public static void readFully(InputStream in, byte b[])
        throws IOException
    {
        readFully(in, b, 0, b.length);
    }

    public static void readFully(InputStream in, byte b[], int off, int len)
        throws IOException
    {
        int read = read(in, b, off, len);
        if(read != len)
            throw new EOFException((new StringBuilder()).append("reached end of stream after reading ").append(read).append(" bytes; ").append(len).append(" bytes expected").toString());
        else
            return;
    }

    public static void skipFully(InputStream in, long n)
        throws IOException
    {
        long skipped = skipUpTo(in, n);
        if(skipped < n)
            throw new EOFException((new StringBuilder()).append("reached end of stream after skipping ").append(skipped).append(" bytes; ").append(n).append(" bytes expected").toString());
        else
            return;
    }

    static long skipUpTo(InputStream in, long n)
        throws IOException
    {
        long totalSkipped = 0L;
        byte buf[] = createBuffer();
        long skipped;
        for(; totalSkipped < n; totalSkipped += skipped)
        {
            long remaining = n - totalSkipped;
            skipped = skipSafely(in, remaining);
            if(skipped != 0L)
                continue;
            int skip = (int)Math.min(remaining, buf.length);
            if((skipped = in.read(buf, 0, skip)) == -1L)
                break;
        }

        return totalSkipped;
    }

    private static long skipSafely(InputStream in, long n)
        throws IOException
    {
        int available = in.available();
        return available != 0 ? in.skip(Math.min(available, n)) : 0L;
    }

    public static Object readBytes(InputStream input, ByteProcessor processor)
        throws IOException
    {
        Preconditions.checkNotNull(input);
        Preconditions.checkNotNull(processor);
        byte buf[] = createBuffer();
        int read;
        do
            read = input.read(buf);
        while(read != -1 && processor.processBytes(buf, 0, read));
        return processor.getResult();
    }

    public static int read(InputStream in, byte b[], int off, int len)
        throws IOException
    {
        Preconditions.checkNotNull(in);
        Preconditions.checkNotNull(b);
        if(len < 0)
            throw new IndexOutOfBoundsException("len is negative");
        int total = 0;
        do
        {
            if(total >= len)
                break;
            int result = in.read(b, off + total, len - total);
            if(result == -1)
                break;
            total += result;
        } while(true);
        return total;
    }

    private static final int BUFFER_SIZE = 8192;
    private static final int ZERO_COPY_CHUNK_SIZE = 0x80000;
    private static final int MAX_ARRAY_LEN = 0x7ffffff7;
    private static final int TO_BYTE_ARRAY_DEQUE_SIZE = 20;
    private static final OutputStream NULL_OUTPUT_STREAM = new OutputStream() {

        public void write(int i)
        {
        }

        public void write(byte b[])
        {
            Preconditions.checkNotNull(b);
        }

        public void write(byte b[], int off, int len)
        {
            Preconditions.checkNotNull(b);
        }

        public String toString()
        {
            return "ByteStreams.nullOutputStream()";
        }

    }
;

}
