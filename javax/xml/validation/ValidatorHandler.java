// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.validation;

import org.w3c.dom.ls.LSResourceResolver;
import org.xml.sax.*;

// Referenced classes of package javax.xml.validation:
//            TypeInfoProvider

public abstract class ValidatorHandler
    implements ContentHandler
{

    protected ValidatorHandler()
    {
    }

    public abstract void setContentHandler(ContentHandler contenthandler);

    public abstract ContentHandler getContentHandler();

    public abstract void setErrorHandler(ErrorHandler errorhandler);

    public abstract ErrorHandler getErrorHandler();

    public abstract void setResourceResolver(LSResourceResolver lsresourceresolver);

    public abstract LSResourceResolver getResourceResolver();

    public abstract TypeInfoProvider getTypeInfoProvider();

    public boolean getFeature(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException();
        else
            throw new SAXNotRecognizedException(s);
    }

    public void setFeature(String s, boolean flag)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException();
        else
            throw new SAXNotRecognizedException(s);
    }

    public void setProperty(String s, Object obj)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException();
        else
            throw new SAXNotRecognizedException(s);
    }

    public Object getProperty(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException();
        else
            throw new SAXNotRecognizedException(s);
    }

    public abstract void skippedEntity(String s)
        throws SAXException;

    public abstract void processingInstruction(String s, String s1)
        throws SAXException;

    public abstract void ignorableWhitespace(char ac[], int i, int j)
        throws SAXException;

    public abstract void characters(char ac[], int i, int j)
        throws SAXException;

    public abstract void endElement(String s, String s1, String s2)
        throws SAXException;

    public abstract void startElement(String s, String s1, String s2, Attributes attributes)
        throws SAXException;

    public abstract void endPrefixMapping(String s)
        throws SAXException;

    public abstract void startPrefixMapping(String s, String s1)
        throws SAXException;

    public abstract void endDocument()
        throws SAXException;

    public abstract void startDocument()
        throws SAXException;

    public abstract void setDocumentLocator(Locator locator);
}
