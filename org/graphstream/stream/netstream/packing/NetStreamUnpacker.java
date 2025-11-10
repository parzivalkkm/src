// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetStreamUnpacker.java

package org.graphstream.stream.netstream.packing;

import java.nio.ByteBuffer;

public abstract class NetStreamUnpacker
{

    public NetStreamUnpacker()
    {
    }

    public abstract int sizeOfInt();

    public abstract ByteBuffer unpackMessage(ByteBuffer bytebuffer, int i, int j);

    public ByteBuffer unpackMessage(ByteBuffer buffer)
    {
        return unpackMessage(buffer, 0, buffer.capacity());
    }

    public abstract int unpackMessageSize(ByteBuffer bytebuffer);
}
