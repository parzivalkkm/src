// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodedOutputStream.java

package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.*;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.protobuf:
//            ByteOutput, WireFormat, AbstractMessageLite, ByteString, 
//            Utf8, Internal, LazyFieldLite, MessageLite, 
//            Schema, UnsafeUtil, CodedOutputStreamWriter

public abstract class CodedOutputStream extends ByteOutput
{
    private static final class OutputStreamEncoder extends AbstractBufferedEncoder
    {

        public void writeTag(int fieldNumber, int wireType)
            throws IOException
        {
            writeUInt32NoTag(WireFormat.makeTag(fieldNumber, wireType));
        }

        public void writeInt32(int fieldNumber, int value)
            throws IOException
        {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferInt32NoTag(value);
        }

        public void writeUInt32(int fieldNumber, int value)
            throws IOException
        {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt32NoTag(value);
        }

        public void writeFixed32(int fieldNumber, int value)
            throws IOException
        {
            flushIfNotAvailable(14);
            bufferTag(fieldNumber, 5);
            bufferFixed32NoTag(value);
        }

        public void writeUInt64(int fieldNumber, long value)
            throws IOException
        {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt64NoTag(value);
        }

        public void writeFixed64(int fieldNumber, long value)
            throws IOException
        {
            flushIfNotAvailable(18);
            bufferTag(fieldNumber, 1);
            bufferFixed64NoTag(value);
        }

        public void writeBool(int fieldNumber, boolean value)
            throws IOException
        {
            flushIfNotAvailable(11);
            bufferTag(fieldNumber, 0);
            buffer((byte)(value ? 1 : 0));
        }

