// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Point2DReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.geom.Point2D;
import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class Point2DReadHandler extends AbstractXmlReadHandler
{

    public Point2DReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        String x = attrs.getValue("x");
        String y = attrs.getValue("y");
        point = new java.awt.geom.Point2D.Double(java.lang.Double.parseDouble(x), java.lang.Double.parseDouble(y));
    }

    public Point2D getPoint2D()
    {
        return point;
    }

    public Object getObject()
    {
        return point;
    }

    private Point2D point;
}
