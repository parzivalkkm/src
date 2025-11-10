// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlNamespace.java

package soot.jimple.infoflow.android.axml;


public class AXmlNamespace
{

    public AXmlNamespace(String prefix, String uri, int line)
    {
        this.prefix = prefix;
        this.uri = uri;
        this.line = line;
    }

    public String getPrefix()
    {
        return prefix;
    }

    public String getUri()
    {
        return uri;
    }

    public int getLine()
    {
        return line;
    }

    protected String prefix;
    protected String uri;
    protected int line;
}
