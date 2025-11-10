// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlSerializer.java

package com.sun.xml.txw2.output;


public interface XmlSerializer
{

    public abstract void startDocument();

    public abstract void beginStartTag(String s, String s1, String s2);

    public abstract void writeAttribute(String s, String s1, String s2, StringBuilder stringbuilder);

    public abstract void writeXmlns(String s, String s1);

    public abstract void endStartTag(String s, String s1, String s2);

    public abstract void endTag();

    public abstract void text(StringBuilder stringbuilder);

    public abstract void cdata(StringBuilder stringbuilder);

    public abstract void comment(StringBuilder stringbuilder);

    public abstract void endDocument();

    public abstract void flush();
}
