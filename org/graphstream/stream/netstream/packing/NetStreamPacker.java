// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetStreamPacker.java

package org.graphstream.stream.netstream.packing;

import java.nio.ByteBuffer;

public abstract class NetStreamPacker
{

    public NetStreamPacker()
    {
    }

    public abstract ByteBuffer packMessage(ByteBuffer bytebuffer, int i, int j);

    public ByteBuffer packMessage(ByteBuffer buffer)
    {
        return packMessage(buffer, 0, buffer.capacity());
    }

    public abstract ByteBuffer packMessageSize(int i);
}