        public void writeString(int fieldNumber, String value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        public void writeBytes(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        public void writeByteArray(int fieldNumber, byte value[])
            throws IOException
        {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        public void writeByteArray(int fieldNumber, byte value[], int offset, int length)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        public void writeByteBuffer(int fieldNumber, ByteBuffer value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        public void writeBytesNoTag(ByteString value)
            throws IOException
        {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        public void writeByteArrayNoTag(byte value[], int offset, int length)
            throws IOException
        {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        public void writeRawBytes(ByteBuffer value)
            throws IOException
        {
            if(value.hasArray())
            {
                write(value.array(), value.arrayOffset(), value.capacity());
            } else
            {
                ByteBuffer duplicated = value.duplicate();
                duplicated.clear();
                write(duplicated);
            }
        }

        public void writeMessage(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        void writeMessage(int fieldNumber, MessageLite value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        public void writeMessageSetExtension(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        public void writeRawMessageSetExtension(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        public void writeMessageNoTag(MessageLite value)
            throws IOException
        {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        void writeMessageNoTag(MessageLite value, Schema schema)
            throws IOException
        {
            writeUInt32NoTag(((AbstractMessageLite)value).getSerializedSize(schema));
            schema.writeTo(value, wrapper);
        }

        public void write(byte value)
            throws IOException
        {
            if(position == limit)
                doFlush();
            buffer(value);
        }

        public void writeInt32NoTag(int value)
            throws IOException
        {
            if(value >= 0)
                writeUInt32NoTag(value);
            else
                writeUInt64NoTag(value);
        }

        public void writeUInt32NoTag(int value)
            throws IOException
        {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(value);
        }

        public void writeFixed32NoTag(int value)
            throws IOException
        {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(value);
        }

        public void writeUInt64NoTag(long value)
            throws IOException
        {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(value);
        }

        public void writeFixed64NoTag(long value)
            throws IOException
        {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(value);
        }

        public void writeStringNoTag(String value)
            throws IOException
        {
            int maxLength;
            int maxLengthVarIntSize;
            maxLength = value.length() * 3;
            maxLengthVarIntSize = computeUInt32SizeNoTag(maxLength);
            if(maxLengthVarIntSize + maxLength > limit)
            {
                byte encodedBytes[] = new byte[maxLength];
                int actualLength = Utf8.encode(value, encodedBytes, 0, maxLength);
                writeUInt32NoTag(actualLength);
                writeLazy(encodedBytes, 0, actualLength);
                return;
            }
            try
            {
                if(maxLengthVarIntSize + maxLength > limit - position)
                    doFlush();
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                int oldPosition = position;
                try
                {
                    int length;
                    if(minLengthVarIntSize == maxLengthVarIntSize)
                    {
                        position = oldPosition + minLengthVarIntSize;
                        int newPosition = Utf8.encode(value, buffer, position, limit - position);
                        position = oldPosition;
                        length = newPosition - oldPosition - minLengthVarIntSize;
                        bufferUInt32NoTag(length);
                        position = newPosition;
                    } else
                    {
                        length = Utf8.encodedLength(value);
                        bufferUInt32NoTag(length);
                        position = Utf8.encode(value, buffer, position, length);
                    }
                    totalBytesWritten += length;
                }
                catch(Utf8.UnpairedSurrogateException e)
                {
                    totalBytesWritten -= position - oldPosition;
                    position = oldPosition;
                    throw e;
                }
                catch(ArrayIndexOutOfBoundsException e)
                {
                    throw new OutOfSpaceException(e);
                }
            }
            catch(Utf8.UnpairedSurrogateException e)
            {
                inefficientWriteStringNoTag(value, e);
            }
            return;
        }

        public void flush()
            throws IOException
        {
            if(position > 0)
                doFlush();
        }

        public void write(byte value[], int offset, int length)
            throws IOException
        {
            if(limit - position >= length)
            {
                System.arraycopy(value, offset, buffer, position, length);
                position += length;
                totalBytesWritten += length;
            } else
            {
                int bytesWritten = limit - position;
                System.arraycopy(value, offset, buffer, position, bytesWritten);
                offset += bytesWritten;
                length -= bytesWritten;
                position = limit;
                totalBytesWritten += bytesWritten;
                doFlush();
                if(length <= limit)
                {
                    System.arraycopy(value, offset, buffer, 0, length);
                    position = length;
                } else
                {
                    out.write(value, offset, length);
                }
                totalBytesWritten += length;
            }
        }

        public void writeLazy(byte value[], int offset, int length)
            throws IOException
        {
            write(value, offset, length);
        }

        public void write(ByteBuffer value)
            throws IOException
        {
            int length = value.remaining();
            if(limit - position >= length)
            {
                value.get(buffer, position, length);
                position += length;
                totalBytesWritten += length;
            } else
            {
                int bytesWritten = limit - position;
                value.get(buffer, position, bytesWritten);
                length -= bytesWritten;
                position = limit;
                totalBytesWritten += bytesWritten;
                doFlush();
                while(length > limit) 
                {
                    value.get(buffer, 0, limit);
                    out.write(buffer, 0, limit);
                    length -= limit;
                    totalBytesWritten += limit;
                }
                value.get(buffer, 0, length);
                position = length;
                totalBytesWritten += length;
            }
        }

        public void writeLazy(ByteBuffer value)
            throws IOException
        {
            write(value);
        }

        private void flushIfNotAvailable(int requiredSize)
            throws IOException
        {
            if(limit - position < requiredSize)
                doFlush();
        }

        private void doFlush()
            throws IOException
        {
            out.write(buffer, 0, position);
            position = 0;
        }

        private final OutputStream out;

        OutputStreamEncoder(OutputStream out, int bufferSize)
        {
            super(bufferSize);
            if(out == null)
            {
                throw new NullPointerException("out");
            } else
            {
                this.out = out;
                return;
            }
        }
    }

    private static final class ByteOutputEncoder extends AbstractBufferedEncoder
    {

        public void writeTag(int fieldNumber, int wireType)
            throws IOException
        {
            writeUInt32NoTag(WireFormat.makeTag(fieldNumber, wireType));
        }

        public void writeInt32(int fieldNumber, int value)
            throws IOException
        {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferInt32NoTag(value);
        }

        public void writeUInt32(int fieldNumber, int value)
            throws IOException
        {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt32NoTag(value);
        }

        public void writeFixed32(int fieldNumber, int value)
            throws IOException
        {
            flushIfNotAvailable(14);
            bufferTag(fieldNumber, 5);
            bufferFixed32NoTag(value);
        }

        public void writeUInt64(int fieldNumber, long value)
            throws IOException
        {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt64NoTag(value);
        }

        public void writeFixed64(int fieldNumber, long value)
            throws IOException
        {
            flushIfNotAvailable(18);
            bufferTag(fieldNumber, 1);
            bufferFixed64NoTag(value);
        }

        public void writeBool(int fieldNumber, boolean value)
            throws IOException
        {
            flushIfNotAvailable(11);
            bufferTag(fieldNumber, 0);
            buffer((byte)(value ? 1 : 0));
        }

        public void writeString(int fieldNumber, String value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        public void writeBytes(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        public void writeByteArray(int fieldNumber, byte value[])
            throws IOException
        {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        public void writeByteArray(int fieldNumber, byte value[], int offset, int length)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        public void writeByteBuffer(int fieldNumber, ByteBuffer value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        public void writeBytesNoTag(ByteString value)
            throws IOException
        {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        public void writeByteArrayNoTag(byte value[], int offset, int length)
            throws IOException
        {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        public void writeRawBytes(ByteBuffer value)
            throws IOException
        {
            if(value.hasArray())
            {
                write(value.array(), value.arrayOffset(), value.capacity());
            } else
            {
                ByteBuffer duplicated = value.duplicate();
                duplicated.clear();
                write(duplicated);
            }
        }

        public void writeMessage(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        void writeMessage(int fieldNumber, MessageLite value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        public void writeMessageSetExtension(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        public void writeRawMessageSetExtension(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        public void writeMessageNoTag(MessageLite value)
            throws IOException
        {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        void writeMessageNoTag(MessageLite value, Schema schema)
            throws IOException
        {
            writeUInt32NoTag(((AbstractMessageLite)value).getSerializedSize(schema));
            schema.writeTo(value, wrapper);
        }

        public void write(byte value)
            throws IOException
        {
            if(position == limit)
                doFlush();
            buffer(value);
        }

        public void writeInt32NoTag(int value)
            throws IOException
        {
            if(value >= 0)
                writeUInt32NoTag(value);
            else
                writeUInt64NoTag(value);
        }

        public void writeUInt32NoTag(int value)
            throws IOException
        {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(value);
        }

        public void writeFixed32NoTag(int value)
            throws IOException
        {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(value);
        }

        public void writeUInt64NoTag(long value)
            throws IOException
        {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(value);
        }

        public void writeFixed64NoTag(long value)
            throws IOException
        {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(value);
        }

        public void writeStringNoTag(String value)
            throws IOException
        {
            int maxLength = value.length() * 3;
            int maxLengthVarIntSize = computeUInt32SizeNoTag(maxLength);
            if(maxLengthVarIntSize + maxLength > limit)
            {
                byte encodedBytes[] = new byte[maxLength];
                int actualLength = Utf8.encode(value, encodedBytes, 0, maxLength);
                writeUInt32NoTag(actualLength);
                writeLazy(encodedBytes, 0, actualLength);
                return;
            }
            if(maxLengthVarIntSize + maxLength > limit - position)
                doFlush();
            int oldPosition = position;
            try
            {
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if(minLengthVarIntSize == maxLengthVarIntSize)
                {
                    position = oldPosition + minLengthVarIntSize;
                    int newPosition = Utf8.encode(value, buffer, position, limit - position);
                    position = oldPosition;
                    int length = newPosition - oldPosition - minLengthVarIntSize;
                    bufferUInt32NoTag(length);
                    position = newPosition;
                    totalBytesWritten += length;
                } else
                {
                    int length = Utf8.encodedLength(value);
                    bufferUInt32NoTag(length);
                    position = Utf8.encode(value, buffer, position, length);
                    totalBytesWritten += length;
                }
            }
            catch(Utf8.UnpairedSurrogateException e)
            {
                totalBytesWritten -= position - oldPosition;
                position = oldPosition;
                inefficientWriteStringNoTag(value, e);
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void flush()
            throws IOException
        {
            if(position > 0)
                doFlush();
        }

        public void write(byte value[], int offset, int length)
            throws IOException
        {
            flush();
            out.write(value, offset, length);
            totalBytesWritten += length;
        }

        public void writeLazy(byte value[], int offset, int length)
            throws IOException
        {
            flush();
            out.writeLazy(value, offset, length);
            totalBytesWritten += length;
        }

        public void write(ByteBuffer value)
            throws IOException
        {
            flush();
            int length = value.remaining();
            out.write(value);
            totalBytesWritten += length;
        }

        public void writeLazy(ByteBuffer value)
            throws IOException
        {
            flush();
            int length = value.remaining();
            out.writeLazy(value);
            totalBytesWritten += length;
        }

        private void flushIfNotAvailable(int requiredSize)
            throws IOException
        {
            if(limit - position < requiredSize)
                doFlush();
        }

        private void doFlush()
            throws IOException
        {
            out.write(buffer, 0, position);
            position = 0;
        }

        private final ByteOutput out;

        ByteOutputEncoder(ByteOutput out, int bufferSize)
        {
            super(bufferSize);
            if(out == null)
            {
                throw new NullPointerException("out");
            } else
            {
                this.out = out;
                return;
            }
        }
    }

    private static abstract class AbstractBufferedEncoder extends CodedOutputStream
    {

        public final int spaceLeft()
        {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final int getTotalBytesWritten()
        {
            return totalBytesWritten;
        }

        final void buffer(byte value)
        {
            buffer[position++] = value;
            totalBytesWritten++;
        }

        final void bufferTag(int fieldNumber, int wireType)
        {
            bufferUInt32NoTag(WireFormat.makeTag(fieldNumber, wireType));
        }

        final void bufferInt32NoTag(int value)
        {
            if(value >= 0)
                bufferUInt32NoTag(value);
            else
                bufferUInt64NoTag(value);
        }

        final void bufferUInt32NoTag(int value)
        {
            if(CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS)
            {
                long originalPos = position;
                do
                {
                    if((value & 0xffffff80) == 0)
                    {
                        UnsafeUtil.putByte(buffer, position++, (byte)value);
                        break;
                    }
                    UnsafeUtil.putByte(buffer, position++, (byte)(value & 0x7f | 0x80));
                    value >>>= 7;
                } while(true);
                int delta = (int)((long)position - originalPos);
                totalBytesWritten += delta;
            } else
            {
                do
                {
                    if((value & 0xffffff80) == 0)
                    {
                        buffer[position++] = (byte)value;
                        totalBytesWritten++;
                        return;
                    }
                    buffer[position++] = (byte)(value & 0x7f | 0x80);
                    totalBytesWritten++;
                    value >>>= 7;
                } while(true);
            }
        }

        final void bufferUInt64NoTag(long value)
        {
            if(CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS)
            {
                long originalPos = position;
                do
                {
                    if((value & -128L) == 0L)
                    {
                        UnsafeUtil.putByte(buffer, position++, (byte)(int)value);
                        break;
                    }
                    UnsafeUtil.putByte(buffer, position++, (byte)((int)value & 0x7f | 0x80));
                    value >>>= 7;
                } while(true);
                int delta = (int)((long)position - originalPos);
                totalBytesWritten += delta;
            } else
            {
                do
                {
                    if((value & -128L) == 0L)
                    {
                        buffer[position++] = (byte)(int)value;
                        totalBytesWritten++;
                        return;
                    }
                    buffer[position++] = (byte)((int)value & 0x7f | 0x80);
                    totalBytesWritten++;
                    value >>>= 7;
                } while(true);
            }
        }

        final void bufferFixed32NoTag(int value)
        {
            buffer[position++] = (byte)(value & 0xff);
            buffer[position++] = (byte)(value >> 8 & 0xff);
            buffer[position++] = (byte)(value >> 16 & 0xff);
            buffer[position++] = (byte)(value >> 24 & 0xff);
            totalBytesWritten += 4;
        }

        final void bufferFixed64NoTag(long value)
        {
            buffer[position++] = (byte)(int)(value & 255L);
            buffer[position++] = (byte)(int)(value >> 8 & 255L);
            buffer[position++] = (byte)(int)(value >> 16 & 255L);
            buffer[position++] = (byte)(int)(value >> 24 & 255L);
            buffer[position++] = (byte)((int)(value >> 32) & 0xff);
            buffer[position++] = (byte)((int)(value >> 40) & 0xff);
            buffer[position++] = (byte)((int)(value >> 48) & 0xff);
            buffer[position++] = (byte)((int)(value >> 56) & 0xff);
            totalBytesWritten += 8;
        }

        final byte buffer[];
        final int limit;
        int position;
        int totalBytesWritten;

        AbstractBufferedEncoder(int bufferSize)
        {
            if(bufferSize < 0)
            {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            } else
            {
                buffer = new byte[Math.max(bufferSize, 20)];
                limit = buffer.length;
                return;
            }
        }
    }

    private static final class UnsafeDirectNioEncoder extends CodedOutputStream
    {

        static boolean isSupported()
        {
            return UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        public void writeTag(int fieldNumber, int wireType)
            throws IOException
        {
            writeUInt32NoTag(WireFormat.makeTag(fieldNumber, wireType));
        }

        public void writeInt32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        public void writeUInt32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        public void writeFixed32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        public void writeUInt64(int fieldNumber, long value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        public void writeFixed64(int fieldNumber, long value)
            throws IOException
        {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        public void writeBool(int fieldNumber, boolean value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            write((byte)(value ? 1 : 0));
        }

        public void writeString(int fieldNumber, String value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        public void writeBytes(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        public void writeByteArray(int fieldNumber, byte value[])
            throws IOException
        {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        public void writeByteArray(int fieldNumber, byte value[], int offset, int length)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        public void writeByteBuffer(int fieldNumber, ByteBuffer value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        public void writeMessage(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        void writeMessage(int fieldNumber, MessageLite value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        public void writeMessageSetExtension(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        public void writeRawMessageSetExtension(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        public void writeMessageNoTag(MessageLite value)
            throws IOException
        {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        void writeMessageNoTag(MessageLite value, Schema schema)
            throws IOException
        {
            writeUInt32NoTag(((AbstractMessageLite)value).getSerializedSize(schema));
            schema.writeTo(value, wrapper);
        }

        public void write(byte value)
            throws IOException
        {
            if(position >= limit)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Long.valueOf(position), Long.valueOf(limit), Integer.valueOf(1)
                }));
            } else
            {
                UnsafeUtil.putByte(position++, value);
                return;
            }
        }

        public void writeBytesNoTag(ByteString value)
            throws IOException
        {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        public void writeByteArrayNoTag(byte value[], int offset, int length)
            throws IOException
        {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        public void writeRawBytes(ByteBuffer value)
            throws IOException
        {
            if(value.hasArray())
            {
                write(value.array(), value.arrayOffset(), value.capacity());
            } else
            {
                ByteBuffer duplicated = value.duplicate();
                duplicated.clear();
                write(duplicated);
            }
        }

        public void writeInt32NoTag(int value)
            throws IOException
        {
            if(value >= 0)
                writeUInt32NoTag(value);
            else
                writeUInt64NoTag(value);
        }

        public void writeUInt32NoTag(int value)
            throws IOException
        {
            if(position <= oneVarintLimit)
                do
                {
                    if((value & 0xffffff80) == 0)
                    {
                        UnsafeUtil.putByte(position++, (byte)value);
                        return;
                    }
                    UnsafeUtil.putByte(position++, (byte)(value & 0x7f | 0x80));
                    value >>>= 7;
                } while(true);
            while(position < limit) 
            {
                if((value & 0xffffff80) == 0)
                {
                    UnsafeUtil.putByte(position++, (byte)value);
                    return;
                }
                UnsafeUtil.putByte(position++, (byte)(value & 0x7f | 0x80));
                value >>>= 7;
            }
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                Long.valueOf(position), Long.valueOf(limit), Integer.valueOf(1)
            }));
        }

        public void writeFixed32NoTag(int value)
            throws IOException
        {
            buffer.putInt(bufferPos(position), value);
            position += 4L;
        }

        public void writeUInt64NoTag(long value)
            throws IOException
        {
            if(position <= oneVarintLimit)
                do
                {
                    if((value & -128L) == 0L)
                    {
                        UnsafeUtil.putByte(position++, (byte)(int)value);
                        return;
                    }
                    UnsafeUtil.putByte(position++, (byte)((int)value & 0x7f | 0x80));
                    value >>>= 7;
                } while(true);
            while(position < limit) 
            {
                if((value & -128L) == 0L)
                {
                    UnsafeUtil.putByte(position++, (byte)(int)value);
                    return;
                }
                UnsafeUtil.putByte(position++, (byte)((int)value & 0x7f | 0x80));
                value >>>= 7;
            }
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                Long.valueOf(position), Long.valueOf(limit), Integer.valueOf(1)
            }));
        }

        public void writeFixed64NoTag(long value)
            throws IOException
        {
            buffer.putLong(bufferPos(position), value);
            position += 8L;
        }

        public void write(byte value[], int offset, int length)
            throws IOException
        {
            if(value == null || offset < 0 || length < 0 || value.length - length < offset || limit - (long)length < position)
            {
                if(value == null)
                    throw new NullPointerException("value");
                else
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                        Long.valueOf(position), Long.valueOf(limit), Integer.valueOf(length)
                    }));
            } else
            {
                UnsafeUtil.copyMemory(value, offset, position, length);
                position += length;
                return;
            }
        }

        public void writeLazy(byte value[], int offset, int length)
            throws IOException
        {
            write(value, offset, length);
        }

        public void write(ByteBuffer value)
            throws IOException
        {
            try
            {
                int length = value.remaining();
                repositionBuffer(position);
                buffer.put(value);
                position += length;
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void writeLazy(ByteBuffer value)
            throws IOException
        {
            write(value);
        }

        public void writeStringNoTag(String value)
            throws IOException
        {
            long prevPos = position;
            try
            {
                int maxEncodedSize = value.length() * 3;
                int maxLengthVarIntSize = computeUInt32SizeNoTag(maxEncodedSize);
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if(minLengthVarIntSize == maxLengthVarIntSize)
                {
                    int stringStart = bufferPos(position) + minLengthVarIntSize;
                    buffer.position(stringStart);
                    Utf8.encodeUtf8(value, buffer);
                    int length = buffer.position() - stringStart;
                    writeUInt32NoTag(length);
                    position += length;
                } else
                {
                    int length = Utf8.encodedLength(value);
                    writeUInt32NoTag(length);
                    repositionBuffer(position);
                    Utf8.encodeUtf8(value, buffer);
                    position += length;
                }
            }
            catch(Utf8.UnpairedSurrogateException e)
            {
                position = prevPos;
                repositionBuffer(position);
                inefficientWriteStringNoTag(value, e);
            }
            catch(IllegalArgumentException e)
            {
                throw new OutOfSpaceException(e);
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void flush()
        {
            originalBuffer.position(bufferPos(position));
        }

        public int spaceLeft()
        {
            return (int)(limit - position);
        }

        public int getTotalBytesWritten()
        {
            return (int)(position - initialPosition);
        }

        private void repositionBuffer(long pos)
        {
            buffer.position(bufferPos(pos));
        }

        private int bufferPos(long pos)
        {
            return (int)(pos - address);
        }

        private final ByteBuffer originalBuffer;
        private final ByteBuffer buffer;
        private final long address;
        private final long initialPosition;
        private final long limit;
        private final long oneVarintLimit;
        private long position;

        UnsafeDirectNioEncoder(ByteBuffer buffer)
        {
            originalBuffer = buffer;
            this.buffer = buffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            address = UnsafeUtil.addressOffset(buffer);
            initialPosition = address + (long)buffer.position();
            limit = address + (long)buffer.limit();
            oneVarintLimit = limit - 10L;
            position = initialPosition;
        }
    }

    private static final class SafeDirectNioEncoder extends CodedOutputStream
    {

        public void writeTag(int fieldNumber, int wireType)
            throws IOException
        {
            writeUInt32NoTag(WireFormat.makeTag(fieldNumber, wireType));
        }

        public void writeInt32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        public void writeUInt32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        public void writeFixed32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        public void writeUInt64(int fieldNumber, long value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        public void writeFixed64(int fieldNumber, long value)
            throws IOException
        {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        public void writeBool(int fieldNumber, boolean value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            write((byte)(value ? 1 : 0));
        }

        public void writeString(int fieldNumber, String value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        public void writeBytes(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        public void writeByteArray(int fieldNumber, byte value[])
            throws IOException
        {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        public void writeByteArray(int fieldNumber, byte value[], int offset, int length)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        public void writeByteBuffer(int fieldNumber, ByteBuffer value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        public void writeMessage(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        void writeMessage(int fieldNumber, MessageLite value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        public void writeMessageSetExtension(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        public void writeRawMessageSetExtension(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        public void writeMessageNoTag(MessageLite value)
            throws IOException
        {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        void writeMessageNoTag(MessageLite value, Schema schema)
            throws IOException
        {
            writeUInt32NoTag(((AbstractMessageLite)value).getSerializedSize(schema));
            schema.writeTo(value, wrapper);
        }

        public void write(byte value)
            throws IOException
        {
            try
            {
                buffer.put(value);
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void writeBytesNoTag(ByteString value)
            throws IOException
        {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        public void writeByteArrayNoTag(byte value[], int offset, int length)
            throws IOException
        {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        public void writeRawBytes(ByteBuffer value)
            throws IOException
        {
            if(value.hasArray())
            {
                write(value.array(), value.arrayOffset(), value.capacity());
            } else
            {
                ByteBuffer duplicated = value.duplicate();
                duplicated.clear();
                write(duplicated);
            }
        }

        public void writeInt32NoTag(int value)
            throws IOException
        {
            if(value >= 0)
                writeUInt32NoTag(value);
            else
                writeUInt64NoTag(value);
        }

        public void writeUInt32NoTag(int value)
            throws IOException
        {
_L1:
            try
            {
                if((value & 0xffffff80) == 0)
                {
                    buffer.put((byte)value);
                    return;
                }
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
            buffer.put((byte)(value & 0x7f | 0x80));
            value >>>= 7;
              goto _L1
        }

        public void writeFixed32NoTag(int value)
            throws IOException
        {
            try
            {
                buffer.putInt(value);
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void writeUInt64NoTag(long value)
            throws IOException
        {
_L1:
            try
            {
                if((value & -128L) == 0L)
                {
                    buffer.put((byte)(int)value);
                    return;
                }
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
            buffer.put((byte)((int)value & 0x7f | 0x80));
            value >>>= 7;
              goto _L1
        }

        public void writeFixed64NoTag(long value)
            throws IOException
        {
            try
            {
                buffer.putLong(value);
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void write(byte value[], int offset, int length)
            throws IOException
        {
            try
            {
                buffer.put(value, offset, length);
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(e);
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void writeLazy(byte value[], int offset, int length)
            throws IOException
        {
            write(value, offset, length);
        }

        public void write(ByteBuffer value)
            throws IOException
        {
            try
            {
                buffer.put(value);
            }
            catch(BufferOverflowException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void writeLazy(ByteBuffer value)
            throws IOException
        {
            write(value);
        }

        public void writeStringNoTag(String value)
            throws IOException
        {
            int startPos = buffer.position();
            try
            {
                int maxEncodedSize = value.length() * 3;
                int maxLengthVarIntSize = computeUInt32SizeNoTag(maxEncodedSize);
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if(minLengthVarIntSize == maxLengthVarIntSize)
                {
                    int startOfBytes = buffer.position() + minLengthVarIntSize;
                    buffer.position(startOfBytes);
                    encode(value);
                    int endOfBytes = buffer.position();
                    buffer.position(startPos);
                    writeUInt32NoTag(endOfBytes - startOfBytes);
                    buffer.position(endOfBytes);
                } else
                {
                    int length = Utf8.encodedLength(value);
                    writeUInt32NoTag(length);
                    encode(value);
                }
            }
            catch(Utf8.UnpairedSurrogateException e)
            {
                buffer.position(startPos);
                inefficientWriteStringNoTag(value, e);
            }
            catch(IllegalArgumentException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void flush()
        {
            originalBuffer.position(buffer.position());
        }

        public int spaceLeft()
        {
            return buffer.remaining();
        }

        public int getTotalBytesWritten()
        {
            return buffer.position() - initialPosition;
        }

        private void encode(String value)
            throws IOException
        {
            try
            {
                Utf8.encodeUtf8(value, buffer);
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        private final ByteBuffer originalBuffer;
        private final ByteBuffer buffer;
        private final int initialPosition;

        SafeDirectNioEncoder(ByteBuffer buffer)
        {
            originalBuffer = buffer;
            this.buffer = buffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            initialPosition = buffer.position();
        }
    }

    private static final class HeapNioEncoder extends ArrayEncoder
    {

        public void flush()
        {
            byteBuffer.position(initialPosition + getTotalBytesWritten());
        }

        private final ByteBuffer byteBuffer;
        private int initialPosition;

        HeapNioEncoder(ByteBuffer byteBuffer)
        {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.byteBuffer = byteBuffer;
            initialPosition = byteBuffer.position();
        }
    }

    private static class ArrayEncoder extends CodedOutputStream
    {

        public final void writeTag(int fieldNumber, int wireType)
            throws IOException
        {
            writeUInt32NoTag(WireFormat.makeTag(fieldNumber, wireType));
        }

        public final void writeInt32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        public final void writeUInt32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        public final void writeFixed32(int fieldNumber, int value)
            throws IOException
        {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        public final void writeUInt64(int fieldNumber, long value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        public final void writeFixed64(int fieldNumber, long value)
            throws IOException
        {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        public final void writeBool(int fieldNumber, boolean value)
            throws IOException
        {
            writeTag(fieldNumber, 0);
            write((byte)(value ? 1 : 0));
        }

        public final void writeString(int fieldNumber, String value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        public final void writeBytes(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        public final void writeByteArray(int fieldNumber, byte value[])
            throws IOException
        {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        public final void writeByteArray(int fieldNumber, byte value[], int offset, int length)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        public final void writeByteBuffer(int fieldNumber, ByteBuffer value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        public final void writeBytesNoTag(ByteString value)
            throws IOException
        {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        public final void writeByteArrayNoTag(byte value[], int offset, int length)
            throws IOException
        {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        public final void writeRawBytes(ByteBuffer value)
            throws IOException
        {
            if(value.hasArray())
            {
                write(value.array(), value.arrayOffset(), value.capacity());
            } else
            {
                ByteBuffer duplicated = value.duplicate();
                duplicated.clear();
                write(duplicated);
            }
        }

        public final void writeMessage(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        final void writeMessage(int fieldNumber, MessageLite value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(((AbstractMessageLite)value).getSerializedSize(schema));
            schema.writeTo(value, wrapper);
        }

        public final void writeMessageSetExtension(int fieldNumber, MessageLite value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        public final void writeRawMessageSetExtension(int fieldNumber, ByteString value)
            throws IOException
        {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        public final void writeMessageNoTag(MessageLite value)
            throws IOException
        {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        final void writeMessageNoTag(MessageLite value, Schema schema)
            throws IOException
        {
            writeUInt32NoTag(((AbstractMessageLite)value).getSerializedSize(schema));
            schema.writeTo(value, wrapper);
        }

        public final void write(byte value)
            throws IOException
        {
            try
            {
                buffer[position++] = value;
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Integer.valueOf(position), Integer.valueOf(limit), Integer.valueOf(1)
                }), e);
            }
        }

        public final void writeInt32NoTag(int value)
            throws IOException
        {
            if(value >= 0)
                writeUInt32NoTag(value);
            else
                writeUInt64NoTag(value);
        }

        public final void writeUInt32NoTag(int value)
            throws IOException
        {
_L1:
            try
            {
                if((value & 0xffffff80) == 0)
                {
                    buffer[position++] = (byte)value;
                    return;
                }
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Integer.valueOf(position), Integer.valueOf(limit), Integer.valueOf(1)
                }), e);
            }
            buffer[position++] = (byte)(value & 0x7f | 0x80);
            value >>>= 7;
              goto _L1
        }

        public final void writeFixed32NoTag(int value)
            throws IOException
        {
            try
            {
                buffer[position++] = (byte)(value & 0xff);
                buffer[position++] = (byte)(value >> 8 & 0xff);
                buffer[position++] = (byte)(value >> 16 & 0xff);
                buffer[position++] = (byte)(value >> 24 & 0xff);
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Integer.valueOf(position), Integer.valueOf(limit), Integer.valueOf(1)
                }), e);
            }
        }

        public final void writeUInt64NoTag(long value)
            throws IOException
        {
            if(CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS && spaceLeft() >= 10)
                do
                {
                    if((value & -128L) == 0L)
                    {
                        UnsafeUtil.putByte(buffer, position++, (byte)(int)value);
                        return;
                    }
                    UnsafeUtil.putByte(buffer, position++, (byte)((int)value & 0x7f | 0x80));
                    value >>>= 7;
                } while(true);
_L1:
            try
            {
                if((value & -128L) == 0L)
                {
                    buffer[position++] = (byte)(int)value;
                    return;
                }
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Integer.valueOf(position), Integer.valueOf(limit), Integer.valueOf(1)
                }), e);
            }
            buffer[position++] = (byte)((int)value & 0x7f | 0x80);
            value >>>= 7;
              goto _L1
        }

        public final void writeFixed64NoTag(long value)
            throws IOException
        {
            try
            {
                buffer[position++] = (byte)((int)value & 0xff);
                buffer[position++] = (byte)((int)(value >> 8) & 0xff);
                buffer[position++] = (byte)((int)(value >> 16) & 0xff);
                buffer[position++] = (byte)((int)(value >> 24) & 0xff);
                buffer[position++] = (byte)((int)(value >> 32) & 0xff);
                buffer[position++] = (byte)((int)(value >> 40) & 0xff);
                buffer[position++] = (byte)((int)(value >> 48) & 0xff);
                buffer[position++] = (byte)((int)(value >> 56) & 0xff);
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Integer.valueOf(position), Integer.valueOf(limit), Integer.valueOf(1)
                }), e);
            }
        }

        public final void write(byte value[], int offset, int length)
            throws IOException
        {
            try
            {
                System.arraycopy(value, offset, buffer, position, length);
                position += length;
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Integer.valueOf(position), Integer.valueOf(limit), Integer.valueOf(length)
                }), e);
            }
        }

        public final void writeLazy(byte value[], int offset, int length)
            throws IOException
        {
            write(value, offset, length);
        }

        public final void write(ByteBuffer value)
            throws IOException
        {
            int length = value.remaining();
            try
            {
                value.get(buffer, position, length);
                position += length;
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[] {
                    Integer.valueOf(position), Integer.valueOf(limit), Integer.valueOf(length)
                }), e);
            }
        }

        public final void writeLazy(ByteBuffer value)
            throws IOException
        {
            write(value);
        }

        public final void writeStringNoTag(String value)
            throws IOException
        {
            int oldPosition = position;
            try
            {
                int maxLength = value.length() * 3;
                int maxLengthVarIntSize = computeUInt32SizeNoTag(maxLength);
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if(minLengthVarIntSize == maxLengthVarIntSize)
                {
                    position = oldPosition + minLengthVarIntSize;
                    int newPosition = Utf8.encode(value, buffer, position, spaceLeft());
                    position = oldPosition;
                    int length = newPosition - oldPosition - minLengthVarIntSize;
                    writeUInt32NoTag(length);
                    position = newPosition;
                } else
                {
                    int length = Utf8.encodedLength(value);
                    writeUInt32NoTag(length);
                    position = Utf8.encode(value, buffer, position, spaceLeft());
                }
            }
            catch(Utf8.UnpairedSurrogateException e)
            {
                position = oldPosition;
                inefficientWriteStringNoTag(value, e);
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new OutOfSpaceException(e);
            }
        }

        public void flush()
        {
        }

        public final int spaceLeft()
        {
            return limit - position;
        }

        public final int getTotalBytesWritten()
        {
            return position - offset;
        }

        private final byte buffer[];
        private final int offset;
        private final int limit;
        private int position;

        ArrayEncoder(byte buffer[], int offset, int length)
        {
            if(buffer == null)
                throw new NullPointerException("buffer");
            if((offset | length | buffer.length - (offset + length)) < 0)
            {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[] {
                    Integer.valueOf(buffer.length), Integer.valueOf(offset), Integer.valueOf(length)
                }));
            } else
            {
                this.buffer = buffer;
                this.offset = offset;
                position = offset;
                limit = offset + length;
                return;
            }
        }
    }

    public static class OutOfSpaceException extends IOException
    {

        private static final long serialVersionUID = 0x9f95917c52ce6e25L;
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";

        OutOfSpaceException()
        {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(String explanationMessage)
        {
            super((new StringBuilder()).append("CodedOutputStream was writing to a flat byte array and ran out of space.: ").append(explanationMessage).toString());
        }

        OutOfSpaceException(Throwable cause)
        {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", cause);
        }

        OutOfSpaceException(String explanationMessage, Throwable cause)
        {
            super((new StringBuilder()).append("CodedOutputStream was writing to a flat byte array and ran out of space.: ").append(explanationMessage).toString(), cause);
        }
    }


    static int computePreferredBufferSize(int dataLength)
    {
        if(dataLength > 4096)
            return 4096;
        else
            return dataLength;
    }

    public static CodedOutputStream newInstance(OutputStream output)
    {
        return newInstance(output, 4096);
    }

    public static CodedOutputStream newInstance(OutputStream output, int bufferSize)
    {
        return new OutputStreamEncoder(output, bufferSize);
    }

    public static CodedOutputStream newInstance(byte flatArray[])
    {
        return newInstance(flatArray, 0, flatArray.length);
    }

    public static CodedOutputStream newInstance(byte flatArray[], int offset, int length)
    {
        return new ArrayEncoder(flatArray, offset, length);
    }

    public static CodedOutputStream newInstance(ByteBuffer buffer)
    {
        if(buffer.hasArray())
            return new HeapNioEncoder(buffer);
        if(buffer.isDirect() && !buffer.isReadOnly())
            return UnsafeDirectNioEncoder.isSupported() ? newUnsafeInstance(buffer) : newSafeInstance(buffer);
        else
            throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    static CodedOutputStream newUnsafeInstance(ByteBuffer buffer)
    {
        return new UnsafeDirectNioEncoder(buffer);
    }

    static CodedOutputStream newSafeInstance(ByteBuffer buffer)
    {
        return new SafeDirectNioEncoder(buffer);
    }

    public void useDeterministicSerialization()
    {
        serializationDeterministic = true;
    }

    boolean isSerializationDeterministic()
    {
        return serializationDeterministic;
    }

    /**
     * @deprecated Method newInstance is deprecated
     */

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer, int unused)
    {
        return newInstance(byteBuffer);
    }

    static CodedOutputStream newInstance(ByteOutput byteOutput, int bufferSize)
    {
        if(bufferSize < 0)
            throw new IllegalArgumentException("bufferSize must be positive");
        else
            return new ByteOutputEncoder(byteOutput, bufferSize);
    }

    private CodedOutputStream()
    {
    }

    public abstract void writeTag(int i, int j)
        throws IOException;

    public abstract void writeInt32(int i, int j)
        throws IOException;

    public abstract void writeUInt32(int i, int j)
        throws IOException;

    public final void writeSInt32(int fieldNumber, int value)
        throws IOException
    {
        writeUInt32(fieldNumber, encodeZigZag32(value));
    }

    public abstract void writeFixed32(int i, int j)
        throws IOException;

    public final void writeSFixed32(int fieldNumber, int value)
        throws IOException
    {
        writeFixed32(fieldNumber, value);
    }

    public final void writeInt64(int fieldNumber, long value)
        throws IOException
    {
        writeUInt64(fieldNumber, value);
    }

    public abstract void writeUInt64(int i, long l)
        throws IOException;

    public final void writeSInt64(int fieldNumber, long value)
        throws IOException
    {
        writeUInt64(fieldNumber, encodeZigZag64(value));
    }

    public abstract void writeFixed64(int i, long l)
        throws IOException;

    public final void writeSFixed64(int fieldNumber, long value)
        throws IOException
    {
        writeFixed64(fieldNumber, value);
    }

    public final void writeFloat(int fieldNumber, float value)
        throws IOException
    {
        writeFixed32(fieldNumber, Float.floatToRawIntBits(value));
    }

    public final void writeDouble(int fieldNumber, double value)
        throws IOException
    {
        writeFixed64(fieldNumber, Double.doubleToRawLongBits(value));
    }

    public abstract void writeBool(int i, boolean flag)
        throws IOException;

    public final void writeEnum(int fieldNumber, int value)
        throws IOException
    {
        writeInt32(fieldNumber, value);
    }

    public abstract void writeString(int i, String s)
        throws IOException;

    public abstract void writeBytes(int i, ByteString bytestring)
        throws IOException;

    public abstract void writeByteArray(int i, byte abyte0[])
        throws IOException;

    public abstract void writeByteArray(int i, byte abyte0[], int j, int k)
        throws IOException;

    public abstract void writeByteBuffer(int i, ByteBuffer bytebuffer)
        throws IOException;

    public final void writeRawByte(byte value)
        throws IOException
    {
        write(value);
    }

    public final void writeRawByte(int value)
        throws IOException
    {
        write((byte)value);
    }

    public final void writeRawBytes(byte value[])
        throws IOException
    {
        write(value, 0, value.length);
    }

    public final void writeRawBytes(byte value[], int offset, int length)
        throws IOException
    {
        write(value, offset, length);
    }

    public final void writeRawBytes(ByteString value)
        throws IOException
    {
        value.writeTo(this);
    }

    public abstract void writeRawBytes(ByteBuffer bytebuffer)
        throws IOException;

    public abstract void writeMessage(int i, MessageLite messagelite)
        throws IOException;

    abstract void writeMessage(int i, MessageLite messagelite, Schema schema)
        throws IOException;

    public abstract void writeMessageSetExtension(int i, MessageLite messagelite)
        throws IOException;

    public abstract void writeRawMessageSetExtension(int i, ByteString bytestring)
        throws IOException;

    public abstract void writeInt32NoTag(int i)
        throws IOException;

    public abstract void writeUInt32NoTag(int i)
        throws IOException;

    public final void writeSInt32NoTag(int value)
        throws IOException
    {
        writeUInt32NoTag(encodeZigZag32(value));
    }

    public abstract void writeFixed32NoTag(int i)
        throws IOException;

    public final void writeSFixed32NoTag(int value)
        throws IOException
    {
        writeFixed32NoTag(value);
    }

    public final void writeInt64NoTag(long value)
        throws IOException
    {
        writeUInt64NoTag(value);
    }

    public abstract void writeUInt64NoTag(long l)
        throws IOException;

    public final void writeSInt64NoTag(long value)
        throws IOException
    {
        writeUInt64NoTag(encodeZigZag64(value));
    }

    public abstract void writeFixed64NoTag(long l)
        throws IOException;

    public final void writeSFixed64NoTag(long value)
        throws IOException
    {
        writeFixed64NoTag(value);
    }

    public final void writeFloatNoTag(float value)
        throws IOException
    {
        writeFixed32NoTag(Float.floatToRawIntBits(value));
    }

    public final void writeDoubleNoTag(double value)
        throws IOException
    {
        writeFixed64NoTag(Double.doubleToRawLongBits(value));
    }

    public final void writeBoolNoTag(boolean value)
        throws IOException
    {
        write((byte)(value ? 1 : 0));
    }

    public final void writeEnumNoTag(int value)
        throws IOException
    {
        writeInt32NoTag(value);
    }

    public abstract void writeStringNoTag(String s)
        throws IOException;

    public abstract void writeBytesNoTag(ByteString bytestring)
        throws IOException;

    public final void writeByteArrayNoTag(byte value[])
        throws IOException
    {
        writeByteArrayNoTag(value, 0, value.length);
    }

    public abstract void writeMessageNoTag(MessageLite messagelite)
        throws IOException;

    abstract void writeMessageNoTag(MessageLite messagelite, Schema schema)
        throws IOException;

    public abstract void write(byte byte0)
        throws IOException;

    public abstract void write(byte abyte0[], int i, int j)
        throws IOException;

    public abstract void writeLazy(byte abyte0[], int i, int j)
        throws IOException;

    public abstract void write(ByteBuffer bytebuffer)
        throws IOException;

    public abstract void writeLazy(ByteBuffer bytebuffer)
        throws IOException;

    public static int computeInt32Size(int fieldNumber, int value)
    {
        return computeTagSize(fieldNumber) + computeInt32SizeNoTag(value);
    }

    public static int computeUInt32Size(int fieldNumber, int value)
    {
        return computeTagSize(fieldNumber) + computeUInt32SizeNoTag(value);
    }

    public static int computeSInt32Size(int fieldNumber, int value)
    {
        return computeTagSize(fieldNumber) + computeSInt32SizeNoTag(value);
    }

    public static int computeFixed32Size(int fieldNumber, int value)
    {
        return computeTagSize(fieldNumber) + computeFixed32SizeNoTag(value);
    }

    public static int computeSFixed32Size(int fieldNumber, int value)
    {
        return computeTagSize(fieldNumber) + computeSFixed32SizeNoTag(value);
    }

    public static int computeInt64Size(int fieldNumber, long value)
    {
        return computeTagSize(fieldNumber) + computeInt64SizeNoTag(value);
    }

    public static int computeUInt64Size(int fieldNumber, long value)
    {
        return computeTagSize(fieldNumber) + computeUInt64SizeNoTag(value);
    }

    public static int computeSInt64Size(int fieldNumber, long value)
    {
        return computeTagSize(fieldNumber) + computeSInt64SizeNoTag(value);
    }

    public static int computeFixed64Size(int fieldNumber, long value)
    {
        return computeTagSize(fieldNumber) + computeFixed64SizeNoTag(value);
    }

    public static int computeSFixed64Size(int fieldNumber, long value)
    {
        return computeTagSize(fieldNumber) + computeSFixed64SizeNoTag(value);
    }

    public static int computeFloatSize(int fieldNumber, float value)
    {
        return computeTagSize(fieldNumber) + computeFloatSizeNoTag(value);
    }

    public static int computeDoubleSize(int fieldNumber, double value)
    {
        return computeTagSize(fieldNumber) + computeDoubleSizeNoTag(value);
    }

    public static int computeBoolSize(int fieldNumber, boolean value)
    {
        return computeTagSize(fieldNumber) + computeBoolSizeNoTag(value);
    }

    public static int computeEnumSize(int fieldNumber, int value)
    {
        return computeTagSize(fieldNumber) + computeEnumSizeNoTag(value);
    }

    public static int computeStringSize(int fieldNumber, String value)
    {
        return computeTagSize(fieldNumber) + computeStringSizeNoTag(value);
    }

    public static int computeBytesSize(int fieldNumber, ByteString value)
    {
        return computeTagSize(fieldNumber) + computeBytesSizeNoTag(value);
    }

    public static int computeByteArraySize(int fieldNumber, byte value[])
    {
        return computeTagSize(fieldNumber) + computeByteArraySizeNoTag(value);
    }

    public static int computeByteBufferSize(int fieldNumber, ByteBuffer value)
    {
        return computeTagSize(fieldNumber) + computeByteBufferSizeNoTag(value);
    }

    public static int computeLazyFieldSize(int fieldNumber, LazyFieldLite value)
    {
        return computeTagSize(fieldNumber) + computeLazyFieldSizeNoTag(value);
    }

    public static int computeMessageSize(int fieldNumber, MessageLite value)
    {
        return computeTagSize(fieldNumber) + computeMessageSizeNoTag(value);
    }

    static int computeMessageSize(int fieldNumber, MessageLite value, Schema schema)
    {
        return computeTagSize(fieldNumber) + computeMessageSizeNoTag(value, schema);
    }

    public static int computeMessageSetExtensionSize(int fieldNumber, MessageLite value)
    {
        return computeTagSize(1) * 2 + computeUInt32Size(2, fieldNumber) + computeMessageSize(3, value);
    }

    public static int computeRawMessageSetExtensionSize(int fieldNumber, ByteString value)
    {
        return computeTagSize(1) * 2 + computeUInt32Size(2, fieldNumber) + computeBytesSize(3, value);
    }

    public static int computeLazyFieldMessageSetExtensionSize(int fieldNumber, LazyFieldLite value)
    {
        return computeTagSize(1) * 2 + computeUInt32Size(2, fieldNumber) + computeLazyFieldSize(3, value);
    }

    public static int computeTagSize(int fieldNumber)
    {
        return computeUInt32SizeNoTag(WireFormat.makeTag(fieldNumber, 0));
    }

    public static int computeInt32SizeNoTag(int value)
    {
        if(value >= 0)
            return computeUInt32SizeNoTag(value);
        else
            return 10;
    }

    public static int computeUInt32SizeNoTag(int value)
    {
        if((value & 0xffffff80) == 0)
            return 1;
        if((value & 0xffffc000) == 0)
            return 2;
        if((value & 0xffe00000) == 0)
            return 3;
        return (value & 0xf0000000) != 0 ? 5 : 4;
    }

    public static int computeSInt32SizeNoTag(int value)
    {
        return computeUInt32SizeNoTag(encodeZigZag32(value));
    }

    public static int computeFixed32SizeNoTag(int unused)
    {
        return 4;
    }

    public static int computeSFixed32SizeNoTag(int unused)
    {
        return 4;
    }

    public static int computeInt64SizeNoTag(long value)
    {
        return computeUInt64SizeNoTag(value);
    }

    public static int computeUInt64SizeNoTag(long value)
    {
        if((value & -128L) == 0L)
            return 1;
        if(value < 0L)
            return 10;
        int n = 2;
        if((value & 0xfffffff800000000L) != 0L)
        {
            n += 4;
            value >>>= 28;
        }
        if((value & 0xffffffffffe00000L) != 0L)
        {
            n += 2;
            value >>>= 14;
        }
        if((value & -16384L) != 0L)
            n++;
        return n;
    }

    public static int computeSInt64SizeNoTag(long value)
    {
        return computeUInt64SizeNoTag(encodeZigZag64(value));
    }

    public static int computeFixed64SizeNoTag(long unused)
    {
        return 8;
    }

    public static int computeSFixed64SizeNoTag(long unused)
    {
        return 8;
    }

    public static int computeFloatSizeNoTag(float unused)
    {
        return 4;
    }

    public static int computeDoubleSizeNoTag(double unused)
    {
        return 8;
    }

    public static int computeBoolSizeNoTag(boolean unused)
    {
        return 1;
    }

    public static int computeEnumSizeNoTag(int value)
    {
        return computeInt32SizeNoTag(value);
    }

    public static int computeStringSizeNoTag(String value)
    {
        int length;
        try
        {
            length = Utf8.encodedLength(value);
        }
        catch(Utf8.UnpairedSurrogateException e)
        {
            byte bytes[] = value.getBytes(Internal.UTF_8);
            length = bytes.length;
        }
        return computeLengthDelimitedFieldSize(length);
    }

    public static int computeLazyFieldSizeNoTag(LazyFieldLite value)
    {
        return computeLengthDelimitedFieldSize(value.getSerializedSize());
    }

    public static int computeBytesSizeNoTag(ByteString value)
    {
        return computeLengthDelimitedFieldSize(value.size());
    }

    public static int computeByteArraySizeNoTag(byte value[])
    {
        return computeLengthDelimitedFieldSize(value.length);
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer value)
    {
        return computeLengthDelimitedFieldSize(value.capacity());
    }

    public static int computeMessageSizeNoTag(MessageLite value)
    {
        return computeLengthDelimitedFieldSize(value.getSerializedSize());
    }

    static int computeMessageSizeNoTag(MessageLite value, Schema schema)
    {
        return computeLengthDelimitedFieldSize(((AbstractMessageLite)value).getSerializedSize(schema));
    }

    static int computeLengthDelimitedFieldSize(int fieldLength)
    {
        return computeUInt32SizeNoTag(fieldLength) + fieldLength;
    }

    public static int encodeZigZag32(int n)
    {
        return n << 1 ^ n >> 31;
    }

    public static long encodeZigZag64(long n)
    {
        return n << 1 ^ n >> 63;
    }

    public abstract void flush()
        throws IOException;

    public abstract int spaceLeft();

    public final void checkNoSpaceLeft()
    {
        if(spaceLeft() != 0)
            throw new IllegalStateException("Did not write as much data as expected.");
        else
            return;
    }

    public abstract int getTotalBytesWritten();

    abstract void writeByteArrayNoTag(byte abyte0[], int i, int j)
        throws IOException;

    final void inefficientWriteStringNoTag(String value, Utf8.UnpairedSurrogateException cause)
        throws IOException
    {
        logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", cause);
        byte bytes[] = value.getBytes(Internal.UTF_8);
        try
        {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        }
        catch(IndexOutOfBoundsException e)
        {
            throw new OutOfSpaceException(e);
        }
    }

    /**
     * @deprecated Method writeGroup is deprecated
     */

    public final void writeGroup(int fieldNumber, MessageLite value)
        throws IOException
    {
        writeTag(fieldNumber, 3);
        writeGroupNoTag(value);
        writeTag(fieldNumber, 4);
    }

    /**
     * @deprecated Method writeGroup is deprecated
     */

    final void writeGroup(int fieldNumber, MessageLite value, Schema schema)
        throws IOException
    {
        writeTag(fieldNumber, 3);
        writeGroupNoTag(value, schema);
        writeTag(fieldNumber, 4);
    }

    /**
     * @deprecated Method writeGroupNoTag is deprecated
     */

    public final void writeGroupNoTag(MessageLite value)
        throws IOException
    {
        value.writeTo(this);
    }

    /**
     * @deprecated Method writeGroupNoTag is deprecated
     */

    final void writeGroupNoTag(MessageLite value, Schema schema)
        throws IOException
    {
        schema.writeTo(value, wrapper);
    }

    /**
     * @deprecated Method computeGroupSize is deprecated
     */

    public static int computeGroupSize(int fieldNumber, MessageLite value)
    {
        return computeTagSize(fieldNumber) * 2 + value.getSerializedSize();
    }

    /**
     * @deprecated Method computeGroupSize is deprecated
     */

    static int computeGroupSize(int fieldNumber, MessageLite value, Schema schema)
    {
        return computeTagSize(fieldNumber) * 2 + computeGroupSizeNoTag(value, schema);
    }

    /**
     * @deprecated Method computeGroupSizeNoTag is deprecated
     */

    public static int computeGroupSizeNoTag(MessageLite value)
    {
        return value.getSerializedSize();
    }

    /**
     * @deprecated Method computeGroupSizeNoTag is deprecated
     */

    static int computeGroupSizeNoTag(MessageLite value, Schema schema)
    {
        return ((AbstractMessageLite)value).getSerializedSize(schema);
    }

    /**
     * @deprecated Method writeRawVarint32 is deprecated
     */

    public final void writeRawVarint32(int value)
        throws IOException
    {
        writeUInt32NoTag(value);
    }

    /**
     * @deprecated Method writeRawVarint64 is deprecated
     */

    public final void writeRawVarint64(long value)
        throws IOException
    {
        writeUInt64NoTag(value);
    }

    /**
     * @deprecated Method computeRawVarint32Size is deprecated
     */

    public static int computeRawVarint32Size(int value)
    {
        return computeUInt32SizeNoTag(value);
    }

    /**
     * @deprecated Method computeRawVarint64Size is deprecated
     */

    public static int computeRawVarint64Size(long value)
    {
        return computeUInt64SizeNoTag(value);
    }

    /**
     * @deprecated Method writeRawLittleEndian32 is deprecated
     */

    public final void writeRawLittleEndian32(int value)
        throws IOException
    {
        writeFixed32NoTag(value);
    }

    /**
     * @deprecated Method writeRawLittleEndian64 is deprecated
     */

    public final void writeRawLittleEndian64(long value)
        throws IOException
    {
        writeFixed64NoTag(value);
    }


    private static final Logger logger = Logger.getLogger(com/google/protobuf/CodedOutputStream.getName());
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = UnsafeUtil.hasUnsafeArrayOperations();
    CodedOutputStreamWriter wrapper;
    /**
     * @deprecated Field LITTLE_ENDIAN_32_SIZE is deprecated
     */
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    public static final int DEFAULT_BUFFER_SIZE = 4096;
    private boolean serializationDeterministic;


}
