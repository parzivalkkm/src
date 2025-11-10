// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayNullCheckTag.java

package soot.jimple.toolkits.annotation.tags;


// Referenced classes of package soot.jimple.toolkits.annotation.tags:
//            OneByteCodeTag

public class ArrayNullCheckTag
    implements OneByteCodeTag
{

    public ArrayNullCheckTag()
    {
        value = 0;
    }

    public ArrayNullCheckTag(byte v)
    {
        value = v;
    }

    public String getName()
    {
        return "ArrayNullCheckTag";
    }

    public byte[] getValue()
    {
        return (new byte[] {
            value
        });
    }

    public String toString()
    {
        return Byte.toString(value);
    }

    public byte accumulate(byte other)
    {
        byte oldv = value;
        value |= other;
        return oldv;
    }

    public static final String NAME = "ArrayNullCheckTag";
    private byte value;
}
