// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.validation;

import java.io.File;
import java.net.URL;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import org.w3c.dom.ls.LSResourceResolver;
import org.xml.sax.*;

// Referenced classes of package javax.xml.validation:
//            SchemaFactoryFinder, SecuritySupport, Schema

public abstract class SchemaFactory
{

    protected SchemaFactory()
    {
    }

    public static final SchemaFactory newInstance(String s)
    {
        ClassLoader classloader = SecuritySupport.getContextClassLoader();
        if(classloader == null)
            classloader = (javax.xml.validation.SchemaFactory.class).getClassLoader();
        SchemaFactory schemafactory = (new SchemaFactoryFinder(classloader)).newFactory(s);
        if(schemafactory == null)
            throw new IllegalArgumentException(s);
        else
            return schemafactory;
    }

    public abstract boolean isSchemaLanguageSupported(String s);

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

    public abstract void setErrorHandler(ErrorHandler errorhandler);

    public abstract ErrorHandler getErrorHandler();

    public abstract void setResourceResolver(LSResourceResolver lsresourceresolver);

    public abstract LSResourceResolver getResourceResolver();

    public Schema newSchema(Source source)
        throws SAXException
    {
        return newSchema(new Source[] {
            source
        });
    }

    public Schema newSchema(File file)
        throws SAXException
    {
        return newSchema(((Source) (new StreamSource(file))));
    }

    public Schema newSchema(URL url)
        throws SAXException
    {
        return newSchema(((Source) (new StreamSource(url.toExternalForm()))));
    }

    public abstract Schema newSchema(Source asource[])
        throws SAXException;

    public abstract Schema newSchema()
        throws SAXException;
}
