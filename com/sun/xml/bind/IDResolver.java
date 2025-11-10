// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IDResolver.java

package com.sun.xml.bind;

import java.util.concurrent.Callable;
import javax.xml.bind.ValidationEventHandler;
import org.xml.sax.SAXException;

public abstract class IDResolver
{

    public IDResolver()
    {
    }

    public void startDocument(ValidationEventHandler validationeventhandler)
        throws SAXException
    {
    }

    public void endDocument()
        throws SAXException
    {
    }

    public abstract void bind(String s, Object obj)
        throws SAXException;

    public abstract Callable resolve(String s, Class class1)
        throws SAXException;
}
