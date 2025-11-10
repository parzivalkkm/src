// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FatalAdapter.java

package com.sun.xml.bind.v2.util;

import org.xml.sax.*;

public class FatalAdapter
    implements ErrorHandler
{

    public FatalAdapter(ErrorHandler handler)
    {
        core = handler;
    }

    public void warning(SAXParseException exception)
        throws SAXException
    {
        core.warning(exception);
    }

    public void error(SAXParseException exception)
        throws SAXException
    {
        core.fatalError(exception);
    }

    public void fatalError(SAXParseException exception)
        throws SAXException
    {
        core.fatalError(exception);
    }

    private final ErrorHandler core;
}
