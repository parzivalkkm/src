// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringReadHandler.java

package org.jfree.xml.parser.coretypes;

import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.jfree.xml.parser.XmlReaderException;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class StringReadHandler extends AbstractXmlReadHandler
{

    public StringReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        buffer = new StringBuffer();
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        buffer.append(ch, start, length);
    }

    protected void doneParsing()
        throws SAXException, XmlReaderException
    {
        result = buffer.toString();
        buffer = null;
    }

    public String getResult()
    {
        return result;
    }

    public Object getObject()
    {
        return result;
    }

    private StringBuffer buffer;
    private String result;
}
