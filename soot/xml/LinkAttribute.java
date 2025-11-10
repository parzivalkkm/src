// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkAttribute.java

package soot.xml;


public class LinkAttribute
{

    public LinkAttribute(String info, int jimpleLink, int javaLink, String className, String type)
    {
        this.info = info;
        this.jimpleLink = jimpleLink;
        this.javaLink = javaLink;
        this.className = className;
        analysisType = type;
    }

    public String info()
    {
        return info;
    }

    public int jimpleLink()
    {
        return jimpleLink;
    }

    public int javaLink()
    {
        return javaLink;
    }

    public String className()
    {
        return className;
    }

    public boolean isJimpleLink()
    {
        return isJimpleLink;
    }

    public boolean isJavaLink()
    {
        return isJavaLink;
    }

    public String analysisType()
    {
        return analysisType;
    }

    private final String info;
    private final int jimpleLink;
    private final int javaLink;
    private final String className;
    private final boolean isJimpleLink = true;
    private final boolean isJavaLink = true;
    private final String analysisType;
}
