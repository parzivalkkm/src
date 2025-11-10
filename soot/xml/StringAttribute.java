// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringAttribute.java

package soot.xml;


public class StringAttribute
{

    public StringAttribute(String info, String type)
    {
        this.info = info;
        analysisType = type;
    }

    public String info()
    {
        return info;
    }

    public String analysisType()
    {
        return analysisType;
    }

    private final String info;
    private final String analysisType;
}
