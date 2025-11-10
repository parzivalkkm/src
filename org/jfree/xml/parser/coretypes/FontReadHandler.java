// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.Font;
import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class FontReadHandler extends AbstractXmlReadHandler
{

    public FontReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        String family = attrs.getValue("family");
        int size = Integer.parseInt(attrs.getValue("size"));
        int style = getFontStyle(attrs.getValue("style"));
        font = new Font(family, style, size);
    }

    private int getFontStyle(String style)
    {
        if("bold-italic".equals(style))
            return 3;
        if("bold".equals(style))
            return 1;
        return !"italic".equals(style) ? 0 : 2;
    }

    public Object getObject()
    {
        return font;
    }

    private Font font;
}
