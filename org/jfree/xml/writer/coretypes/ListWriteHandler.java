// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.jfree.xml.writer.*;

public class ListWriteHandler extends AbstractXmlWriteHandler
{

    public ListWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        writer.writeTag(tagName, mPlexAttribute, mPlexValue, false);
        List list = (List)object;
        for(Iterator it = list.iterator(); it.hasNext();)
        {
            Object value = it.next();
            if(value == null)
                writer.writeTag("null", true);
            else
                getRootHandler().write("object", value, java.lang.Object.class, writer);
        }

        writer.writeCloseTag(tagName);
    }
}
