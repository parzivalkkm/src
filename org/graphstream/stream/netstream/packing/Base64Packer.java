// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64Packer.java

package org.graphstream.stream.netstream.packing;

import java.nio.ByteBuffer;

// Referenced classes of package org.graphstream.stream.netstream.packing:
//            NetStreamPacker, Base64

public class Base64Packer extends NetStreamPacker
{

    public Base64Packer()
    {
    }

    public ByteBuffer packMessage(ByteBuffer buffer, int startIndex, int endIndex)
    {
        String encoded = Base64.encodeBytes(buffer.array(), startIndex, endIndex - startIndex);
        return ByteBuffer.wrap(encoded.getBytes());
    }

    public ByteBuffer packMessageSize(int capacity)
    {
        ByteBuffer sizeBuffer = ByteBuffer.allocate(4);
        sizeBuffer.putInt(capacity);
        String encoded = Base64.encodeBytes(sizeBuffer.array());
        return ByteBuffer.wrap(encoded.getBytes());
    }
}
