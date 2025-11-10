// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicStrokeWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.awt.BasicStroke;
import java.io.IOException;
import org.jfree.xml.writer.*;

public class BasicStrokeWriteHandler extends AbstractXmlWriteHandler
{

    public BasicStrokeWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        BasicStroke stroke = (BasicStroke)object;
        float dashArray[] = stroke.getDashArray();
        float dashPhase = stroke.getDashPhase();
        int endCap = stroke.getEndCap();
        int lineJoin = stroke.getLineJoin();
        float lineWidth = stroke.getLineWidth();
        float miterLimit = stroke.getMiterLimit();
        AttributeList attribs = new AttributeList();
        if(mPlexAttribute != null)
            attribs.setAttribute(mPlexAttribute, mPlexValue);
        attribs.setAttribute("type", "basic");
        attribs.setAttribute("endCap", String.valueOf(endCap));
        attribs.setAttribute("lineJoin", String.valueOf(lineJoin));
        attribs.setAttribute("lineWidth", String.valueOf(lineWidth));
        attribs.setAttribute("miterLimit", String.valueOf(miterLimit));
        if(dashArray != null)
        {
            attribs.setAttribute("dashArray", toString(dashArray));
            attribs.setAttribute("dashPhase", String.valueOf(dashPhase));
        }
        writer.writeTag(tagName, attribs, true);
    }

    private String toString(float dashArray[])
    {
        StringBuffer buffer = new StringBuffer();
        for(int i = 0; i < dashArray.length; i++)
        {
            float f = dashArray[i];
            if(i != 0)
                buffer.append(',');
            buffer.append(f);
        }

        return buffer.toString();
    }
}
