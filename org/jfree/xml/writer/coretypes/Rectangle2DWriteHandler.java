// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rectangle2DWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.awt.geom.Rectangle2D;
import java.io.IOException;
import org.jfree.xml.writer.*;

public class Rectangle2DWriteHandler extends AbstractXmlWriteHandler
{

    public Rectangle2DWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        Rectangle2D rect = (Rectangle2D)object;
        double x = rect.getX();
        double y = rect.getY();
        double w = rect.getWidth();
        double h = rect.getHeight();
        AttributeList attribs = new AttributeList();
        if(mPlexAttribute != null)
            attribs.setAttribute(mPlexAttribute, mPlexValue);
        attribs.setAttribute("x", String.valueOf(x));
        attribs.setAttribute("y", String.valueOf(y));
        attribs.setAttribute("width", String.valueOf(w));
        attribs.setAttribute("height", String.valueOf(h));
        writer.writeTag(tagName, attribs, true);
    }
}
