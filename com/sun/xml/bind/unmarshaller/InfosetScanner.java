// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfosetScanner.java

package com.sun.xml.bind.unmarshaller;

import com.sun.xml.bind.v2.runtime.unmarshaller.LocatorEx;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public interface InfosetScanner
{

    public abstract void scan(Object obj)
        throws SAXException;

    public abstract void setContentHandler(ContentHandler contenthandler);

    public abstract ContentHandler getContentHandler();

    public abstract Object getCurrentElement();

    public abstract LocatorEx getLocator();
}
