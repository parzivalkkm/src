// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rectangle2DReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.geom.Rectangle2D;
import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class Rectangle2DReadHandler extends AbstractXmlReadHandler
{

    public Rectangle2DReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        String type = attrs.getValue("type");
        rectangle = createRect(type);
        String x = attrs.getValue("x");
        String y = attrs.getValue("y");
        String w = attrs.getValue("width");
        String h = attrs.getValue("height");
        rectangle.setRect(java.lang.Double.parseDouble(x), java.lang.Double.parseDouble(y), java.lang.Double.parseDouble(w), java.lang.Double.parseDouble(h));
    }

    private Rectangle2D createRect(String type)
    {
        if("float".equals(type))
            return new java.awt.geom.Rectangle2D.Float();
        else
            return new java.awt.geom.Rectangle2D.Double();
    }

    public Object getObject()
    {
        return rectangle;
    }

    private Rectangle2D rectangle;
}
