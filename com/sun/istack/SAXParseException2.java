// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAXParseException2.java

package com.sun.istack;

import org.xml.sax.Locator;
import org.xml.sax.SAXParseException;

public class SAXParseException2 extends SAXParseException
{

    public SAXParseException2(String message, Locator locator)
    {
        super(message, locator);
    }

    public SAXParseException2(String message, Locator locator, Exception e)
    {
        super(message, locator, e);
    }

    public SAXParseException2(String message, String publicId, String systemId, int lineNumber, int columnNumber)
    {
        super(message, publicId, systemId, lineNumber, columnNumber);
    }

    public SAXParseException2(String message, String publicId, String systemId, int lineNumber, int columnNumber, Exception e)
    {
        super(message, publicId, systemId, lineNumber, columnNumber, e);
    }

    public Throwable getCause()
    {
        return getException();
    }
}
