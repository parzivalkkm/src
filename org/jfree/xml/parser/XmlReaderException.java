// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlReaderException.java

package org.jfree.xml.parser;

import org.jfree.xml.util.ObjectDescriptionException;

public class XmlReaderException extends ObjectDescriptionException
{

    public XmlReaderException()
    {
    }

    public XmlReaderException(String message)
    {
        super(message);
    }

    public XmlReaderException(String message, Exception ex)
    {
        super(message, ex);
    }
}
