// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SignatureTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class SignatureTag
    implements Tag
{

    public SignatureTag(String signature)
    {
        this.signature = signature;
    }

    public String getSignature()
    {
        return signature;
    }

    public String getName()
    {
        return "SignatureTag";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("SignatureTag has no value for bytecode");
    }

    public String getInfo()
    {
        return "Signature";
    }

    public String toString()
    {
        return (new StringBuilder()).append("Signature: ").append(signature).toString();
    }

    public static final String NAME = "SignatureTag";
    private final String signature;
}
