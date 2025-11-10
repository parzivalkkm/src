// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractXmlReadHandler.java

package org.jfree.xml.parser;

import org.jfree.util.Log;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml.parser:
//            XmlReaderException, XmlReadHandler, RootXmlReadHandler

public abstract class AbstractXmlReadHandler
    implements XmlReadHandler
{

    public AbstractXmlReadHandler()
    {
        firstCall = true;
    }

    public void init(RootXmlReadHandler rootHandler, String tagName)
    {
        if(rootHandler == null)
            throw new NullPointerException("Root handler must not be null");
        if(tagName == null)
        {
            throw new NullPointerException("Tag name must not be null");
        } else
        {
            this.rootHandler = rootHandler;
            this.tagName = tagName;
            return;
        }
    }

    public final void startElement(String tagName, Attributes attrs)
        throws XmlReaderException, SAXException
    {
        if(firstCall)
        {
            if(!this.tagName.equals(tagName))
                throw new SAXException("Expected <" + this.tagName + ">, found <" + tagName + ">");
            firstCall = false;
            startParsing(attrs);
        } else
        {
            XmlReadHandler childHandler = getHandlerForChild(tagName, attrs);
            if(childHandler == null)
            {
                Log.warn("Unknown tag <" + tagName + ">");
                return;
            }
            childHandler.init(getRootHandler(), tagName);
            rootHandler.recurse(childHandler, tagName, attrs);
        }
    }

    public void characters(char ac[], int i, int j)
        throws SAXException
    {
    }

    public final void endElement(String tagName)
        throws SAXException
    {
        if(this.tagName.equals(tagName))
            try
            {
                doneParsing();
                rootHandler.unwind(tagName);
            }
            catch(XmlReaderException xre)
            {
                throw new SAXException(xre);
            }
    }

    protected void startParsing(Attributes attributes)
        throws SAXException, XmlReaderException
    {
    }

    protected void doneParsing()
        throws SAXException, XmlReaderException
    {
    }

    protected XmlReadHandler getHandlerForChild(String tagName, Attributes atts)
        throws XmlReaderException, SAXException
    {
        return null;
    }

    public String getTagName()
    {
        return tagName;
    }

    public RootXmlReadHandler getRootHandler()
    {
        return rootHandler;
    }

    private RootXmlReadHandler rootHandler;
    private String tagName;
    private boolean firstCall;
}
