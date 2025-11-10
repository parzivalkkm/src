// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.parsers;

import java.io.*;
import javax.xml.validation.Schema;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package javax.xml.parsers:
//            FilePathToURI

public abstract class SAXParser
{

    protected SAXParser()
    {
    }

    public void reset()
    {
        throw new UnsupportedOperationException("This SAXParser, \"" + getClass().getName() + "\", does not support the reset functionality." + "  Specification \"" + getClass().getPackage().getSpecificationTitle() + "\"" + " version \"" + getClass().getPackage().getSpecificationVersion() + "\"");
    }

    public void parse(InputStream inputstream, HandlerBase handlerbase)
        throws SAXException, IOException
    {
        if(inputstream == null)
        {
            throw new IllegalArgumentException("InputStream cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(inputstream);
            parse(inputsource, handlerbase);
            return;
        }
    }

    public void parse(InputStream inputstream, HandlerBase handlerbase, String s)
        throws SAXException, IOException
    {
        if(inputstream == null)
        {
            throw new IllegalArgumentException("InputStream cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(inputstream);
            inputsource.setSystemId(s);
            parse(inputsource, handlerbase);
            return;
        }
    }

    public void parse(InputStream inputstream, DefaultHandler defaulthandler)
        throws SAXException, IOException
    {
        if(inputstream == null)
        {
            throw new IllegalArgumentException("InputStream cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(inputstream);
            parse(inputsource, defaulthandler);
            return;
        }
    }

    public void parse(InputStream inputstream, DefaultHandler defaulthandler, String s)
        throws SAXException, IOException
    {
        if(inputstream == null)
        {
            throw new IllegalArgumentException("InputStream cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(inputstream);
            inputsource.setSystemId(s);
            parse(inputsource, defaulthandler);
            return;
        }
    }

    public void parse(String s, HandlerBase handlerbase)
        throws SAXException, IOException
    {
        if(s == null)
        {
            throw new IllegalArgumentException("uri cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(s);
            parse(inputsource, handlerbase);
            return;
        }
    }

    public void parse(String s, DefaultHandler defaulthandler)
        throws SAXException, IOException
    {
        if(s == null)
        {
            throw new IllegalArgumentException("uri cannot be null");
        } else
        {
            InputSource inputsource = new InputSource(s);
            parse(inputsource, defaulthandler);
            return;
        }
    }

    public void parse(File file, HandlerBase handlerbase)
        throws SAXException, IOException
    {
        if(file == null)
        {
            throw new IllegalArgumentException("File cannot be null");
        } else
        {
            String s = FilePathToURI.filepath2URI(file.getAbsolutePath());
            InputSource inputsource = new InputSource(s);
            parse(inputsource, handlerbase);
            return;
        }
    }

    public void parse(File file, DefaultHandler defaulthandler)
        throws SAXException, IOException
    {
        if(file == null)
        {
            throw new IllegalArgumentException("File cannot be null");
        } else
        {
            String s = FilePathToURI.filepath2URI(file.getAbsolutePath());
            InputSource inputsource = new InputSource(s);
            parse(inputsource, defaulthandler);
            return;
        }
    }

    public void parse(InputSource inputsource, HandlerBase handlerbase)
        throws SAXException, IOException
    {
        if(inputsource == null)
            throw new IllegalArgumentException("InputSource cannot be null");
        Parser parser = getParser();
        if(handlerbase != null)
        {
            parser.setDocumentHandler(handlerbase);
            parser.setEntityResolver(handlerbase);
            parser.setErrorHandler(handlerbase);
            parser.setDTDHandler(handlerbase);
        }
        parser.parse(inputsource);
    }

    public void parse(InputSource inputsource, DefaultHandler defaulthandler)
        throws SAXException, IOException
    {
        if(inputsource == null)
            throw new IllegalArgumentException("InputSource cannot be null");
        XMLReader xmlreader = getXMLReader();
        if(defaulthandler != null)
        {
            xmlreader.setContentHandler(defaulthandler);
            xmlreader.setEntityResolver(defaulthandler);
            xmlreader.setErrorHandler(defaulthandler);
            xmlreader.setDTDHandler(defaulthandler);
        }
        xmlreader.parse(inputsource);
    }

    public abstract Parser getParser()
        throws SAXException;

    public abstract XMLReader getXMLReader()
        throws SAXException;

    public abstract boolean isNamespaceAware();

    public abstract boolean isValidating();

    public abstract void setProperty(String s, Object obj)
        throws SAXNotRecognizedException, SAXNotSupportedException;

    public abstract Object getProperty(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException;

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
