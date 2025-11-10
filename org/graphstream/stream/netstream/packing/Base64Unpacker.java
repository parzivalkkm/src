// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64Unpacker.java

package org.graphstream.stream.netstream.packing;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;

// Referenced classes of package org.graphstream.stream.netstream.packing:
//            NetStreamUnpacker, Base64Packer, Base64

public class Base64Unpacker extends NetStreamUnpacker
{

    public Base64Unpacker()
    {
    }

    public ByteBuffer unpackMessage(ByteBuffer buffer, int startIndex, int endIndex)
    {
        try
        {
            byte raw[] = Base64.decode(buffer.array(), startIndex, endIndex - startIndex, 0);
            return ByteBuffer.wrap(raw);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        return null;
    }

    public int unpackMessageSize(ByteBuffer buffer)
    {
        try
        {
            byte raw[] = Base64.decode(buffer.array(), buffer.position(), 8, 0);
            return ByteBuffer.wrap(raw).getInt();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        return -1;
    }

    public static void main(String args[])
    {
        Base64Packer packer = new Base64Packer();
        Base64Unpacker b = new Base64Unpacker();
        ByteBuffer source = ByteBuffer.allocate(9);
        source.putInt(-1).putFloat(0.1F);
        source.put((byte)101);
        source.rewind();
        ByteBuffer bb = b.unpackMessage(packer.packMessage(source));
        bb.rewind();
        System.out.println(bb.getInt());
        System.out.println(bb.getFloat());
        System.out.println((char)bb.get());
    }

    public int sizeOfInt()
    {
        return 8;
    }
}
