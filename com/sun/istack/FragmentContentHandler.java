// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FragmentContentHandler.java

package com.sun.istack;

import org.xml.sax.*;
import org.xml.sax.helpers.XMLFilterImpl;

public class FragmentContentHandler extends XMLFilterImpl
{

    public FragmentContentHandler()
    {
    }

    public FragmentContentHandler(XMLReader parent)
    {
        super(parent);
    }

    public FragmentContentHandler(ContentHandler handler)
    {
        setContentHandler(handler);
    }

    public void startDocument()
        throws SAXException
    {
    }

    public void endDocument()
        throws SAXException
    {
    }
}
