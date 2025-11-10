// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullReadHandler.java

package org.jfree.xml.parser.coretypes;

import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.jfree.xml.parser.XmlReaderException;

public class NullReadHandler extends AbstractXmlReadHandler
{

    public NullReadHandler()
    {
    }

    public Object getObject()
        throws XmlReaderException
    {
        return null;
    }
}
