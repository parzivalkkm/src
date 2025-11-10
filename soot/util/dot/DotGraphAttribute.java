// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotGraphAttribute.java

package soot.util.dot;


public class DotGraphAttribute
{

    public DotGraphAttribute(String id, String v)
    {
        this.id = id;
        value = v;
    }

    public String toString()
    {
        return (new StringBuilder()).append(id).append('=').append(value).toString();
    }

    public String getID()
    {
        return id;
    }

    public String getValue()
    {
        return value;
    }

    private final String id;
    private final String value;
}
