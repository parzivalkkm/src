// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Point2DWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.awt.geom.Point2D;
import java.io.IOException;
import org.jfree.xml.writer.*;

public class Point2DWriteHandler extends AbstractXmlWriteHandler
{

    public Point2DWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        Point2D point = (Point2D)object;
        double x = point.getX();
        double y = point.getY();
        AttributeList attribs = new AttributeList();
        if(mPlexAttribute != null)
            attribs.setAttribute(mPlexAttribute, mPlexValue);
        attribs.setAttribute("x", String.valueOf(x));
        attribs.setAttribute("y", String.valueOf(y));
        writer.writeTag(tagName, attribs, true);
    }
}
