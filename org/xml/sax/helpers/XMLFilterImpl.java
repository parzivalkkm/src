// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.io.IOException;
import org.xml.sax.*;

public class XMLFilterImpl
    implements XMLFilter, EntityResolver, DTDHandler, ContentHandler, ErrorHandler
{

    public XMLFilterImpl()
    {
        parent = null;
        locator = null;
        entityResolver = null;
        dtdHandler = null;
        contentHandler = null;
        errorHandler = null;
    }

    public XMLFilterImpl(XMLReader xmlreader)
    {
        parent = null;
        locator = null;
        entityResolver = null;
        dtdHandler = null;
        contentHandler = null;
        errorHandler = null;
        setParent(xmlreader);
    }

    public void setParent(XMLReader xmlreader)
    {
        parent = xmlreader;
    }

    public XMLReader getParent()
    {
        return parent;
    }

    public void setFeature(String s, boolean flag)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(parent != null)
            parent.setFeature(s, flag);
        else
            throw new SAXNotRecognizedException("Feature: " + s);
    }

    public boolean getFeature(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(parent != null)
            return parent.getFeature(s);
        else
            throw new SAXNotRecognizedException("Feature: " + s);
    }

    public void setProperty(String s, Object obj)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(parent != null)
            parent.setProperty(s, obj);
        else
            throw new SAXNotRecognizedException("Property: " + s);
    }

    public Object getProperty(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(parent != null)
            return parent.getProperty(s);
        else
            throw new SAXNotRecognizedException("Property: " + s);
    }

    public void setEntityResolver(EntityResolver entityresolver)
    {
        entityResolver = entityresolver;
    }

    public EntityResolver getEntityResolver()
    {
        return entityResolver;
    }

    public void setDTDHandler(DTDHandler dtdhandler)
    {
        dtdHandler = dtdhandler;
    }

    public DTDHandler getDTDHandler()
    {
        return dtdHandler;
    }

    public void setContentHandler(ContentHandler contenthandler)
    {
        contentHandler = contenthandler;
    }

    public ContentHandler getContentHandler()
    {
        return contentHandler;
    }

    public void setErrorHandler(ErrorHandler errorhandler)
    {
        errorHandler = errorhandler;
    }

    public ErrorHandler getErrorHandler()
    {
        return errorHandler;
    }

    public void parse(InputSource inputsource)
        throws SAXException, IOException
    {
        setupParse();
        parent.parse(inputsource);
    }

    public void parse(String s)
        throws SAXException, IOException
    {
        parse(new InputSource(s));
    }

    public InputSource resolveEntity(String s, String s1)
        throws SAXException, IOException
    {
        if(entityResolver != null)
            return entityResolver.resolveEntity(s, s1);
        else
            return null;
    }

    public void notationDecl(String s, String s1, String s2)
        throws SAXException
    {
        if(dtdHandler != null)
            dtdHandler.notationDecl(s, s1, s2);
    }

    public void unparsedEntityDecl(String s, String s1, String s2, String s3)
        throws SAXException
    {
        if(dtdHandler != null)
            dtdHandler.unparsedEntityDecl(s, s1, s2, s3);
    }

    public void setDocumentLocator(Locator locator1)
    {
        locator = locator1;
        if(contentHandler != null)
            contentHandler.setDocumentLocator(locator1);
    }

    public void startDocument()
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.startDocument();
    }

    public void endDocument()
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.endDocument();
    }

    public void startPrefixMapping(String s, String s1)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.startPrefixMapping(s, s1);
    }

    public void endPrefixMapping(String s)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.endPrefixMapping(s);
    }

    public void startElement(String s, String s1, String s2, Attributes attributes)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.startElement(s, s1, s2, attributes);
    }

    public void endElement(String s, String s1, String s2)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.endElement(s, s1, s2);
    }

    public void characters(char ac[], int i, int j)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.characters(ac, i, j);
    }

    public void ignorableWhitespace(char ac[], int i, int j)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.ignorableWhitespace(ac, i, j);
    }

    public void processingInstruction(String s, String s1)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.processingInstruction(s, s1);
    }

    public void skippedEntity(String s)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.skippedEntity(s);
    }

    public void warning(SAXParseException saxparseexception)
        throws SAXException
    {
        if(errorHandler != null)
            errorHandler.warning(saxparseexception);
    }

    public void error(SAXParseException saxparseexception)
        throws SAXException
    {
        if(errorHandler != null)
            errorHandler.error(saxparseexception);
    }

    public void fatalError(SAXParseException saxparseexception)
        throws SAXException
    {
        if(errorHandler != null)
            errorHandler.fatalError(saxparseexception);
    }

    private void setupParse()
    {
        if(parent == null)
        {
            throw new NullPointerException("No parent for filter");
        } else
        {
            parent.setEntityResolver(this);
            parent.setDTDHandler(this);
            parent.setContentHandler(this);
            parent.setErrorHandler(this);
            return;
        }
    }

    private XMLReader parent;
    private Locator locator;
    private EntityResolver entityResolver;
    private DTDHandler dtdHandler;
    private ContentHandler contentHandler;
    private ErrorHandler errorHandler;
}
