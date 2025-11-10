// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnclosingMethodTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class EnclosingMethodTag
    implements Tag
{

    public EnclosingMethodTag(String c, String m, String s)
    {
        enclosingClass = c;
        enclosingMethod = m;
        enclosingMethodSig = s;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Enclosing Class: ").append(enclosingClass).append(" Enclosing Method: ").append(enclosingMethod).append(" Sig: ").append(enclosingMethodSig).toString();
    }

    public String getName()
    {
        return "EnclosingMethodTag";
    }

    public String getInfo()
    {
        return "EnclosingMethod";
    }

    public String getEnclosingClass()
    {
        return enclosingClass;
    }

    public String getEnclosingMethod()
    {
        return enclosingMethod;
    }

    public String getEnclosingMethodSig()
    {
        return enclosingMethodSig;
    }

    public byte[] getValue()
    {
        throw new RuntimeException("EnclosingMethodTag has no value for bytecode");
    }

    public static final String NAME = "EnclosingMethodTag";
    private final String enclosingClass;
    private final String enclosingMethod;
    private final String enclosingMethodSig;
}
