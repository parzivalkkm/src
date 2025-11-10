// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAXException2.java

package com.sun.istack;

import org.xml.sax.SAXException;

public class SAXException2 extends SAXException
{

    public SAXException2(String message)
    {
        super(message);
    }

    public SAXException2(Exception e)
    {
        super(e);
    }

    public SAXException2(String message, Exception e)
    {
        super(message, e);
    }

    public Throwable getCause()
    {
        return getException();
    }
}
