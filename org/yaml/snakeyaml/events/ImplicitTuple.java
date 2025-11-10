// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImplicitTuple.java

package org.yaml.snakeyaml.events;


public class ImplicitTuple
{

    public ImplicitTuple(boolean plain, boolean nonplain)
    {
        this.plain = plain;
        nonPlain = nonplain;
    }

    public boolean canOmitTagInPlainScalar()
    {
        return plain;
    }

    public boolean canOmitTagInNonPlainScalar()
    {
        return nonPlain;
    }

    public boolean bothFalse()
    {
        return !plain && !nonPlain;
    }

    public String toString()
    {
        return (new StringBuilder()).append("implicit=[").append(plain).append(", ").append(nonPlain).append("]").toString();
    }

    private final boolean plain;
    private final boolean nonPlain;
}
