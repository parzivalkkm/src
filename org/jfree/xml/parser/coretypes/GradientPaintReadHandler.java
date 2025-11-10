// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientPaintReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.geom.Point2D;
import org.jfree.xml.parser.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class GradientPaintReadHandler extends AbstractXmlReadHandler
{

    public GradientPaintReadHandler()
    {
    }

    public Object getObject()
    {
        return gradient;
    }

    protected XmlReadHandler getHandlerForChild(String tagName, Attributes atts)
        throws SAXException, XmlReaderException
    {
        if("color1".equals(tagName))
        {
            color1Handler = getRootHandler().createHandler(java.awt.Color.class, tagName, atts);
            return color1Handler;
        }
        if("color2".equals(tagName))
        {
            color2Handler = getRootHandler().createHandler(java.awt.Color.class, tagName, atts);
            return color2Handler;
        }
        if("point1".equals(tagName))
        {
            point1Handler = getRootHandler().createHandler(java.awt.geom.Point2D.class, tagName, atts);
            return point1Handler;
        }
        if("point2".equals(tagName))
        {
            point2Handler = getRootHandler().createHandler(java.awt.geom.Point2D.class, tagName, atts);
            return point2Handler;
        } else
        {
            return null;
        }
    }

    protected void doneParsing()
        throws XmlReaderException
    {
        if(point1Handler == null || point2Handler == null || color1Handler == null || color2Handler == null)
        {
            throw new XmlReaderException("Not all required subelements are defined.");
        } else
        {
            gradient = new GradientPaint((Point2D)point1Handler.getObject(), (Color)color1Handler.getObject(), (Point2D)point2Handler.getObject(), (Color)color2Handler.getObject());
            return;
        }
    }

    private GradientPaint gradient;
    private XmlReadHandler color1Handler;
    private XmlReadHandler color2Handler;
    private XmlReadHandler point1Handler;
    private XmlReadHandler point2Handler;
}
