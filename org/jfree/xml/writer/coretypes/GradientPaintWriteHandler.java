// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientPaintWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.awt.GradientPaint;
import java.io.IOException;
import org.jfree.xml.writer.*;

public class GradientPaintWriteHandler extends AbstractXmlWriteHandler
{

    public GradientPaintWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        GradientPaint paint = (GradientPaint)object;
        writer.writeTag(tagName, mPlexAttribute, mPlexValue, false);
        writer.startBlock();
        RootXmlWriteHandler rootHandler = getRootHandler();
        rootHandler.write("color1", paint.getColor1(), java.awt.Color.class, writer);
        writer.allowLineBreak();
        rootHandler.write("color2", paint.getColor2(), java.awt.Color.class, writer);
        writer.allowLineBreak();
        rootHandler.write("point1", paint.getPoint1(), java.awt.geom.Point2D.class, writer);
        writer.allowLineBreak();
        rootHandler.write("point2", paint.getPoint2(), java.awt.geom.Point2D.class, writer);
        writer.endBlock();
        writer.writeCloseTag(tagName);
    }
}
