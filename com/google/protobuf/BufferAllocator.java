// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BufferAllocator.java

package com.google.protobuf;

import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            AllocatedBuffer

abstract class BufferAllocator
{

    BufferAllocator()
    {
    }

    public static BufferAllocator unpooled()
    {
        return UNPOOLED;
    }

    public abstract AllocatedBuffer allocateHeapBuffer(int i);

    public abstract AllocatedBuffer allocateDirectBuffer(int i);

    private static final BufferAllocator UNPOOLED = new BufferAllocator() {

        public AllocatedBuffer allocateHeapBuffer(int capacity)
        {
            return AllocatedBuffer.wrap(new byte[capacity]);
        }

        public AllocatedBuffer allocateDirectBuffer(int capacity)
        {
            return AllocatedBuffer.wrap(ByteBuffer.allocateDirect(capacity));
        }

    }
;

}
