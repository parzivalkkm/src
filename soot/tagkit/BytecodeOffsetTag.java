// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BytecodeOffsetTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class BytecodeOffsetTag
    implements Tag
{

    public BytecodeOffsetTag(int offset)
    {
        this.offset = offset;
    }

    public String getName()
    {
        return "BytecodeOffsetTag";
    }

    public byte[] getValue()
    {
        byte v[] = new byte[4];
        v[0] = (byte)((offset >> 24) % 256);
        v[1] = (byte)((offset >> 16) % 256);
        v[2] = (byte)((offset >> 8) % 256);
        v[3] = (byte)(offset % 256);
        return v;
    }

    public int getBytecodeOffset()
    {
        return offset;
    }

    public String toString()
    {
        return Integer.toString(offset);
    }

    public static final String NAME = "BytecodeOffsetTag";
    protected final int offset;
}
