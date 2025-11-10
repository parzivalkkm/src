// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.java

package org.jfree.xml;

import java.util.HashMap;
import java.util.Stack;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml:
//            FrontendDefaultHandler, ElementDefinitionHandler, ParseException, CommentHandler

public abstract class Parser extends FrontendDefaultHandler
{

    public Parser()
    {
        activeFactories = new Stack();
        parserHelperObjects = new HashMap();
    }

    public String[] getComments()
    {
        return getCommentHandler().getComments();
    }

    public void pushFactory(ElementDefinitionHandler factory)
    {
        activeFactories.push(factory);
    }

    public ElementDefinitionHandler peekFactory()
    {
        return (ElementDefinitionHandler)activeFactories.peek();
    }

    public ElementDefinitionHandler popFactory()
    {
        activeFactories.pop();
        return peekFactory();
    }

    public void endDocument()
        throws SAXException
    {
    }

    public void startDocument()
        throws SAXException
    {
        activeFactories.clear();
        pushFactory(getInitialFactory());
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        try
        {
            peekFactory().characters(ch, start, length);
        }
        catch(ParseException pe)
        {
            throw pe;
        }
        catch(Exception e)
        {
            throw new ParseException(e, getLocator());
        }
    }

    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {
        try
        {
            peekFactory().endElement(qName);
        }
        catch(ParseException pe)
        {
            throw pe;
        }
        catch(Exception e)
        {
            throw new ParseException(e, getLocator());
        }
        getCommentHandler().clearComments();
        break MISSING_BLOCK_LABEL_53;
        Exception exception;
        exception;
        getCommentHandler().clearComments();
        throw exception;
    }

    public void startElement(String uri, String localName, String qName, Attributes attributes)
        throws SAXException
    {
        try
        {
            peekFactory().startElement(qName, attributes);
        }
        catch(ParseException pe)
        {
            throw pe;
        }
        catch(Exception e)
        {
            throw new ParseException(e, getLocator());
        }
        getCommentHandler().clearComments();
        break MISSING_BLOCK_LABEL_55;
        Exception exception;
        exception;
        getCommentHandler().clearComments();
        throw exception;
    }

    public void setInitialFactory(ElementDefinitionHandler factory)
    {
        initialFactory = factory;
    }

    public ElementDefinitionHandler getInitialFactory()
    {
        return initialFactory;
    }

    public void setHelperObject(String key, Object value)
    {
        if(value == null)
            parserHelperObjects.remove(key);
        else
            parserHelperObjects.put(key, value);
    }

    public Object getHelperObject(String key)
    {
        return parserHelperObjects.get(key);
    }

    public abstract Parser getInstance();

    public final FrontendDefaultHandler newInstance()
    {
        return getInstance();
    }

    public abstract Object getResult();

    public static final String CONTENTBASE_KEY = "content-base";
    private Stack activeFactories;
    private ElementDefinitionHandler initialFactory;
    private HashMap parserHelperObjects;
}
