// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayCheckTag.java

package soot.jimple.toolkits.annotation.tags;


// Referenced classes of package soot.jimple.toolkits.annotation.tags:
//            OneByteCodeTag

public class ArrayCheckTag
    implements OneByteCodeTag
{

    public ArrayCheckTag(boolean lower, boolean upper)
    {
        lowerCheck = lower;
        upperCheck = upper;
    }

    public byte[] getValue()
    {
        byte b = 0;
        if(lowerCheck)
            b |= 1;
        if(upperCheck)
            b |= 2;
        return (new byte[] {
            b
        });
    }

    public boolean isCheckUpper()
    {
        return upperCheck;
    }

    public boolean isCheckLower()
    {
        return lowerCheck;
    }

    public String getName()
    {
        return "ArrayCheckTag";
    }

    public String toString()
    {
        return (new StringBuilder()).append(lowerCheck ? "[potentially unsafe lower bound]" : "[safe lower bound]").append("").append(upperCheck ? "[potentially unsafe upper bound]" : "[safe upper bound]").toString();
    }

    public static final String NAME = "ArrayCheckTag";
    private final boolean lowerCheck;
    private final boolean upperCheck;
}
