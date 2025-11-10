// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DumpSerializer.java

package com.sun.xml.txw2.output;

import java.io.PrintStream;

// Referenced classes of package com.sun.xml.txw2.output:
//            XmlSerializer

public class DumpSerializer
    implements XmlSerializer
{

    public DumpSerializer(PrintStream out)
    {
        this.out = out;
    }

    public void beginStartTag(String uri, String localName, String prefix)
    {
        out.println((new StringBuilder()).append('<').append(prefix).append(':').append(localName).toString());
    }

    public void writeAttribute(String uri, String localName, String prefix, StringBuilder value)
    {
        out.println((new StringBuilder()).append('@').append(prefix).append(':').append(localName).append('=').append(value).toString());
    }

    public void writeXmlns(String prefix, String uri)
    {
        out.println((new StringBuilder()).append("xmlns:").append(prefix).append('=').append(uri).toString());
    }

    public void endStartTag(String uri, String localName, String prefix)
    {
        out.println('>');
    }

    public void endTag()
    {
        out.println("</  >");
    }

    public void text(StringBuilder text)
    {
        out.println(text);
    }

    public void cdata(StringBuilder text)
    {
        out.println("<![CDATA[");
        out.println(text);
        out.println("]]>");
    }

    public void comment(StringBuilder comment)
    {
        out.println("<!--");
        out.println(comment);
        out.println("-->");
    }

    public void startDocument()
    {
        out.println("<?xml?>");
    }

    public void endDocument()
    {
        out.println("done");
    }

    public void flush()
    {
        out.println("flush");
    }

    private final PrintStream out;
}
