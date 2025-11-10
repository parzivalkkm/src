// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.parsers;

import javax.xml.validation.Schema;
import org.xml.sax.*;

// Referenced classes of package javax.xml.parsers:
//            FactoryConfigurationError, ParserConfigurationException, FactoryFinder, SAXParser

public abstract class SAXParserFactory
{

    protected SAXParserFactory()
    {
        validating = false;
        namespaceAware = false;
    }

    public static SAXParserFactory newInstance()
    {
        try
        {
            return (SAXParserFactory)FactoryFinder.find("javax.xml.parsers.SAXParserFactory", "org.apache.xerces.jaxp.SAXParserFactoryImpl");
        }
        catch(FactoryFinder.ConfigurationError configurationerror)
        {
            throw new FactoryConfigurationError(configurationerror.getException(), configurationerror.getMessage());
        }
    }

    public abstract SAXParser newSAXParser()
        throws ParserConfigurationException, SAXException;

    public void setNamespaceAware(boolean flag)
    {
        namespaceAware = flag;
    }

    public void setValidating(boolean flag)
    {
        validating = flag;
    }

    public boolean isNamespaceAware()
    {
        return namespaceAware;
    }

    public boolean isValidating()
    {
        return validating;
    }

    public abstract void setFeature(String s, boolean flag)
        throws ParserConfigurationException, SAXNotRecognizedException, SAXNotSupportedException;

    public abstract boolean getFeature(String s)
        throws ParserConfigurationException, SAXNotRecognizedException, SAXNotSupportedException;

    public Schema getSchema()
    {
        throw new UnsupportedOperationException("This parser does not support specification \"" + getClass().getPackage().getSpecificationTitle() + "\" version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    public void setSchema(Schema schema)
    {
        throw new UnsupportedOperationException("This parser does not support specification \"" + getClass().getPackage().getSpecificationTitle() + "\" version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    public void setXIncludeAware(boolean flag)
    {
        throw new UnsupportedOperationException("This parser does not support specification \"" + getClass().getPackage().getSpecificationTitle() + "\" version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    public boolean isXIncludeAware()
    {
        throw new UnsupportedOperationException("This parser does not support specification \"" + getClass().getPackage().getSpecificationTitle() + "\" version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    private boolean validating;
    private boolean namespaceAware;
}
