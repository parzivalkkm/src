// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.parsers;

import java.io.*;
import javax.xml.validation.Schema;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.xml.sax.*;

// Referenced classes of package javax.xml.parsers:
//            FilePathToURI

public abstract class DocumentBuilder
{

    protected DocumentBuilder()
    {
    }

    public void reset()
    {
        throw new UnsupportedOperationException("This DocumentBuilder, \"" + getClass().getName() + "\", does not support the reset functionality." + "  Specification \"" + getClass().getPackage().getSpecificationTitle() + "\"" + " version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    public Document parse(InputStream inputstream)
        throws SAXException, IOException
    {
        if(inputstream == null)
        {
            throw new IllegalArgumentException("InputStream cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(inputstream);
            return parse(inputsource);
        }
    }

    public Document parse(InputStream inputstream, String s)
        throws SAXException, IOException
    {
        if(inputstream == null)
        {
            throw new IllegalArgumentException("InputStream cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(inputstream);
            inputsource.setSystemId(s);
            return parse(inputsource);
        }
    }

    public Document parse(String s)
        throws SAXException, IOException
    {
        if(s == null)
        {
            throw new IllegalArgumentException("URI cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(s);
            return parse(inputsource);
        }
    }

    public Document parse(File file)
        throws SAXException, IOException
    {
        if(file == null)
        {
            throw new IllegalArgumentException("File cannot be null");
        } else
        {
            String s = FilePathToURI.filepath2URI(file.getAbsolutePath());
            InputSource inputsource = new InputSource(s);
            return parse(inputsource);
        }
    }

    public abstract Document parse(InputSource inputsource)
        throws SAXException, IOException;

    public abstract boolean isNamespaceAware();

    public abstract boolean isValidating();

    public abstract void setEntityResolver(EntityResolver entityresolver);

    public abstract void setErrorHandler(ErrorHandler errorhandler);

    public abstract Document newDocument();

    public abstract DOMImplementation getDOMImplementation();

    public Schema getSchema()
    {
        throw new UnsupportedOperationException("This parser does not support specification \"" + getClass().getPackage().getSpecificationTitle() + "\" version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    public boolean isXIncludeAware()
    {
        throw new UnsupportedOperationException("This parser does not support specification \"" + getClass().getPackage().getSpecificationTitle() + "\" version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    private static final boolean DEBUG = false;
}
