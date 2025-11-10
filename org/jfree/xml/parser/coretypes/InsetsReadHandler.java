// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsetsReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.Insets;
import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.jfree.xml.parser.XmlReaderException;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class InsetsReadHandler extends AbstractXmlReadHandler
{

    public InsetsReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        String top = attrs.getValue("top");
        String left = attrs.getValue("left");
        String bottom = attrs.getValue("bottom");
        String right = attrs.getValue("right");
        insets = new Insets(Integer.parseInt(top), Integer.parseInt(left), Integer.parseInt(bottom), Integer.parseInt(right));
    }

    public Object getObject()
        throws XmlReaderException
    {
        return insets;
    }

    private Insets insets;
}
