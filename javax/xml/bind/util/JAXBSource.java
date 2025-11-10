// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBSource.java

package javax.xml.bind.util;

import javax.xml.bind.*;
import javax.xml.transform.sax.SAXSource;
import org.xml.sax.*;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.XMLFilterImpl;

// Referenced classes of package javax.xml.bind.util:
//            Messages

public class JAXBSource extends SAXSource
{

    public JAXBSource(JAXBContext context, Object contentObject)
        throws JAXBException
    {
        this(context != null ? context.createMarshaller() : assertionFailed(Messages.format("JAXBSource.NullContext")), contentObject != null ? contentObject : ((Object) (assertionFailed(Messages.format("JAXBSource.NullContent")))));
    }

    public JAXBSource(Marshaller marshaller, Object contentObject)
        throws JAXBException
    {
        pseudoParser = new XMLReader() {

            public boolean getFeature(String name)
                throws SAXNotRecognizedException
            {
                if(name.equals("http://xml.org/sax/features/namespaces"))
                    return true;
                if(name.equals("http://xml.org/sax/features/namespace-prefixes"))
                    return false;
                else
                    throw new SAXNotRecognizedException(name);
            }

            public void setFeature(String name, boolean value)
                throws SAXNotRecognizedException
            {
                if(name.equals("http://xml.org/sax/features/namespaces") && value)
                    return;
                if(name.equals("http://xml.org/sax/features/namespace-prefixes") && !value)
                    return;
                else
                    throw new SAXNotRecognizedException(name);
            }

            public Object getProperty(String name)
                throws SAXNotRecognizedException
            {
                if("http://xml.org/sax/properties/lexical-handler".equals(name))
                    return lexicalHandler;
                else
                    throw new SAXNotRecognizedException(name);
            }

            public void setProperty(String name, Object value)
                throws SAXNotRecognizedException
            {
                if("http://xml.org/sax/properties/lexical-handler".equals(name))
                {
                    lexicalHandler = (LexicalHandler)value;
                    return;
                } else
                {
                    throw new SAXNotRecognizedException(name);
                }
            }

            public void setEntityResolver(EntityResolver resolver)
            {
                entityResolver = resolver;
            }

            public EntityResolver getEntityResolver()
            {
                return entityResolver;
            }

            public void setDTDHandler(DTDHandler handler)
            {
                dtdHandler = handler;
            }

            public DTDHandler getDTDHandler()
            {
                return dtdHandler;
            }

            public void setContentHandler(ContentHandler handler)
            {
                repeater.setContentHandler(handler);
            }

            public ContentHandler getContentHandler()
            {
                return repeater.getContentHandler();
            }

            public void setErrorHandler(ErrorHandler handler)
            {
                errorHandler = handler;
            }

            public ErrorHandler getErrorHandler()
            {
                return errorHandler;
            }

            public void parse(InputSource input)
                throws SAXException
            {
                parse();
            }

            public void parse(String systemId)
                throws SAXException
            {
                parse();
            }

            public void parse()
                throws SAXException
            {
                try
                {
                    marshaller.marshal(contentObject, (XMLFilterImpl)repeater);
                }
                catch(JAXBException e)
                {
                    SAXParseException se = new SAXParseException(e.getMessage(), null, null, -1, -1, e);
                    if(errorHandler != null)
                        errorHandler.fatalError(se);
                    throw se;
                }
            }

            private LexicalHandler lexicalHandler;
            private EntityResolver entityResolver;
            private DTDHandler dtdHandler;
            private XMLFilter repeater;
            private ErrorHandler errorHandler;
            final JAXBSource this$0;

            
            {
                this.this$0 = JAXBSource.this;
                super();
                repeater = new XMLFilterImpl();
            }
        }
;
        if(marshaller == null)
            throw new JAXBException(Messages.format("JAXBSource.NullMarshaller"));
        if(contentObject == null)
        {
            throw new JAXBException(Messages.format("JAXBSource.NullContent"));
        } else
        {
            this.marshaller = marshaller;
            this.contentObject = contentObject;
            super.setXMLReader(pseudoParser);
            super.setInputSource(new InputSource());
            return;
        }
    }

    private static Marshaller assertionFailed(String message)
        throws JAXBException
    {
        throw new JAXBException(message);
    }

    private final Marshaller marshaller;
    private final Object contentObject;
    private final XMLReader pseudoParser;


}
