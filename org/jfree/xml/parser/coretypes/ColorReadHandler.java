// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColorReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.Color;
import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class ColorReadHandler extends AbstractXmlReadHandler
{

    public ColorReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        String encodedValue = attrs.getValue("value");
        color = Color.decode(encodedValue);
        if(attrs.getValue("alpha") != null)
            color = new Color(color.getRed(), color.getGreen(), color.getBlue(), Integer.parseInt(attrs.getValue("alpha")));
    }

    public Object getObject()
    {
        return color;
    }

    private Color color;
}
