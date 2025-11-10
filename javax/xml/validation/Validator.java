// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.validation;

import java.io.IOException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import org.w3c.dom.ls.LSResourceResolver;
import org.xml.sax.*;

public abstract class Validator
{

    protected Validator()
    {
    }

    public abstract void reset();

    public void validate(Source source)
        throws SAXException, IOException
    {
        validate(source, null);
    }

    public abstract void validate(Source source, Result result)
        throws SAXException, IOException;

    public abstract void setErrorHandler(ErrorHandler errorhandler);

    public abstract ErrorHandler getErrorHandler();

    public abstract void setResourceResolver(LSResourceResolver lsresourceresolver);

    public abstract LSResourceResolver getResourceResolver();

    public boolean getFeature(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException("the name parameter is null");
        else
            throw new SAXNotRecognizedException(s);
    }

    public void setFeature(String s, boolean flag)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException("the name parameter is null");
        else
            throw new SAXNotRecognizedException(s);
    }

    public void setProperty(String s, Object obj)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException("the name parameter is null");
        else
            throw new SAXNotRecognizedException(s);
    }

    public Object getProperty(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s == null)
            throw new NullPointerException("the name parameter is null");
        else
            throw new SAXNotRecognizedException(s);
    }
}
