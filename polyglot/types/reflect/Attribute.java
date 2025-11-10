// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Attribute.java

package polyglot.types.reflect;


public abstract class Attribute
{

    public Attribute(int nameIndex, int length)
    {
        this.nameIndex = nameIndex;
        this.length = length;
    }

    protected int nameIndex;
    protected int length;
}
