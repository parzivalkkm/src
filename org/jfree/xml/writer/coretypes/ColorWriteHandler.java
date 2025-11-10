// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColorWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.awt.Color;
import java.io.IOException;
import org.jfree.xml.writer.*;

public class ColorWriteHandler extends AbstractXmlWriteHandler
{

    public ColorWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        Color color = (Color)object;
        AttributeList attribs = new AttributeList();
        if(mPlexAttribute != null)
            attribs.setAttribute(mPlexAttribute, mPlexValue);
        attribs.setAttribute("value", encodeColor(color));
        if(color.getAlpha() != 255)
            attribs.setAttribute("alpha", String.valueOf(color.getAlpha()));
        writer.writeTag(tagName, attribs, true);
    }

    private String encodeColor(Color color)
    {
        return "#" + encodeInt(color.getRed()) + encodeInt(color.getGreen()) + encodeInt(color.getBlue());
    }

    private String encodeInt(int i)
    {
        String retVal = Integer.toHexString(i);
        if(retVal.length() == 1)
            return "0" + retVal;
        else
            return retVal;
    }
}
