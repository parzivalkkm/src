// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserFrontend.java

package org.jfree.xml;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.URL;
import javax.xml.parsers.*;
import org.jfree.util.Log;
import org.xml.sax.*;

// Referenced classes of package org.jfree.xml:
//            ElementDefinitionException, FrontendDefaultHandler

public class ParserFrontend
{

    protected ParserFrontend(FrontendDefaultHandler parser)
    {
        if(parser == null)
        {
            throw new NullPointerException();
        } else
        {
            defaulthandler = parser;
            return;
        }
    }

    public boolean isValidateDTD()
    {
        return validateDTD;
    }

    public void setValidateDTD(boolean validateDTD)
    {
        this.validateDTD = validateDTD;
    }

    public EntityResolver getEntityResolver()
    {
        return entityResolver;
    }

    public void setEntityResolver(EntityResolver entityResolver)
    {
        this.entityResolver = entityResolver;
    }

    protected SAXParser getParser()
        throws ParserConfigurationException, SAXException
    {
        if(factory == null)
        {
            factory = SAXParserFactory.newInstance();
            if(isValidateDTD())
                try
                {
                    factory.setValidating(true);
                }
                catch(Exception ex)
                {
                    Log.debug("The parser will not validate the xml document.", ex);
                }
        }
        return factory.newSAXParser();
    }

    public void setDefaultHandler(FrontendDefaultHandler handler)
    {
        if(handler == null)
        {
            throw new NullPointerException();
        } else
        {
            defaulthandler = handler;
            return;
        }
    }

    public FrontendDefaultHandler getDefaultHandler()
    {
        return defaulthandler;
    }

    protected FrontendDefaultHandler createDefaultHandler(URL contentBase)
    {
        FrontendDefaultHandler handler = getDefaultHandler().newInstance();
        if(contentBase != null)
            handler.setConfigProperty("content-base", contentBase.toExternalForm());
        return handler;
    }

    protected Object parse(InputSource input, URL contentBase)
        throws ElementDefinitionException
    {
        XMLReader reader;
        FrontendDefaultHandler handler;
        SAXParser parser = getParser();
        reader = parser.getXMLReader();
        try
        {
            reader.setFeature("http://xml.org/sax/features/validation", isValidateDTD());
        }
        catch(SAXException se)
        {
            Log.debug("The XMLReader will not validate the xml document.", se);
        }
        handler = createDefaultHandler(contentBase);
        configureReader(reader, handler);
        reader.setContentHandler(handler);
        reader.setDTDHandler(handler);
        if(getEntityResolver() != null)
            reader.setEntityResolver(getEntityResolver());
        reader.setErrorHandler(handler);
        reader.parse(input);
        return handler.getResult();
        IOException e;
        e;
        throw new ElementDefinitionException(e);
        ParserConfigurationException e;
        e;
        throw new ElementDefinitionException(e);
        e;
        throw new ElementDefinitionException(e);
    }

    protected void configureReader(XMLReader reader, FrontendDefaultHandler handler)
    {
        try
        {
            reader.setProperty("http://xml.org/sax/properties/lexical-handler", handler.getCommentHandler());
        }
        catch(SAXException se)
        {
            Log.debug("Comments are not supported by this SAX implementation.");
        }
    }

    public Object parse(URL file, URL contentBase)
        throws ElementDefinitionException, IOException
    {
        if(file == null)
        {
            throw new NullPointerException("File may not be null");
        } else
        {
            BufferedInputStream bin = new BufferedInputStream(file.openStream());
            InputSource in = new InputSource(bin);
            in.setSystemId(file.toString());
            Object result = parse(in, contentBase);
            bin.close();
            return result;
        }
    }

    private FrontendDefaultHandler defaulthandler;
    private SAXParserFactory factory;
    private EntityResolver entityResolver;
    private boolean validateDTD;
}
