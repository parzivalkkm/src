// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RenderingHintsReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.RenderingHints;
import java.util.ArrayList;
import org.jfree.xml.parser.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml.parser.coretypes:
//            RenderingHintValueReadHandler

public class RenderingHintsReadHandler extends AbstractXmlReadHandler
{

    public RenderingHintsReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        handlers = new ArrayList();
    }

    protected XmlReadHandler getHandlerForChild(String tagName, Attributes atts)
        throws XmlReaderException, SAXException
    {
        if(!tagName.equals("entry"))
        {
            throw new SAXException("Expected 'entry' tag.");
        } else
        {
            XmlReadHandler handler = new RenderingHintValueReadHandler();
            handlers.add(handler);
            return handler;
        }
    }

    protected void doneParsing()
        throws SAXException, XmlReaderException
    {
        renderingHints = new RenderingHints(null);
        for(int i = 0; i < handlers.size(); i++)
        {
            RenderingHintValueReadHandler rh = (RenderingHintValueReadHandler)handlers.get(i);
            renderingHints.put(rh.getKey(), rh.getValue());
        }

    }

    public Object getObject()
        throws XmlReaderException
    {
        return renderingHints;
    }

    private ArrayList handlers;
    private RenderingHints renderingHints;
}
