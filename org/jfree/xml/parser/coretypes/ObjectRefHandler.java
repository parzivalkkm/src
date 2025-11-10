// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectRefHandler.java

package org.jfree.xml.parser.coretypes;

import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.jfree.xml.parser.RootXmlReadHandler;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class ObjectRefHandler extends AbstractXmlReadHandler
{

    public ObjectRefHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        String tagName = getTagName();
        if(tagName.equals("objectRef"))
        {
            String sourceName = attrs.getValue("source");
            if(sourceName == null)
                throw new SAXException("Source name is not defined.");
            propertyName = attrs.getValue("property");
            if(propertyName == null)
                throw new SAXException("Property name is not defined.");
            object = getRootHandler().getHelperObject(sourceName);
            if(object == null)
                throw new SAXException("Referenced object is undefined.");
        }
    }

    public String getPropertyName()
    {
        return propertyName;
    }

    public Object getObject()
    {
        return object;
    }

    private Object object;
    private String propertyName;
}
