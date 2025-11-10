// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllocatedBuffer.java

package com.google.protobuf;

import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            Internal

abstract class AllocatedBuffer
{

    AllocatedBuffer()
    {
    }

    public abstract boolean hasNioBuffer();

    public abstract boolean hasArray();

    public abstract ByteBuffer nioBuffer();

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract int position();

    public abstract AllocatedBuffer position(int i);

    public abstract int limit();

    public abstract int remaining();

    public static AllocatedBuffer wrap(byte bytes[])
    {
        return wrapNoCheck(bytes, 0, bytes.length);
    }

    public static AllocatedBuffer wrap(byte bytes[], int offset, int length)
    {
        if(offset < 0 || length < 0 || offset + length > bytes.length)
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", new Object[] {
                Integer.valueOf(bytes.length), Integer.valueOf(offset), Integer.valueOf(length)
            }));
        else
            return wrapNoCheck(bytes, offset, length);
    }

    public static AllocatedBuffer wrap(ByteBuffer buffer)
    {
        Internal.checkNotNull(buffer, "buffer");
        return new AllocatedBuffer(buffer) {

            public boolean hasNioBuffer()
            {
                return true;
            }

            public ByteBuffer nioBuffer()
            {
                return buffer;
            }

            public boolean hasArray()
            {
                return buffer.hasArray();
            }

            public byte[] array()
            {
                return buffer.array();
            }

            public int arrayOffset()
            {
                return buffer.arrayOffset();
            }

            public int position()
            {
                return buffer.position();
            }

            public AllocatedBuffer position(int position)
            {
                buffer.position(position);
                return this;
            }

            public int limit()
            {
                return buffer.limit();
            }

            public int remaining()
            {
                return buffer.remaining();
            }

            final ByteBuffer val$buffer;

            
            {
                buffer = bytebuffer;
                super();
            }
        }
;
    }

    private static AllocatedBuffer wrapNoCheck(byte bytes[], int offset, int length)
    {
        return new AllocatedBuffer(bytes, offset, length) {

            public boolean hasNioBuffer()
            {
                return false;
            }

            public ByteBuffer nioBuffer()
            {
                throw new UnsupportedOperationException();
            }

            public boolean hasArray()
            {
                return true;
            }

            public byte[] array()
            {
                return bytes;
            }

            public int arrayOffset()
            {
                return offset;
            }

            public int position()
            {
                return position;
            }

            public AllocatedBuffer position(int position)
            {
                if(position < 0 || position > length)
                {
                    throw new IllegalArgumentException((new StringBuilder()).append("Invalid position: ").append(position).toString());
                } else
                {
                    this.position = position;
                    return this;
                }
            }

            public int limit()
            {
                return length;
            }

            public int remaining()
            {
                return length - position;
            }

            private int position;
            final byte val$bytes[];
            final int val$offset;
            final int val$length;

            
            {
                bytes = abyte0;
                offset = i;
                length = j;
                super();
            }
        }
;
    }
}
