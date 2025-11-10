// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryWriter.java

package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            ByteOutput, WireFormat, BufferAllocator, IntArrayList, 
//            LongArrayList, FloatArrayList, DoubleArrayList, BooleanArrayList, 
//            LazyStringList, ByteString, Writer, Internal, 
//            MapEntryLite, Schema, AllocatedBuffer, UnsafeUtil, 
//            Protobuf, CodedOutputStream, Utf8

abstract class BinaryWriter extends ByteOutput
    implements Writer
{
    private static final class UnsafeDirectWriter extends BinaryWriter
    {

        private static boolean isSupported()
        {
            return UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private void nextBuffer()
        {
            nextBuffer(newDirectBuffer());
        }

        private void nextBuffer(int capacity)
        {
            nextBuffer(newDirectBuffer(capacity));
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer)
        {
            if(!allocatedBuffer.hasNioBuffer())
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            ByteBuffer nioBuffer = allocatedBuffer.nioBuffer();
            if(!nioBuffer.isDirect())
            {
                throw new RuntimeException("Allocator returned non-direct buffer");
            } else
            {
                finishCurrentBuffer();
                buffers.addFirst(allocatedBuffer);
                buffer = nioBuffer;
                buffer.limit(buffer.capacity());
                buffer.position(0);
                bufferOffset = UnsafeUtil.addressOffset(buffer);
                limitMinusOne = bufferOffset + (long)(buffer.limit() - 1);
                pos = limitMinusOne;
                return;
            }
        }

        public int getTotalBytesWritten()
        {
            return totalDoneBytes + bytesWrittenToCurrentBuffer();
        }

        private int bytesWrittenToCurrentBuffer()
        {
            return (int)(limitMinusOne - pos);
        }

        private int spaceLeft()
        {
            return bufferPos() + 1;
        }

        void finishCurrentBuffer()
        {
            if(buffer != null)
            {
                totalDoneBytes += bytesWrittenToCurrentBuffer();
                buffer.position(bufferPos() + 1);
                buffer = null;
                pos = 0L;
                limitMinusOne = 0L;
            }
        }

        private int bufferPos()
        {
            return (int)(pos - bufferOffset);
        }

        public void writeUInt32(int fieldNumber, int value)
        {
            requireSpace(10);
            writeVarint32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeInt32(int fieldNumber, int value)
        {
            requireSpace(15);
            writeInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt32(int fieldNumber, int value)
        {
            requireSpace(10);
            writeSInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed32(int fieldNumber, int value)
        {
            requireSpace(9);
            writeFixed32(value);
            writeTag(fieldNumber, 5);
        }

        public void writeUInt64(int fieldNumber, long value)
        {
            requireSpace(15);
            writeVarint64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt64(int fieldNumber, long value)
        {
            requireSpace(15);
            writeSInt64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed64(int fieldNumber, long value)
        {
            requireSpace(13);
            writeFixed64(value);
            writeTag(fieldNumber, 1);
        }

        public void writeBool(int fieldNumber, boolean value)
        {
            requireSpace(6);
            write((byte)(value ? 1 : 0));
            writeTag(fieldNumber, 0);
        }

        public void writeString(int fieldNumber, String value)
        {
            int prevBytes = getTotalBytesWritten();
            writeString(value);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeBytes(int fieldNumber, ByteString value)
        {
            try
            {
                value.writeToReverse(this);
            }
            catch(IOException e)
            {
                throw new RuntimeException(e);
            }
            requireSpace(10);
            writeVarint32(value.size());
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            schema.writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeGroup(int fieldNumber, Object value)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            Protobuf.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        public void writeGroup(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        /**
         * @deprecated Method writeStartGroup is deprecated
         */

        public void writeStartGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 3);
        }

        /**
         * @deprecated Method writeEndGroup is deprecated
         */

        public void writeEndGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 4);
        }

        void writeInt32(int value)
        {
            if(value >= 0)
                writeVarint32(value);
            else
                writeVarint64(value);
        }

        void writeSInt32(int value)
        {
            writeVarint32(CodedOutputStream.encodeZigZag32(value));
        }

        void writeSInt64(long value)
        {
            writeVarint64(CodedOutputStream.encodeZigZag64(value));
        }

        void writeBool(boolean value)
        {
            write((byte)(value ? 1 : 0));
        }

        void writeTag(int fieldNumber, int wireType)
        {
            writeVarint32(WireFormat.makeTag(fieldNumber, wireType));
        }

        void writeVarint32(int value)
        {
            if((value & 0xffffff80) == 0)
                writeVarint32OneByte(value);
            else
            if((value & 0xffffc000) == 0)
                writeVarint32TwoBytes(value);
            else
            if((value & 0xffe00000) == 0)
                writeVarint32ThreeBytes(value);
            else
            if((value & 0xf0000000) == 0)
                writeVarint32FourBytes(value);
            else
                writeVarint32FiveBytes(value);
        }

        private void writeVarint32OneByte(int value)
        {
            UnsafeUtil.putByte(pos--, (byte)value);
        }

        private void writeVarint32TwoBytes(int value)
        {
            UnsafeUtil.putByte(pos--, (byte)(value >>> 7));
            UnsafeUtil.putByte(pos--, (byte)(value & 0x7f | 0x80));
        }

        private void writeVarint32ThreeBytes(int value)
        {
            UnsafeUtil.putByte(pos--, (byte)(value >>> 14));
            UnsafeUtil.putByte(pos--, (byte)(value >>> 7 & 0x7f | 0x80));
            UnsafeUtil.putByte(pos--, (byte)(value & 0x7f | 0x80));
        }

        private void writeVarint32FourBytes(int value)
        {
            UnsafeUtil.putByte(pos--, (byte)(value >>> 21));
            UnsafeUtil.putByte(pos--, (byte)(value >>> 14 & 0x7f | 0x80));
            UnsafeUtil.putByte(pos--, (byte)(value >>> 7 & 0x7f | 0x80));
            UnsafeUtil.putByte(pos--, (byte)(value & 0x7f | 0x80));
        }

        private void writeVarint32FiveBytes(int value)
        {
            UnsafeUtil.putByte(pos--, (byte)(value >>> 28));
            UnsafeUtil.putByte(pos--, (byte)(value >>> 21 & 0x7f | 0x80));
            UnsafeUtil.putByte(pos--, (byte)(value >>> 14 & 0x7f | 0x80));
            UnsafeUtil.putByte(pos--, (byte)(value >>> 7 & 0x7f | 0x80));
            UnsafeUtil.putByte(pos--, (byte)(value & 0x7f | 0x80));
        }

        void writeVarint64(long value)
        {
            switch(BinaryWriter.computeUInt64SizeNoTag(value))
            {
            case 1: // '\001'
                writeVarint64OneByte(value);
                break;

            case 2: // '\002'
                writeVarint64TwoBytes(value);
                break;

            case 3: // '\003'
                writeVarint64ThreeBytes(value);
                break;

            case 4: // '\004'
                writeVarint64FourBytes(value);
                break;

            case 5: // '\005'
                writeVarint64FiveBytes(value);
                break;

            case 6: // '\006'
                writeVarint64SixBytes(value);
                break;

            case 7: // '\007'
                writeVarint64SevenBytes(value);
                break;

            case 8: // '\b'
                writeVarint64EightBytes(value);
                break;

            case 9: // '\t'
                writeVarint64NineBytes(value);
                break;

            case 10: // '\n'
                writeVarint64TenBytes(value);
                break;
            }
        }

        private void writeVarint64OneByte(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)value);
        }

        private void writeVarint64TwoBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7));
            UnsafeUtil.putByte(pos--, (byte)((int)value & 0x7f | 0x80));
        }

        private void writeVarint64ThreeBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)((int)value >>> 14));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64FourBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 21));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64FiveBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 28));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64SixBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 35));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64SevenBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 42));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64EightBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 49));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 42 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64NineBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 56));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 49 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 42 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64TenBytes(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 63));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 56 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 49 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 42 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(pos--, (byte)(int)(value & 127L | 128L));
        }

        void writeFixed32(int value)
        {
            UnsafeUtil.putByte(pos--, (byte)(value >> 24 & 0xff));
            UnsafeUtil.putByte(pos--, (byte)(value >> 16 & 0xff));
            UnsafeUtil.putByte(pos--, (byte)(value >> 8 & 0xff));
            UnsafeUtil.putByte(pos--, (byte)(value & 0xff));
        }

        void writeFixed64(long value)
        {
            UnsafeUtil.putByte(pos--, (byte)((int)(value >> 56) & 0xff));
            UnsafeUtil.putByte(pos--, (byte)((int)(value >> 48) & 0xff));
            UnsafeUtil.putByte(pos--, (byte)((int)(value >> 40) & 0xff));
            UnsafeUtil.putByte(pos--, (byte)((int)(value >> 32) & 0xff));
            UnsafeUtil.putByte(pos--, (byte)((int)(value >> 24) & 0xff));
            UnsafeUtil.putByte(pos--, (byte)((int)(value >> 16) & 0xff));
            UnsafeUtil.putByte(pos--, (byte)((int)(value >> 8) & 0xff));
            UnsafeUtil.putByte(pos--, (byte)((int)value & 0xff));
        }

        void writeString(String in)
        {
            requireSpace(in.length());
            int i;
            char c;
            for(i = in.length() - 1; i >= 0 && (c = in.charAt(i)) < '\200'; i--)
                UnsafeUtil.putByte(pos--, (byte)c);

            if(i == -1)
                return;
            for(; i >= 0; i--)
            {
                char c = in.charAt(i);
                if(c < '\200' && pos >= bufferOffset)
                {
                    UnsafeUtil.putByte(pos--, (byte)c);
                    continue;
                }
                if(c < '\u0800' && pos > bufferOffset)
                {
                    UnsafeUtil.putByte(pos--, (byte)(0x80 | 0x3f & c));
                    UnsafeUtil.putByte(pos--, (byte)(0x3c0 | c >>> 6));
                    continue;
                }
                if((c < '\uD800' || '\uDFFF' < c) && pos > bufferOffset + 1L)
                {
                    UnsafeUtil.putByte(pos--, (byte)(0x80 | 0x3f & c));
                    UnsafeUtil.putByte(pos--, (byte)(0x80 | 0x3f & c >>> 6));
                    UnsafeUtil.putByte(pos--, (byte)(0x1e0 | c >>> 12));
                    continue;
                }
                if(pos > bufferOffset + 2L)
                {
                    char high;
                    if(i == 0 || !Character.isSurrogatePair(high = in.charAt(i - 1), c))
                        throw new Utf8.UnpairedSurrogateException(i - 1, i);
                    i--;
                    int codePoint = Character.toCodePoint(high, c);
                    UnsafeUtil.putByte(pos--, (byte)(0x80 | 0x3f & codePoint));
                    UnsafeUtil.putByte(pos--, (byte)(0x80 | 0x3f & codePoint >>> 6));
                    UnsafeUtil.putByte(pos--, (byte)(0x80 | 0x3f & codePoint >>> 12));
                    UnsafeUtil.putByte(pos--, (byte)(0xf0 | codePoint >>> 18));
                } else
                {
                    requireSpace(i);
                    i++;
                }
            }

        }

        public void write(byte value)
        {
            UnsafeUtil.putByte(pos--, value);
        }

        public void write(byte value[], int offset, int length)
        {
            if(spaceLeft() < length)
                nextBuffer(length);
            pos -= length;
            buffer.position(bufferPos() + 1);
            buffer.put(value, offset, length);
        }

        public void writeLazy(byte value[], int offset, int length)
        {
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value, offset, length));
                nextBuffer();
                return;
            } else
            {
                pos -= length;
                buffer.position(bufferPos() + 1);
                buffer.put(value, offset, length);
                return;
            }
        }

        public void write(ByteBuffer value)
        {
            int length = value.remaining();
            if(spaceLeft() < length)
                nextBuffer(length);
            pos -= length;
            buffer.position(bufferPos() + 1);
            buffer.put(value);
        }

        public void writeLazy(ByteBuffer value)
        {
            int length = value.remaining();
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value));
                nextBuffer();
                return;
            } else
            {
                pos -= length;
                buffer.position(bufferPos() + 1);
                buffer.put(value);
                return;
            }
        }

        void requireSpace(int size)
        {
            if(spaceLeft() < size)
                nextBuffer(size);
        }

        private ByteBuffer buffer;
        private long bufferOffset;
        private long limitMinusOne;
        private long pos;


        UnsafeDirectWriter(BufferAllocator alloc, int chunkSize)
        {
            super(alloc, chunkSize, null);
            nextBuffer();
        }
    }

    private static final class SafeDirectWriter extends BinaryWriter
    {

        private void nextBuffer()
        {
            nextBuffer(newDirectBuffer());
        }

        private void nextBuffer(int capacity)
        {
            nextBuffer(newDirectBuffer(capacity));
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer)
        {
            if(!allocatedBuffer.hasNioBuffer())
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            ByteBuffer nioBuffer = allocatedBuffer.nioBuffer();
            if(!nioBuffer.isDirect())
            {
                throw new RuntimeException("Allocator returned non-direct buffer");
            } else
            {
                finishCurrentBuffer();
                buffers.addFirst(allocatedBuffer);
                buffer = nioBuffer;
                buffer.limit(buffer.capacity());
                buffer.position(0);
                buffer.order(ByteOrder.LITTLE_ENDIAN);
                limitMinusOne = buffer.limit() - 1;
                pos = limitMinusOne;
                return;
            }
        }

        public int getTotalBytesWritten()
        {
            return totalDoneBytes + bytesWrittenToCurrentBuffer();
        }

        private int bytesWrittenToCurrentBuffer()
        {
            return limitMinusOne - pos;
        }

        private int spaceLeft()
        {
            return pos + 1;
        }

        void finishCurrentBuffer()
        {
            if(buffer != null)
            {
                totalDoneBytes += bytesWrittenToCurrentBuffer();
                buffer.position(pos + 1);
                buffer = null;
                pos = 0;
                limitMinusOne = 0;
            }
        }

        public void writeUInt32(int fieldNumber, int value)
        {
            requireSpace(10);
            writeVarint32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeInt32(int fieldNumber, int value)
        {
            requireSpace(15);
            writeInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt32(int fieldNumber, int value)
        {
            requireSpace(10);
            writeSInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed32(int fieldNumber, int value)
        {
            requireSpace(9);
            writeFixed32(value);
            writeTag(fieldNumber, 5);
        }

        public void writeUInt64(int fieldNumber, long value)
        {
            requireSpace(15);
            writeVarint64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt64(int fieldNumber, long value)
        {
            requireSpace(15);
            writeSInt64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed64(int fieldNumber, long value)
        {
            requireSpace(13);
            writeFixed64(value);
            writeTag(fieldNumber, 1);
        }

        public void writeBool(int fieldNumber, boolean value)
        {
            requireSpace(6);
            write((byte)(value ? 1 : 0));
            writeTag(fieldNumber, 0);
        }

        public void writeString(int fieldNumber, String value)
        {
            int prevBytes = getTotalBytesWritten();
            writeString(value);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeBytes(int fieldNumber, ByteString value)
        {
            try
            {
                value.writeToReverse(this);
            }
            catch(IOException e)
            {
                throw new RuntimeException(e);
            }
            requireSpace(10);
            writeVarint32(value.size());
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            schema.writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        /**
         * @deprecated Method writeGroup is deprecated
         */

        public void writeGroup(int fieldNumber, Object value)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            Protobuf.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        public void writeGroup(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        /**
         * @deprecated Method writeStartGroup is deprecated
         */

        public void writeStartGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 3);
        }

        /**
         * @deprecated Method writeEndGroup is deprecated
         */

        public void writeEndGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 4);
        }

        void writeInt32(int value)
        {
            if(value >= 0)
                writeVarint32(value);
            else
                writeVarint64(value);
        }

        void writeSInt32(int value)
        {
            writeVarint32(CodedOutputStream.encodeZigZag32(value));
        }

        void writeSInt64(long value)
        {
            writeVarint64(CodedOutputStream.encodeZigZag64(value));
        }

        void writeBool(boolean value)
        {
            write((byte)(value ? 1 : 0));
        }

        void writeTag(int fieldNumber, int wireType)
        {
            writeVarint32(WireFormat.makeTag(fieldNumber, wireType));
        }

        void writeVarint32(int value)
        {
            if((value & 0xffffff80) == 0)
                writeVarint32OneByte(value);
            else
            if((value & 0xffffc000) == 0)
                writeVarint32TwoBytes(value);
            else
            if((value & 0xffe00000) == 0)
                writeVarint32ThreeBytes(value);
            else
            if((value & 0xf0000000) == 0)
                writeVarint32FourBytes(value);
            else
                writeVarint32FiveBytes(value);
        }

        private void writeVarint32OneByte(int value)
        {
            buffer.put(pos--, (byte)value);
        }

        private void writeVarint32TwoBytes(int value)
        {
            pos -= 2;
            buffer.putShort(pos + 1, (short)((value & 0x3f80) << 1 | (value & 0x7f | 0x80)));
        }

        private void writeVarint32ThreeBytes(int value)
        {
            pos -= 3;
            buffer.putInt(pos, (value & 0x1fc000) << 10 | (value & 0x3f80 | 0x4000) << 9 | (value & 0x7f | 0x80) << 8);
        }

        private void writeVarint32FourBytes(int value)
        {
            pos -= 4;
            buffer.putInt(pos + 1, (value & 0xfe00000) << 3 | (value & 0x1fc000 | 0x200000) << 2 | (value & 0x3f80 | 0x4000) << 1 | (value & 0x7f | 0x80));
        }

        private void writeVarint32FiveBytes(int value)
        {
            buffer.put(pos--, (byte)(value >>> 28));
            pos -= 4;
            buffer.putInt(pos + 1, (value >>> 21 & 0x7f | 0x80) << 24 | (value >>> 14 & 0x7f | 0x80) << 16 | (value >>> 7 & 0x7f | 0x80) << 8 | (value & 0x7f | 0x80));
        }

        void writeVarint64(long value)
        {
            switch(BinaryWriter.computeUInt64SizeNoTag(value))
            {
            case 1: // '\001'
                writeVarint64OneByte(value);
                break;

            case 2: // '\002'
                writeVarint64TwoBytes(value);
                break;

            case 3: // '\003'
                writeVarint64ThreeBytes(value);
                break;

            case 4: // '\004'
                writeVarint64FourBytes(value);
                break;

            case 5: // '\005'
                writeVarint64FiveBytes(value);
                break;

            case 6: // '\006'
                writeVarint64SixBytes(value);
                break;

            case 7: // '\007'
                writeVarint64SevenBytes(value);
                break;

            case 8: // '\b'
                writeVarint64EightBytes(value);
                break;

            case 9: // '\t'
                writeVarint64NineBytes(value);
                break;

            case 10: // '\n'
                writeVarint64TenBytes(value);
                break;
            }
        }

        private void writeVarint64OneByte(long value)
        {
            writeVarint32OneByte((int)value);
        }

        private void writeVarint64TwoBytes(long value)
        {
            writeVarint32TwoBytes((int)value);
        }

        private void writeVarint64ThreeBytes(long value)
        {
            writeVarint32ThreeBytes((int)value);
        }

        private void writeVarint64FourBytes(long value)
        {
            writeVarint32FourBytes((int)value);
        }

        private void writeVarint64FiveBytes(long value)
        {
            pos -= 5;
            buffer.putLong(pos - 2, (value & 0x7f0000000L) << 28 | (value & 0xfe00000L | 0x10000000L) << 27 | (value & 0x1fc000L | 0x200000L) << 26 | (value & 16256L | 16384L) << 25 | (value & 127L | 128L) << 24);
        }

        private void writeVarint64SixBytes(long value)
        {
            pos -= 6;
            buffer.putLong(pos - 1, (value & 0x3f800000000L) << 21 | (value & 0x7f0000000L | 0x800000000L) << 20 | (value & 0xfe00000L | 0x10000000L) << 19 | (value & 0x1fc000L | 0x200000L) << 18 | (value & 16256L | 16384L) << 17 | (value & 127L | 128L) << 16);
        }

        private void writeVarint64SevenBytes(long value)
        {
            pos -= 7;
            buffer.putLong(pos, (value & 0x1fc0000000000L) << 14 | (value & 0x3f800000000L | 0x40000000000L) << 13 | (value & 0x7f0000000L | 0x800000000L) << 12 | (value & 0xfe00000L | 0x10000000L) << 11 | (value & 0x1fc000L | 0x200000L) << 10 | (value & 16256L | 16384L) << 9 | (value & 127L | 128L) << 8);
        }

        private void writeVarint64EightBytes(long value)
        {
            pos -= 8;
            buffer.putLong(pos + 1, (value & 0xfe000000000000L) << 7 | (value & 0x1fc0000000000L | 0x2000000000000L) << 6 | (value & 0x3f800000000L | 0x40000000000L) << 5 | (value & 0x7f0000000L | 0x800000000L) << 4 | (value & 0xfe00000L | 0x10000000L) << 3 | (value & 0x1fc000L | 0x200000L) << 2 | (value & 16256L | 16384L) << 1 | (value & 127L | 128L));
        }

        private void writeVarint64EightBytesWithSign(long value)
        {
            pos -= 8;
            buffer.putLong(pos + 1, (value & 0xfe000000000000L | 0x100000000000000L) << 7 | (value & 0x1fc0000000000L | 0x2000000000000L) << 6 | (value & 0x3f800000000L | 0x40000000000L) << 5 | (value & 0x7f0000000L | 0x800000000L) << 4 | (value & 0xfe00000L | 0x10000000L) << 3 | (value & 0x1fc000L | 0x200000L) << 2 | (value & 16256L | 16384L) << 1 | (value & 127L | 128L));
        }

        private void writeVarint64NineBytes(long value)
        {
            buffer.put(pos--, (byte)(int)(value >>> 56));
            writeVarint64EightBytesWithSign(value & 0xffffffffffffffL);
        }

        private void writeVarint64TenBytes(long value)
        {
            buffer.put(pos--, (byte)(int)(value >>> 63));
            buffer.put(pos--, (byte)(int)(value >>> 56 & 127L | 128L));
            writeVarint64EightBytesWithSign(value & 0xffffffffffffffL);
        }

        void writeFixed32(int value)
        {
            pos -= 4;
            buffer.putInt(pos + 1, value);
        }

        void writeFixed64(long value)
        {
            pos -= 8;
            buffer.putLong(pos + 1, value);
        }

        void writeString(String in)
        {
            requireSpace(in.length());
            int i = in.length() - 1;
            pos -= i;
            char c;
            for(; i >= 0 && (c = in.charAt(i)) < '\200'; i--)
                buffer.put(pos + i, (byte)c);

            if(i == -1)
            {
                pos--;
                return;
            }
            pos += i;
            for(; i >= 0; i--)
            {
                char c = in.charAt(i);
                if(c < '\200' && pos >= 0)
                {
                    buffer.put(pos--, (byte)c);
                    continue;
                }
                if(c < '\u0800' && pos > 0)
                {
                    buffer.put(pos--, (byte)(0x80 | 0x3f & c));
                    buffer.put(pos--, (byte)(0x3c0 | c >>> 6));
                    continue;
                }
                if((c < '\uD800' || '\uDFFF' < c) && pos > 1)
                {
                    buffer.put(pos--, (byte)(0x80 | 0x3f & c));
                    buffer.put(pos--, (byte)(0x80 | 0x3f & c >>> 6));
                    buffer.put(pos--, (byte)(0x1e0 | c >>> 12));
                    continue;
                }
                if(pos > 2)
                {
                    char high = '\0';
                    if(i == 0 || !Character.isSurrogatePair(high = in.charAt(i - 1), c))
                        throw new Utf8.UnpairedSurrogateException(i - 1, i);
                    i--;
                    int codePoint = Character.toCodePoint(high, c);
                    buffer.put(pos--, (byte)(0x80 | 0x3f & codePoint));
                    buffer.put(pos--, (byte)(0x80 | 0x3f & codePoint >>> 6));
                    buffer.put(pos--, (byte)(0x80 | 0x3f & codePoint >>> 12));
                    buffer.put(pos--, (byte)(0xf0 | codePoint >>> 18));
                } else
                {
                    requireSpace(i);
                    i++;
                }
            }

        }

        public void write(byte value)
        {
            buffer.put(pos--, value);
        }

        public void write(byte value[], int offset, int length)
        {
            if(spaceLeft() < length)
                nextBuffer(length);
            pos -= length;
            buffer.position(pos + 1);
            buffer.put(value, offset, length);
        }

        public void writeLazy(byte value[], int offset, int length)
        {
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value, offset, length));
                nextBuffer();
                return;
            } else
            {
                pos -= length;
                buffer.position(pos + 1);
                buffer.put(value, offset, length);
                return;
            }
        }

        public void write(ByteBuffer value)
        {
            int length = value.remaining();
            if(spaceLeft() < length)
                nextBuffer(length);
            pos -= length;
            buffer.position(pos + 1);
            buffer.put(value);
        }

        public void writeLazy(ByteBuffer value)
        {
            int length = value.remaining();
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value));
                nextBuffer();
                return;
            } else
            {
                pos -= length;
                buffer.position(pos + 1);
                buffer.put(value);
                return;
            }
        }

        void requireSpace(int size)
        {
            if(spaceLeft() < size)
                nextBuffer(size);
        }

        private ByteBuffer buffer;
        private int limitMinusOne;
        private int pos;

        SafeDirectWriter(BufferAllocator alloc, int chunkSize)
        {
            super(alloc, chunkSize, null);
            nextBuffer();
        }
    }

    private static final class UnsafeHeapWriter extends BinaryWriter
    {

        static boolean isSupported()
        {
            return UnsafeUtil.hasUnsafeArrayOperations();
        }

        void finishCurrentBuffer()
        {
            if(allocatedBuffer != null)
            {
                totalDoneBytes += bytesWrittenToCurrentBuffer();
                allocatedBuffer.position((arrayPos() - allocatedBuffer.arrayOffset()) + 1);
                allocatedBuffer = null;
                pos = 0L;
                limitMinusOne = 0L;
            }
        }

        private int arrayPos()
        {
            return (int)pos;
        }

        private void nextBuffer()
        {
            nextBuffer(newHeapBuffer());
        }

        private void nextBuffer(int capacity)
        {
            nextBuffer(newHeapBuffer(capacity));
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer)
        {
            if(!allocatedBuffer.hasArray())
            {
                throw new RuntimeException("Allocator returned non-heap buffer");
            } else
            {
                finishCurrentBuffer();
                buffers.addFirst(allocatedBuffer);
                this.allocatedBuffer = allocatedBuffer;
                buffer = allocatedBuffer.array();
                int arrayOffset = allocatedBuffer.arrayOffset();
                limit = (long)arrayOffset + (long)allocatedBuffer.limit();
                offset = (long)arrayOffset + (long)allocatedBuffer.position();
                offsetMinusOne = offset - 1L;
                limitMinusOne = limit - 1L;
                pos = limitMinusOne;
                return;
            }
        }

        public int getTotalBytesWritten()
        {
            return totalDoneBytes + bytesWrittenToCurrentBuffer();
        }

        int bytesWrittenToCurrentBuffer()
        {
            return (int)(limitMinusOne - pos);
        }

        int spaceLeft()
        {
            return (int)(pos - offsetMinusOne);
        }

        public void writeUInt32(int fieldNumber, int value)
        {
            requireSpace(10);
            writeVarint32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeInt32(int fieldNumber, int value)
        {
            requireSpace(15);
            writeInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt32(int fieldNumber, int value)
        {
            requireSpace(10);
            writeSInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed32(int fieldNumber, int value)
        {
            requireSpace(9);
            writeFixed32(value);
            writeTag(fieldNumber, 5);
        }

        public void writeUInt64(int fieldNumber, long value)
        {
            requireSpace(15);
            writeVarint64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt64(int fieldNumber, long value)
        {
            requireSpace(15);
            writeSInt64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed64(int fieldNumber, long value)
        {
            requireSpace(13);
            writeFixed64(value);
            writeTag(fieldNumber, 1);
        }

        public void writeBool(int fieldNumber, boolean value)
        {
            requireSpace(6);
            write((byte)(value ? 1 : 0));
            writeTag(fieldNumber, 0);
        }

        public void writeString(int fieldNumber, String value)
        {
            int prevBytes = getTotalBytesWritten();
            writeString(value);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeBytes(int fieldNumber, ByteString value)
        {
            try
            {
                value.writeToReverse(this);
            }
            catch(IOException e)
            {
                throw new RuntimeException(e);
            }
            requireSpace(10);
            writeVarint32(value.size());
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            schema.writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeGroup(int fieldNumber, Object value)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            Protobuf.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        public void writeGroup(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        public void writeStartGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 3);
        }

        public void writeEndGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 4);
        }

        void writeInt32(int value)
        {
            if(value >= 0)
                writeVarint32(value);
            else
                writeVarint64(value);
        }

        void writeSInt32(int value)
        {
            writeVarint32(CodedOutputStream.encodeZigZag32(value));
        }

        void writeSInt64(long value)
        {
            writeVarint64(CodedOutputStream.encodeZigZag64(value));
        }

        void writeBool(boolean value)
        {
            write((byte)(value ? 1 : 0));
        }

        void writeTag(int fieldNumber, int wireType)
        {
            writeVarint32(WireFormat.makeTag(fieldNumber, wireType));
        }

        void writeVarint32(int value)
        {
            if((value & 0xffffff80) == 0)
                writeVarint32OneByte(value);
            else
            if((value & 0xffffc000) == 0)
                writeVarint32TwoBytes(value);
            else
            if((value & 0xffe00000) == 0)
                writeVarint32ThreeBytes(value);
            else
            if((value & 0xf0000000) == 0)
                writeVarint32FourBytes(value);
            else
                writeVarint32FiveBytes(value);
        }

        private void writeVarint32OneByte(int value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)value);
        }

        private void writeVarint32TwoBytes(int value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 7));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value & 0x7f | 0x80));
        }

        private void writeVarint32ThreeBytes(int value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 14));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 7 & 0x7f | 0x80));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value & 0x7f | 0x80));
        }

        private void writeVarint32FourBytes(int value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 21));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 14 & 0x7f | 0x80));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 7 & 0x7f | 0x80));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value & 0x7f | 0x80));
        }

        private void writeVarint32FiveBytes(int value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 28));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 21 & 0x7f | 0x80));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 14 & 0x7f | 0x80));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >>> 7 & 0x7f | 0x80));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value & 0x7f | 0x80));
        }

        void writeVarint64(long value)
        {
            switch(BinaryWriter.computeUInt64SizeNoTag(value))
            {
            case 1: // '\001'
                writeVarint64OneByte(value);
                break;

            case 2: // '\002'
                writeVarint64TwoBytes(value);
                break;

            case 3: // '\003'
                writeVarint64ThreeBytes(value);
                break;

            case 4: // '\004'
                writeVarint64FourBytes(value);
                break;

            case 5: // '\005'
                writeVarint64FiveBytes(value);
                break;

            case 6: // '\006'
                writeVarint64SixBytes(value);
                break;

            case 7: // '\007'
                writeVarint64SevenBytes(value);
                break;

            case 8: // '\b'
                writeVarint64EightBytes(value);
                break;

            case 9: // '\t'
                writeVarint64NineBytes(value);
                break;

            case 10: // '\n'
                writeVarint64TenBytes(value);
                break;
            }
        }

        private void writeVarint64OneByte(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)value);
        }

        private void writeVarint64TwoBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)value & 0x7f | 0x80));
        }

        private void writeVarint64ThreeBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)value >>> 14));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64FourBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 21));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64FiveBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 28));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64SixBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 35));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64SevenBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 42));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64EightBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 49));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 42 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64NineBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 56));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 49 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 42 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        private void writeVarint64TenBytes(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 63));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 56 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 49 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 42 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 35 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 28 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 21 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 14 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value >>> 7 & 127L | 128L));
            UnsafeUtil.putByte(buffer, pos--, (byte)(int)(value & 127L | 128L));
        }

        void writeFixed32(int value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >> 24 & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >> 16 & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value >> 8 & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)(value & 0xff));
        }

        void writeFixed64(long value)
        {
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)(value >> 56) & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)(value >> 48) & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)(value >> 40) & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)(value >> 32) & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)(value >> 24) & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)(value >> 16) & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)(value >> 8) & 0xff));
            UnsafeUtil.putByte(buffer, pos--, (byte)((int)value & 0xff));
        }

        void writeString(String in)
        {
            requireSpace(in.length());
            int i;
            char c;
            for(i = in.length() - 1; i >= 0 && (c = in.charAt(i)) < '\200'; i--)
                UnsafeUtil.putByte(buffer, pos--, (byte)c);

            if(i == -1)
                return;
            for(; i >= 0; i--)
            {
                char c = in.charAt(i);
                if(c < '\200' && pos > offsetMinusOne)
                {
                    UnsafeUtil.putByte(buffer, pos--, (byte)c);
                    continue;
                }
                if(c < '\u0800' && pos > offset)
                {
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x80 | 0x3f & c));
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x3c0 | c >>> 6));
                    continue;
                }
                if((c < '\uD800' || '\uDFFF' < c) && pos > offset + 1L)
                {
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x80 | 0x3f & c));
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x80 | 0x3f & c >>> 6));
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x1e0 | c >>> 12));
                    continue;
                }
                if(pos > offset + 2L)
                {
                    char high;
                    if(i == 0 || !Character.isSurrogatePair(high = in.charAt(i - 1), c))
                        throw new Utf8.UnpairedSurrogateException(i - 1, i);
                    i--;
                    int codePoint = Character.toCodePoint(high, c);
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x80 | 0x3f & codePoint));
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x80 | 0x3f & codePoint >>> 6));
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0x80 | 0x3f & codePoint >>> 12));
                    UnsafeUtil.putByte(buffer, pos--, (byte)(0xf0 | codePoint >>> 18));
                } else
                {
                    requireSpace(i);
                    i++;
                }
            }

        }

        public void write(byte value)
        {
            UnsafeUtil.putByte(buffer, pos--, value);
        }

        public void write(byte value[], int offset, int length)
        {
            if(offset < 0 || offset + length > value.length)
            {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", new Object[] {
                    Integer.valueOf(value.length), Integer.valueOf(offset), Integer.valueOf(length)
                }));
            } else
            {
                requireSpace(length);
                pos -= length;
                System.arraycopy(value, offset, buffer, arrayPos() + 1, length);
                return;
            }
        }

        public void writeLazy(byte value[], int offset, int length)
        {
            if(offset < 0 || offset + length > value.length)
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", new Object[] {
                    Integer.valueOf(value.length), Integer.valueOf(offset), Integer.valueOf(length)
                }));
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value, offset, length));
                nextBuffer();
                return;
            } else
            {
                pos -= length;
                System.arraycopy(value, offset, buffer, arrayPos() + 1, length);
                return;
            }
        }

        public void write(ByteBuffer value)
        {
            int length = value.remaining();
            requireSpace(length);
            pos -= length;
            value.get(buffer, arrayPos() + 1, length);
        }

        public void writeLazy(ByteBuffer value)
        {
            int length = value.remaining();
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value));
                nextBuffer();
            }
            pos -= length;
            value.get(buffer, arrayPos() + 1, length);
        }

        void requireSpace(int size)
        {
            if(spaceLeft() < size)
                nextBuffer(size);
        }

        private AllocatedBuffer allocatedBuffer;
        private byte buffer[];
        private long offset;
        private long limit;
        private long offsetMinusOne;
        private long limitMinusOne;
        private long pos;

        UnsafeHeapWriter(BufferAllocator alloc, int chunkSize)
        {
            super(alloc, chunkSize, null);
            nextBuffer();
        }
    }

    private static final class SafeHeapWriter extends BinaryWriter
    {

        void finishCurrentBuffer()
        {
            if(allocatedBuffer != null)
            {
                totalDoneBytes += bytesWrittenToCurrentBuffer();
                allocatedBuffer.position((pos - allocatedBuffer.arrayOffset()) + 1);
                allocatedBuffer = null;
                pos = 0;
                limitMinusOne = 0;
            }
        }

        private void nextBuffer()
        {
            nextBuffer(newHeapBuffer());
        }

        private void nextBuffer(int capacity)
        {
            nextBuffer(newHeapBuffer(capacity));
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer)
        {
            if(!allocatedBuffer.hasArray())
            {
                throw new RuntimeException("Allocator returned non-heap buffer");
            } else
            {
                finishCurrentBuffer();
                buffers.addFirst(allocatedBuffer);
                this.allocatedBuffer = allocatedBuffer;
                buffer = allocatedBuffer.array();
                int arrayOffset = allocatedBuffer.arrayOffset();
                limit = arrayOffset + allocatedBuffer.limit();
                offset = arrayOffset + allocatedBuffer.position();
                offsetMinusOne = offset - 1;
                limitMinusOne = limit - 1;
                pos = limitMinusOne;
                return;
            }
        }

        public int getTotalBytesWritten()
        {
            return totalDoneBytes + bytesWrittenToCurrentBuffer();
        }

        int bytesWrittenToCurrentBuffer()
        {
            return limitMinusOne - pos;
        }

        int spaceLeft()
        {
            return pos - offsetMinusOne;
        }

        public void writeUInt32(int fieldNumber, int value)
            throws IOException
        {
            requireSpace(10);
            writeVarint32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeInt32(int fieldNumber, int value)
            throws IOException
        {
            requireSpace(15);
            writeInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt32(int fieldNumber, int value)
            throws IOException
        {
            requireSpace(10);
            writeSInt32(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed32(int fieldNumber, int value)
            throws IOException
        {
            requireSpace(9);
            writeFixed32(value);
            writeTag(fieldNumber, 5);
        }

        public void writeUInt64(int fieldNumber, long value)
            throws IOException
        {
            requireSpace(15);
            writeVarint64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeSInt64(int fieldNumber, long value)
            throws IOException
        {
            requireSpace(15);
            writeSInt64(value);
            writeTag(fieldNumber, 0);
        }

        public void writeFixed64(int fieldNumber, long value)
            throws IOException
        {
            requireSpace(13);
            writeFixed64(value);
            writeTag(fieldNumber, 1);
        }

        public void writeBool(int fieldNumber, boolean value)
            throws IOException
        {
            requireSpace(6);
            write((byte)(value ? 1 : 0));
            writeTag(fieldNumber, 0);
        }

        public void writeString(int fieldNumber, String value)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            writeString(value);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeBytes(int fieldNumber, ByteString value)
            throws IOException
        {
            try
            {
                value.writeToReverse(this);
            }
            catch(IOException e)
            {
                throw new RuntimeException(e);
            }
            requireSpace(10);
            writeVarint32(value.size());
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        public void writeMessage(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            int prevBytes = getTotalBytesWritten();
            schema.writeTo(value, this);
            int length = getTotalBytesWritten() - prevBytes;
            requireSpace(10);
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        }

        /**
         * @deprecated Method writeGroup is deprecated
         */

        public void writeGroup(int fieldNumber, Object value)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            Protobuf.getInstance().writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        public void writeGroup(int fieldNumber, Object value, Schema schema)
            throws IOException
        {
            writeTag(fieldNumber, 4);
            schema.writeTo(value, this);
            writeTag(fieldNumber, 3);
        }

        public void writeStartGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 3);
        }

        public void writeEndGroup(int fieldNumber)
        {
            writeTag(fieldNumber, 4);
        }

        void writeInt32(int value)
        {
            if(value >= 0)
                writeVarint32(value);
            else
                writeVarint64(value);
        }

        void writeSInt32(int value)
        {
            writeVarint32(CodedOutputStream.encodeZigZag32(value));
        }

        void writeSInt64(long value)
        {
            writeVarint64(CodedOutputStream.encodeZigZag64(value));
        }

        void writeBool(boolean value)
        {
            write((byte)(value ? 1 : 0));
        }

        void writeTag(int fieldNumber, int wireType)
        {
            writeVarint32(WireFormat.makeTag(fieldNumber, wireType));
        }

        void writeVarint32(int value)
        {
            if((value & 0xffffff80) == 0)
                writeVarint32OneByte(value);
            else
            if((value & 0xffffc000) == 0)
                writeVarint32TwoBytes(value);
            else
            if((value & 0xffe00000) == 0)
                writeVarint32ThreeBytes(value);
            else
            if((value & 0xf0000000) == 0)
                writeVarint32FourBytes(value);
            else
                writeVarint32FiveBytes(value);
        }

        private void writeVarint32OneByte(int value)
        {
            buffer[pos--] = (byte)value;
        }

        private void writeVarint32TwoBytes(int value)
        {
            buffer[pos--] = (byte)(value >>> 7);
            buffer[pos--] = (byte)(value & 0x7f | 0x80);
        }

        private void writeVarint32ThreeBytes(int value)
        {
            buffer[pos--] = (byte)(value >>> 14);
            buffer[pos--] = (byte)(value >>> 7 & 0x7f | 0x80);
            buffer[pos--] = (byte)(value & 0x7f | 0x80);
        }

        private void writeVarint32FourBytes(int value)
        {
            buffer[pos--] = (byte)(value >>> 21);
            buffer[pos--] = (byte)(value >>> 14 & 0x7f | 0x80);
            buffer[pos--] = (byte)(value >>> 7 & 0x7f | 0x80);
            buffer[pos--] = (byte)(value & 0x7f | 0x80);
        }

        private void writeVarint32FiveBytes(int value)
        {
            buffer[pos--] = (byte)(value >>> 28);
            buffer[pos--] = (byte)(value >>> 21 & 0x7f | 0x80);
            buffer[pos--] = (byte)(value >>> 14 & 0x7f | 0x80);
            buffer[pos--] = (byte)(value >>> 7 & 0x7f | 0x80);
            buffer[pos--] = (byte)(value & 0x7f | 0x80);
        }

        void writeVarint64(long value)
        {
            switch(BinaryWriter.computeUInt64SizeNoTag(value))
            {
            case 1: // '\001'
                writeVarint64OneByte(value);
                break;

            case 2: // '\002'
                writeVarint64TwoBytes(value);
                break;

            case 3: // '\003'
                writeVarint64ThreeBytes(value);
                break;

            case 4: // '\004'
                writeVarint64FourBytes(value);
                break;

            case 5: // '\005'
                writeVarint64FiveBytes(value);
                break;

            case 6: // '\006'
                writeVarint64SixBytes(value);
                break;

            case 7: // '\007'
                writeVarint64SevenBytes(value);
                break;

            case 8: // '\b'
                writeVarint64EightBytes(value);
                break;

            case 9: // '\t'
                writeVarint64NineBytes(value);
                break;

            case 10: // '\n'
                writeVarint64TenBytes(value);
                break;
            }
        }

        private void writeVarint64OneByte(long value)
        {
            buffer[pos--] = (byte)(int)value;
        }

        private void writeVarint64TwoBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 7);
            buffer[pos--] = (byte)((int)value & 0x7f | 0x80);
        }

        private void writeVarint64ThreeBytes(long value)
        {
            buffer[pos--] = (byte)((int)value >>> 14);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        private void writeVarint64FourBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 21);
            buffer[pos--] = (byte)(int)(value >>> 14 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        private void writeVarint64FiveBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 28);
            buffer[pos--] = (byte)(int)(value >>> 21 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 14 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        private void writeVarint64SixBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 35);
            buffer[pos--] = (byte)(int)(value >>> 28 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 21 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 14 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        private void writeVarint64SevenBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 42);
            buffer[pos--] = (byte)(int)(value >>> 35 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 28 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 21 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 14 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        private void writeVarint64EightBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 49);
            buffer[pos--] = (byte)(int)(value >>> 42 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 35 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 28 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 21 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 14 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        private void writeVarint64NineBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 56);
            buffer[pos--] = (byte)(int)(value >>> 49 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 42 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 35 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 28 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 21 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 14 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        private void writeVarint64TenBytes(long value)
        {
            buffer[pos--] = (byte)(int)(value >>> 63);
            buffer[pos--] = (byte)(int)(value >>> 56 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 49 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 42 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 35 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 28 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 21 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 14 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value >>> 7 & 127L | 128L);
            buffer[pos--] = (byte)(int)(value & 127L | 128L);
        }

        void writeFixed32(int value)
        {
            buffer[pos--] = (byte)(value >> 24 & 0xff);
            buffer[pos--] = (byte)(value >> 16 & 0xff);
            buffer[pos--] = (byte)(value >> 8 & 0xff);
            buffer[pos--] = (byte)(value & 0xff);
        }

        void writeFixed64(long value)
        {
            buffer[pos--] = (byte)((int)(value >> 56) & 0xff);
            buffer[pos--] = (byte)((int)(value >> 48) & 0xff);
            buffer[pos--] = (byte)((int)(value >> 40) & 0xff);
            buffer[pos--] = (byte)((int)(value >> 32) & 0xff);
            buffer[pos--] = (byte)((int)(value >> 24) & 0xff);
            buffer[pos--] = (byte)((int)(value >> 16) & 0xff);
            buffer[pos--] = (byte)((int)(value >> 8) & 0xff);
            buffer[pos--] = (byte)((int)value & 0xff);
        }

        void writeString(String in)
        {
            requireSpace(in.length());
            int i = in.length() - 1;
            pos -= i;
            char c;
            for(; i >= 0 && (c = in.charAt(i)) < '\200'; i--)
                buffer[pos + i] = (byte)c;

            if(i == -1)
            {
                pos--;
                return;
            }
            pos += i;
            for(; i >= 0; i--)
            {
                char c = in.charAt(i);
                if(c < '\200' && pos > offsetMinusOne)
                {
                    buffer[pos--] = (byte)c;
                    continue;
                }
                if(c < '\u0800' && pos > offset)
                {
                    buffer[pos--] = (byte)(0x80 | 0x3f & c);
                    buffer[pos--] = (byte)(0x3c0 | c >>> 6);
                    continue;
                }
                if((c < '\uD800' || '\uDFFF' < c) && pos > offset + 1)
                {
                    buffer[pos--] = (byte)(0x80 | 0x3f & c);
                    buffer[pos--] = (byte)(0x80 | 0x3f & c >>> 6);
                    buffer[pos--] = (byte)(0x1e0 | c >>> 12);
                    continue;
                }
                if(pos > offset + 2)
                {
                    char high = '\0';
                    if(i == 0 || !Character.isSurrogatePair(high = in.charAt(i - 1), c))
                        throw new Utf8.UnpairedSurrogateException(i - 1, i);
                    i--;
                    int codePoint = Character.toCodePoint(high, c);
                    buffer[pos--] = (byte)(0x80 | 0x3f & codePoint);
                    buffer[pos--] = (byte)(0x80 | 0x3f & codePoint >>> 6);
                    buffer[pos--] = (byte)(0x80 | 0x3f & codePoint >>> 12);
                    buffer[pos--] = (byte)(0xf0 | codePoint >>> 18);
                } else
                {
                    requireSpace(i);
                    i++;
                }
            }

        }

        public void write(byte value)
        {
            buffer[pos--] = value;
        }

        public void write(byte value[], int offset, int length)
        {
            if(spaceLeft() < length)
                nextBuffer(length);
            pos -= length;
            System.arraycopy(value, offset, buffer, pos + 1, length);
        }

        public void writeLazy(byte value[], int offset, int length)
        {
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value, offset, length));
                nextBuffer();
                return;
            } else
            {
                pos -= length;
                System.arraycopy(value, offset, buffer, pos + 1, length);
                return;
            }
        }

        public void write(ByteBuffer value)
        {
            int length = value.remaining();
            if(spaceLeft() < length)
                nextBuffer(length);
            pos -= length;
            value.get(buffer, pos + 1, length);
        }

        public void writeLazy(ByteBuffer value)
        {
            int length = value.remaining();
            if(spaceLeft() < length)
            {
                totalDoneBytes += length;
                buffers.addFirst(AllocatedBuffer.wrap(value));
                nextBuffer();
            }
            pos -= length;
            value.get(buffer, pos + 1, length);
        }

        void requireSpace(int size)
        {
            if(spaceLeft() < size)
                nextBuffer(size);
        }

        private AllocatedBuffer allocatedBuffer;
        private byte buffer[];
        private int offset;
        private int limit;
        private int offsetMinusOne;
        private int limitMinusOne;
        private int pos;

        SafeHeapWriter(BufferAllocator alloc, int chunkSize)
        {
            super(alloc, chunkSize, null);
            nextBuffer();
        }
    }


    public static BinaryWriter newHeapInstance(BufferAllocator alloc)
    {
        return newHeapInstance(alloc, 4096);
    }

    public static BinaryWriter newHeapInstance(BufferAllocator alloc, int chunkSize)
    {
        return isUnsafeHeapSupported() ? newUnsafeHeapInstance(alloc, chunkSize) : newSafeHeapInstance(alloc, chunkSize);
    }

    public static BinaryWriter newDirectInstance(BufferAllocator alloc)
    {
        return newDirectInstance(alloc, 4096);
    }

    public static BinaryWriter newDirectInstance(BufferAllocator alloc, int chunkSize)
    {
        return isUnsafeDirectSupported() ? newUnsafeDirectInstance(alloc, chunkSize) : newSafeDirectInstance(alloc, chunkSize);
    }

    static boolean isUnsafeHeapSupported()
    {
        return UnsafeHeapWriter.isSupported();
    }

    static boolean isUnsafeDirectSupported()
    {
        return UnsafeDirectWriter.isSupported();
    }

    static BinaryWriter newSafeHeapInstance(BufferAllocator alloc, int chunkSize)
    {
        return new SafeHeapWriter(alloc, chunkSize);
    }

    static BinaryWriter newUnsafeHeapInstance(BufferAllocator alloc, int chunkSize)
    {
        if(!isUnsafeHeapSupported())
            throw new UnsupportedOperationException("Unsafe operations not supported");
        else
            return new UnsafeHeapWriter(alloc, chunkSize);
    }

    static BinaryWriter newSafeDirectInstance(BufferAllocator alloc, int chunkSize)
    {
        return new SafeDirectWriter(alloc, chunkSize);
    }

    static BinaryWriter newUnsafeDirectInstance(BufferAllocator alloc, int chunkSize)
    {
        if(!isUnsafeDirectSupported())
            throw new UnsupportedOperationException("Unsafe operations not supported");
        else
            return new UnsafeDirectWriter(alloc, chunkSize);
    }

    private BinaryWriter(BufferAllocator alloc, int chunkSize)
    {
        buffers = new ArrayDeque(4);
        if(chunkSize <= 0)
        {
            throw new IllegalArgumentException("chunkSize must be > 0");
        } else
        {
            this.alloc = (BufferAllocator)Internal.checkNotNull(alloc, "alloc");
            this.chunkSize = chunkSize;
            return;
        }
    }

    public final Writer.FieldOrder fieldOrder()
    {
        return Writer.FieldOrder.DESCENDING;
    }

    public final Queue complete()
    {
        finishCurrentBuffer();
        return buffers;
    }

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

    public final void writeEnum(int fieldNumber, int value)
        throws IOException
    {
        writeInt32(fieldNumber, value);
    }

    public final void writeInt32List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof IntArrayList)
            writeInt32List_Internal(fieldNumber, (IntArrayList)list, packed);
        else
            writeInt32List_Internal(fieldNumber, list, packed);
    }

    private final void writeInt32List_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 10);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeInt32(((Integer)list.get(i)).intValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeInt32(fieldNumber, ((Integer)list.get(i)).intValue());

        }
    }

    private final void writeInt32List_Internal(int fieldNumber, IntArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 10);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeInt32(list.getInt(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeInt32(fieldNumber, list.getInt(i));

        }
    }

    public final void writeFixed32List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof IntArrayList)
            writeFixed32List_Internal(fieldNumber, (IntArrayList)list, packed);
        else
            writeFixed32List_Internal(fieldNumber, list, packed);
    }

    private final void writeFixed32List_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 4);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed32(((Integer)list.get(i)).intValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed32(fieldNumber, ((Integer)list.get(i)).intValue());

        }
    }

    private final void writeFixed32List_Internal(int fieldNumber, IntArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 4);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed32(list.getInt(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed32(fieldNumber, list.getInt(i));

        }
    }

    public final void writeInt64List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        writeUInt64List(fieldNumber, list, packed);
    }

    public final void writeUInt64List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof LongArrayList)
            writeUInt64List_Internal(fieldNumber, (LongArrayList)list, packed);
        else
            writeUInt64List_Internal(fieldNumber, list, packed);
    }

    private final void writeUInt64List_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 10);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeVarint64(((Long)list.get(i)).longValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeUInt64(fieldNumber, ((Long)list.get(i)).longValue());

        }
    }

    private final void writeUInt64List_Internal(int fieldNumber, LongArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 10);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeVarint64(list.getLong(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeUInt64(fieldNumber, list.getLong(i));

        }
    }

    public final void writeFixed64List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof LongArrayList)
            writeFixed64List_Internal(fieldNumber, (LongArrayList)list, packed);
        else
            writeFixed64List_Internal(fieldNumber, list, packed);
    }

    private final void writeFixed64List_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 8);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed64(((Long)list.get(i)).longValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed64(fieldNumber, ((Long)list.get(i)).longValue());

        }
    }

    private final void writeFixed64List_Internal(int fieldNumber, LongArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 8);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed64(list.getLong(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed64(fieldNumber, list.getLong(i));

        }
    }

    public final void writeFloatList(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof FloatArrayList)
            writeFloatList_Internal(fieldNumber, (FloatArrayList)list, packed);
        else
            writeFloatList_Internal(fieldNumber, list, packed);
    }

    private final void writeFloatList_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 4);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed32(Float.floatToRawIntBits(((Float)list.get(i)).floatValue()));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeFloat(fieldNumber, ((Float)list.get(i)).floatValue());

        }
    }

    private final void writeFloatList_Internal(int fieldNumber, FloatArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 4);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed32(Float.floatToRawIntBits(list.getFloat(i)));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeFloat(fieldNumber, list.getFloat(i));

        }
    }

    public final void writeDoubleList(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof DoubleArrayList)
            writeDoubleList_Internal(fieldNumber, (DoubleArrayList)list, packed);
        else
            writeDoubleList_Internal(fieldNumber, list, packed);
    }

    private final void writeDoubleList_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 8);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed64(Double.doubleToRawLongBits(((Double)list.get(i)).doubleValue()));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeDouble(fieldNumber, ((Double)list.get(i)).doubleValue());

        }
    }

    private final void writeDoubleList_Internal(int fieldNumber, DoubleArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 8);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeFixed64(Double.doubleToRawLongBits(list.getDouble(i)));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeDouble(fieldNumber, list.getDouble(i));

        }
    }

    public final void writeEnumList(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        writeInt32List(fieldNumber, list, packed);
    }

    public final void writeBoolList(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof BooleanArrayList)
            writeBoolList_Internal(fieldNumber, (BooleanArrayList)list, packed);
        else
            writeBoolList_Internal(fieldNumber, list, packed);
    }

    private final void writeBoolList_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size());
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeBool(((Boolean)list.get(i)).booleanValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeBool(fieldNumber, ((Boolean)list.get(i)).booleanValue());

        }
    }

    private final void writeBoolList_Internal(int fieldNumber, BooleanArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size());
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeBool(list.getBoolean(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeBool(fieldNumber, list.getBoolean(i));

        }
    }

    public final void writeStringList(int fieldNumber, List list)
        throws IOException
    {
        if(list instanceof LazyStringList)
        {
            LazyStringList lazyList = (LazyStringList)list;
            for(int i = list.size() - 1; i >= 0; i--)
                writeLazyString(fieldNumber, lazyList.getRaw(i));

        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeString(fieldNumber, (String)list.get(i));

        }
    }

    private void writeLazyString(int fieldNumber, Object value)
        throws IOException
    {
        if(value instanceof String)
            writeString(fieldNumber, (String)value);
        else
            writeBytes(fieldNumber, (ByteString)value);
    }

    public final void writeBytesList(int fieldNumber, List list)
        throws IOException
    {
        for(int i = list.size() - 1; i >= 0; i--)
            writeBytes(fieldNumber, (ByteString)list.get(i));

    }

    public final void writeUInt32List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof IntArrayList)
            writeUInt32List_Internal(fieldNumber, (IntArrayList)list, packed);
        else
            writeUInt32List_Internal(fieldNumber, list, packed);
    }

    private final void writeUInt32List_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 5);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeVarint32(((Integer)list.get(i)).intValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeUInt32(fieldNumber, ((Integer)list.get(i)).intValue());

        }
    }

    private final void writeUInt32List_Internal(int fieldNumber, IntArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 5);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeVarint32(list.getInt(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeUInt32(fieldNumber, list.getInt(i));

        }
    }

    public final void writeSFixed32List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        writeFixed32List(fieldNumber, list, packed);
    }

    public final void writeSFixed64List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        writeFixed64List(fieldNumber, list, packed);
    }

    public final void writeSInt32List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof IntArrayList)
            writeSInt32List_Internal(fieldNumber, (IntArrayList)list, packed);
        else
            writeSInt32List_Internal(fieldNumber, list, packed);
    }

    private final void writeSInt32List_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 5);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt32(((Integer)list.get(i)).intValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt32(fieldNumber, ((Integer)list.get(i)).intValue());

        }
    }

    private final void writeSInt32List_Internal(int fieldNumber, IntArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 5);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt32(list.getInt(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt32(fieldNumber, list.getInt(i));

        }
    }

    public final void writeSInt64List(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(list instanceof LongArrayList)
            writeSInt64List_Internal(fieldNumber, (LongArrayList)list, packed);
        else
            writeSInt64List_Internal(fieldNumber, list, packed);
    }

    public void writeMap(int fieldNumber, MapEntryLite.Metadata metadata, Map map)
        throws IOException
    {
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); writeTag(fieldNumber, 2))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            int prevBytes = getTotalBytesWritten();
            writeMapEntryField(this, 2, metadata.valueType, entry.getValue());
            writeMapEntryField(this, 1, metadata.keyType, entry.getKey());
            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
        }

    }

    static final void writeMapEntryField(Writer writer, int fieldNumber, WireFormat.FieldType fieldType, Object object)
        throws IOException
    {
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$WireFormat$FieldType[];

            static 
            {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[WireFormat.FieldType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[fieldType.ordinal()])
        {
        case 1: // '\001'
            writer.writeBool(fieldNumber, ((Boolean)object).booleanValue());
            break;

        case 2: // '\002'
            writer.writeFixed32(fieldNumber, ((Integer)object).intValue());
            break;

        case 3: // '\003'
            writer.writeFixed64(fieldNumber, ((Long)object).longValue());
            break;

        case 4: // '\004'
            writer.writeInt32(fieldNumber, ((Integer)object).intValue());
            break;

        case 5: // '\005'
            writer.writeInt64(fieldNumber, ((Long)object).longValue());
            break;

        case 6: // '\006'
            writer.writeSFixed32(fieldNumber, ((Integer)object).intValue());
            break;

        case 7: // '\007'
            writer.writeSFixed64(fieldNumber, ((Long)object).longValue());
            break;

        case 8: // '\b'
            writer.writeSInt32(fieldNumber, ((Integer)object).intValue());
            break;

        case 9: // '\t'
            writer.writeSInt64(fieldNumber, ((Long)object).longValue());
            break;

        case 10: // '\n'
            writer.writeString(fieldNumber, (String)object);
            break;

        case 11: // '\013'
            writer.writeUInt32(fieldNumber, ((Integer)object).intValue());
            break;

        case 12: // '\f'
            writer.writeUInt64(fieldNumber, ((Long)object).longValue());
            break;

        case 13: // '\r'
            writer.writeFloat(fieldNumber, ((Float)object).floatValue());
            break;

        case 14: // '\016'
            writer.writeDouble(fieldNumber, ((Double)object).doubleValue());
            break;

        case 15: // '\017'
            writer.writeMessage(fieldNumber, object);
            break;

        case 16: // '\020'
            writer.writeBytes(fieldNumber, (ByteString)object);
            break;

        case 17: // '\021'
            if(object instanceof Internal.EnumLite)
            {
                writer.writeEnum(fieldNumber, ((Internal.EnumLite)object).getNumber());
                break;
            }
            if(object instanceof Integer)
                writer.writeEnum(fieldNumber, ((Integer)object).intValue());
            else
                throw new IllegalArgumentException("Unexpected type for enum in map.");
            break;

        default:
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported map value type for: ").append(fieldType).toString());
        }
    }

    private final void writeSInt64List_Internal(int fieldNumber, List list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 10);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt64(((Long)list.get(i)).longValue());

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt64(fieldNumber, ((Long)list.get(i)).longValue());

        }
    }

    private final void writeSInt64List_Internal(int fieldNumber, LongArrayList list, boolean packed)
        throws IOException
    {
        if(packed)
        {
            requireSpace(10 + list.size() * 10);
            int prevBytes = getTotalBytesWritten();
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt64(list.getLong(i));

            int length = getTotalBytesWritten() - prevBytes;
            writeVarint32(length);
            writeTag(fieldNumber, 2);
        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                writeSInt64(fieldNumber, list.getLong(i));

        }
    }

    public final void writeMessageList(int fieldNumber, List list)
        throws IOException
    {
        for(int i = list.size() - 1; i >= 0; i--)
            writeMessage(fieldNumber, list.get(i));

    }

    public final void writeMessageList(int fieldNumber, List list, Schema schema)
        throws IOException
    {
        for(int i = list.size() - 1; i >= 0; i--)
            writeMessage(fieldNumber, list.get(i), schema);

    }

    /**
     * @deprecated Method writeGroupList is deprecated
     */

    public final void writeGroupList(int fieldNumber, List list)
        throws IOException
    {
        for(int i = list.size() - 1; i >= 0; i--)
            writeGroup(fieldNumber, list.get(i));

    }

    /**
     * @deprecated Method writeGroupList is deprecated
     */

    public final void writeGroupList(int fieldNumber, List list, Schema schema)
        throws IOException
    {
        for(int i = list.size() - 1; i >= 0; i--)
            writeGroup(fieldNumber, list.get(i), schema);

    }

    public final void writeMessageSetItem(int fieldNumber, Object value)
        throws IOException
    {
        writeTag(1, 4);
        if(value instanceof ByteString)
            writeBytes(3, (ByteString)value);
        else
            writeMessage(3, value);
        writeUInt32(2, fieldNumber);
        writeTag(1, 3);
    }

    final AllocatedBuffer newHeapBuffer()
    {
        return alloc.allocateHeapBuffer(chunkSize);
    }

    final AllocatedBuffer newHeapBuffer(int capacity)
    {
        return alloc.allocateHeapBuffer(Math.max(capacity, chunkSize));
    }

    final AllocatedBuffer newDirectBuffer()
    {
        return alloc.allocateDirectBuffer(chunkSize);
    }

    final AllocatedBuffer newDirectBuffer(int capacity)
    {
        return alloc.allocateDirectBuffer(Math.max(capacity, chunkSize));
    }

    public abstract int getTotalBytesWritten();

    abstract void requireSpace(int i);

    abstract void finishCurrentBuffer();

    abstract void writeTag(int i, int j);

    abstract void writeVarint32(int i);

    abstract void writeInt32(int i);

    abstract void writeSInt32(int i);

    abstract void writeFixed32(int i);

    abstract void writeVarint64(long l);

    abstract void writeSInt64(long l);

    abstract void writeFixed64(long l);

    abstract void writeBool(boolean flag);

    abstract void writeString(String s);

    private static byte computeUInt64SizeNoTag(long value)
    {
        if((value & -128L) == 0L)
            return 1;
        if(value < 0L)
            return 10;
        byte n = 2;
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

    BinaryWriter(BufferAllocator x0, int x1, _cls1 x2)
    {
        this(x0, x1);
    }

    public static final int DEFAULT_CHUNK_SIZE = 4096;
    private final BufferAllocator alloc;
    private final int chunkSize;
    final ArrayDeque buffers;
    int totalDoneBytes;
    private static final int MAP_KEY_NUMBER = 1;
    private static final int MAP_VALUE_NUMBER = 2;

}
