// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DebugTypeTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            SignatureTag

public class DebugTypeTag extends SignatureTag
{

    public DebugTypeTag(String signature)
    {
        super(signature);
    }

    public String toString()
    {
        return (new StringBuilder()).append("DebugType: ").append(getSignature()).toString();
    }

    public String getName()
    {
        return "DebugTypeTag";
    }

    public String getInfo()
    {
        return "DebugType";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("DebugTypeTag has no value for bytecode");
    }

    public static final String NAME = "DebugTypeTag";
}
