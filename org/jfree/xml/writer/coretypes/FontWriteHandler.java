// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.awt.Font;
import java.io.IOException;
import org.jfree.xml.writer.*;

public class FontWriteHandler extends AbstractXmlWriteHandler
{

    public FontWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        Font font = (Font)object;
        AttributeList attribs = new AttributeList();
        if(mPlexAttribute != null)
            attribs.setAttribute(mPlexAttribute, mPlexValue);
        attribs.setAttribute("family", font.getFamily());
        attribs.setAttribute("size", String.valueOf(font.getSize()));
        attribs.setAttribute("style", String.valueOf(getFontStyle(font)));
        writer.writeTag(tagName, attribs, true);
    }

    private String getFontStyle(Font font)
    {
        if(font.isBold() && font.isItalic())
            return "bold-italic";
        if(font.isBold())
            return "bold";
        if(font.isItalic())
            return "italic";
        else
            return "plain";
    }
}
