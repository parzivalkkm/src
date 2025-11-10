// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullCheckTag.java

package soot.jimple.toolkits.annotation.tags;


// Referenced classes of package soot.jimple.toolkits.annotation.tags:
//            OneByteCodeTag

public class NullCheckTag
    implements OneByteCodeTag
{

    public NullCheckTag(boolean needCheck)
    {
        if(needCheck)
            value = 4;
        else
            value = 0;
    }

    public String getName()
    {
        return "NullCheckTag";
    }

    public byte[] getValue()
    {
        return (new byte[] {
            value
        });
    }

    public boolean needCheck()
    {
        return value != 0;
    }

    public String toString()
    {
        return value != 0 ? "[unknown]" : "[not null]";
    }

    public static final String NAME = "NullCheckTag";
    private final byte value;
}
