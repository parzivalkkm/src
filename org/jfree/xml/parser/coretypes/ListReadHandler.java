// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.util.*;
import org.jfree.xml.parser.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class ListReadHandler extends AbstractXmlReadHandler
{

    public ListReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        listType = attrs.getValue("type");
        if(listType == null)
            listType = "array-list";
        handlers = new ArrayList();
    }

    protected XmlReadHandler getHandlerForChild(String tagName, Attributes atts)
        throws XmlReaderException, SAXException
    {
        XmlReadHandler handler = getRootHandler().createHandler(java.lang.Object.class, tagName, atts);
        handlers.add(handler);
        return handler;
    }

    protected void doneParsing()
        throws SAXException, XmlReaderException
    {
        XmlReadHandler handler[] = (XmlReadHandler[])(XmlReadHandler[])handlers.toArray(new XmlReadHandler[handlers.size()]);
        retval = createList(handler.length);
        for(int i = 0; i < handler.length; i++)
            retval.add(handler[i].getObject());

        handlers.clear();
    }

    private List createList(int initialSize)
    {
        if(listType.equals("stack"))
            return new Stack();
        if(listType.equals("linked-list"))
            return new LinkedList();
        if(listType.equals("vector"))
            return new Vector(initialSize);
        else
            return new ArrayList(initialSize);
    }

    public Object getObject()
    {
        return retval;
    }

    private List retval;
    private ArrayList handlers;
    private String listType;
}
