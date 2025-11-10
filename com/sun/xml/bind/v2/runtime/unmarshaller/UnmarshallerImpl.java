// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmarshallerImpl.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.IDResolver;
import com.sun.xml.bind.api.ClassResolver;
import com.sun.xml.bind.unmarshaller.*;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.util.XmlFactory;
import java.io.*;
import javax.xml.bind.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.attachment.AttachmentUnmarshaller;
import javax.xml.bind.helpers.AbstractUnmarshallerImpl;
import javax.xml.parsers.*;
import javax.xml.stream.*;
import javax.xml.stream.events.XMLEvent;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import org.w3c.dom.*;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            DefaultIDResolver, UnmarshallingContext, InterningXmlVisitor, SAXConnector, 
//            ValidatingUnmarshaller, MTOMDecorator, StAXEventConnector, XmlVisitor, 
//            StAXConnector, StAXStreamConnector

public final class UnmarshallerImpl extends AbstractUnmarshallerImpl
    implements ValidationEventHandler, Closeable
{

    public UnmarshallerImpl(JAXBContextImpl context, AssociationMap assoc)
    {
        idResolver = new DefaultIDResolver();
        reader = null;
        this.context = context;
        coordinator = new UnmarshallingContext(this, assoc);
        try
        {
            setEventHandler(this);
        }
        catch(JAXBException e)
        {
            throw new AssertionError(e);
        }
    }

    public UnmarshallerHandler getUnmarshallerHandler()
    {
        return getUnmarshallerHandler(true, null);
    }

    protected XMLReader getXMLReader()
        throws JAXBException
    {
        if(reader == null)
            try
            {
                SAXParserFactory parserFactory = XmlFactory.createParserFactory(context.disableSecurityProcessing);
                parserFactory.setValidating(false);
                reader = parserFactory.newSAXParser().getXMLReader();
            }
            catch(ParserConfigurationException e)
            {
                throw new JAXBException(e);
            }
            catch(SAXException e)
            {
                throw new JAXBException(e);
            }
        return reader;
    }

    private SAXConnector getUnmarshallerHandler(boolean intern, JaxBeanInfo expectedType)
    {
        XmlVisitor h = createUnmarshallerHandler(null, false, expectedType);
        if(intern)
            h = new InterningXmlVisitor(h);
        return new SAXConnector(h, null);
    }

    public final XmlVisitor createUnmarshallerHandler(InfosetScanner scanner, boolean inplace, JaxBeanInfo expectedType)
    {
        coordinator.reset(scanner, inplace, expectedType, idResolver);
        XmlVisitor unmarshaller = coordinator;
        if(schema != null)
            unmarshaller = new ValidatingUnmarshaller(schema, unmarshaller);
        if(attachmentUnmarshaller != null && attachmentUnmarshaller.isXOPPackage())
            unmarshaller = new MTOMDecorator(this, unmarshaller, attachmentUnmarshaller);
        return unmarshaller;
    }

    public static boolean needsInterning(XMLReader reader)
    {
        try
        {
            reader.setFeature("http://xml.org/sax/features/string-interning", true);
        }
        catch(SAXException saxexception) { }
        try
        {
            if(reader.getFeature("http://xml.org/sax/features/string-interning"))
                return false;
        }
        catch(SAXException saxexception1) { }
        return true;
    }

    protected Object unmarshal(XMLReader reader, InputSource source)
        throws JAXBException
    {
        return unmarshal0(reader, source, null);
    }

    protected JAXBElement unmarshal(XMLReader reader, InputSource source, Class expectedType)
        throws JAXBException
    {
        if(expectedType == null)
            throw new IllegalArgumentException();
        else
            return (JAXBElement)unmarshal0(reader, source, getBeanInfo(expectedType));
    }

    private Object unmarshal0(XMLReader reader, InputSource source, JaxBeanInfo expectedType)
        throws JAXBException
    {
        SAXConnector connector = getUnmarshallerHandler(needsInterning(reader), expectedType);
        reader.setContentHandler(connector);
        reader.setErrorHandler(coordinator);
        try
        {
            reader.parse(source);
        }
        catch(IOException e)
        {
            coordinator.clearStates();
            throw new UnmarshalException(e);
        }
        catch(SAXException e)
        {
            coordinator.clearStates();
            throw createUnmarshalException(e);
        }
        Object result = connector.getResult();
        reader.setContentHandler(dummyHandler);
        reader.setErrorHandler(dummyHandler);
        return result;
    }

    public JAXBElement unmarshal(Source source, Class expectedType)
        throws JAXBException
    {
        if(source instanceof SAXSource)
        {
            SAXSource ss = (SAXSource)source;
            XMLReader locReader = ss.getXMLReader();
            if(locReader == null)
                locReader = getXMLReader();
            return unmarshal(locReader, ss.getInputSource(), expectedType);
        }
        if(source instanceof StreamSource)
            return unmarshal(getXMLReader(), streamSourceToInputSource((StreamSource)source), expectedType);
        if(source instanceof DOMSource)
            return unmarshal(((DOMSource)source).getNode(), expectedType);
        else
            throw new IllegalArgumentException();
    }

    public Object unmarshal0(Source source, JaxBeanInfo expectedType)
        throws JAXBException
    {
        if(source instanceof SAXSource)
        {
            SAXSource ss = (SAXSource)source;
            XMLReader locReader = ss.getXMLReader();
            if(locReader == null)
                locReader = getXMLReader();
            return unmarshal0(locReader, ss.getInputSource(), expectedType);
        }
        if(source instanceof StreamSource)
            return unmarshal0(getXMLReader(), streamSourceToInputSource((StreamSource)source), expectedType);
        if(source instanceof DOMSource)
            return unmarshal0(((DOMSource)source).getNode(), expectedType);
        else
            throw new IllegalArgumentException();
    }

    public final ValidationEventHandler getEventHandler()
    {
        try
        {
            return super.getEventHandler();
        }
        catch(JAXBException e)
        {
            throw new AssertionError();
        }
    }

    public final boolean hasEventHandler()
    {
        return getEventHandler() != this;
    }

    public JAXBElement unmarshal(Node node, Class expectedType)
        throws JAXBException
    {
        if(expectedType == null)
            throw new IllegalArgumentException();
        else
            return (JAXBElement)unmarshal0(node, getBeanInfo(expectedType));
    }

    public final Object unmarshal(Node node)
        throws JAXBException
    {
        return unmarshal0(node, null);
    }

    /**
     * @deprecated Method unmarshal is deprecated
     */

    public final Object unmarshal(SAXSource source)
        throws JAXBException
    {
        return super.unmarshal(source);
    }

    public final Object unmarshal0(Node node, JaxBeanInfo expectedType)
        throws JAXBException
    {
        try
        {
            DOMScanner scanner = new DOMScanner();
            InterningXmlVisitor handler = new InterningXmlVisitor(createUnmarshallerHandler(null, false, expectedType));
            scanner.setContentHandler(new SAXConnector(handler, scanner));
            if(node.getNodeType() == 1)
                scanner.scan((Element)node);
            else
            if(node.getNodeType() == 9)
                scanner.scan((Document)node);
            else
                throw new IllegalArgumentException((new StringBuilder()).append("Unexpected node type: ").append(node).toString());
            Object retVal = handler.getContext().getResult();
            handler.getContext().clearResult();
            return retVal;
        }
        catch(SAXException e)
        {
            throw createUnmarshalException(e);
        }
    }

    public Object unmarshal(XMLStreamReader reader)
        throws JAXBException
    {
        return unmarshal0(reader, null);
    }

    public JAXBElement unmarshal(XMLStreamReader reader, Class expectedType)
        throws JAXBException
    {
        if(expectedType == null)
            throw new IllegalArgumentException();
        else
            return (JAXBElement)unmarshal0(reader, getBeanInfo(expectedType));
    }

    public Object unmarshal0(XMLStreamReader reader, JaxBeanInfo expectedType)
        throws JAXBException
    {
        if(reader == null)
            throw new IllegalArgumentException(Messages.format("Unmarshaller.NullReader"));
        int eventType = reader.getEventType();
        if(eventType != 1 && eventType != 7)
            throw new IllegalStateException(Messages.format("Unmarshaller.IllegalReaderState", Integer.valueOf(eventType)));
        XmlVisitor h = createUnmarshallerHandler(null, false, expectedType);
        StAXConnector connector = StAXStreamConnector.create(reader, h);
        try
        {
            connector.bridge();
        }
        catch(XMLStreamException e)
        {
            throw handleStreamException(e);
        }
        Object retVal = h.getContext().getResult();
        h.getContext().clearResult();
        return retVal;
    }

    public JAXBElement unmarshal(XMLEventReader reader, Class expectedType)
        throws JAXBException
    {
        if(expectedType == null)
            throw new IllegalArgumentException();
        else
            return (JAXBElement)unmarshal0(reader, getBeanInfo(expectedType));
    }

    public Object unmarshal(XMLEventReader reader)
        throws JAXBException
    {
        return unmarshal0(reader, null);
    }

    private Object unmarshal0(XMLEventReader reader, JaxBeanInfo expectedType)
        throws JAXBException
    {
        if(reader == null)
            throw new IllegalArgumentException(Messages.format("Unmarshaller.NullReader"));
        try
        {
            XMLEvent event = reader.peek();
            if(!event.isStartElement() && !event.isStartDocument())
                throw new IllegalStateException(Messages.format("Unmarshaller.IllegalReaderState", Integer.valueOf(event.getEventType())));
            boolean isZephyr = reader.getClass().getName().equals("com.sun.xml.stream.XMLReaderImpl");
            XmlVisitor h = createUnmarshallerHandler(null, false, expectedType);
            if(!isZephyr)
                h = new InterningXmlVisitor(h);
            (new StAXEventConnector(reader, h)).bridge();
            return h.getContext().getResult();
        }
        catch(XMLStreamException e)
        {
            throw handleStreamException(e);
        }
    }

    public Object unmarshal0(InputStream input, JaxBeanInfo expectedType)
        throws JAXBException
    {
        return unmarshal0(getXMLReader(), new InputSource(input), expectedType);
    }

    private static JAXBException handleStreamException(XMLStreamException e)
    {
        Throwable ne = e.getNestedException();
        if(ne instanceof JAXBException)
            return (JAXBException)ne;
        if(ne instanceof SAXException)
            return new UnmarshalException(ne);
        else
            return new UnmarshalException(e);
    }

    public Object getProperty(String name)
        throws PropertyException
    {
        if(name.equals(com/sun/xml/bind/IDResolver.getName()))
            return idResolver;
        else
            return super.getProperty(name);
    }

    public void setProperty(String name, Object value)
        throws PropertyException
    {
        if(name.equals("com.sun.xml.bind.ObjectFactory"))
        {
            coordinator.setFactories(value);
            return;
        }
        if(name.equals(com/sun/xml/bind/IDResolver.getName()))
        {
            idResolver = (IDResolver)value;
            return;
        }
        if(name.equals(com/sun/xml/bind/api/ClassResolver.getName()))
        {
            coordinator.classResolver = (ClassResolver)value;
            return;
        }
        if(name.equals(java/lang/ClassLoader.getName()))
        {
            coordinator.classLoader = (ClassLoader)value;
            return;
        } else
        {
            super.setProperty(name, value);
            return;
        }
    }

    public void setSchema(Schema schema)
    {
        this.schema = schema;
    }

    public Schema getSchema()
    {
        return schema;
    }

    public AttachmentUnmarshaller getAttachmentUnmarshaller()
    {
        return attachmentUnmarshaller;
    }

    public void setAttachmentUnmarshaller(AttachmentUnmarshaller au)
    {
        attachmentUnmarshaller = au;
    }

    /**
     * @deprecated Method isValidating is deprecated
     */

    public boolean isValidating()
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method setValidating is deprecated
     */

    public void setValidating(boolean validating)
    {
        throw new UnsupportedOperationException();
    }

    public void setAdapter(Class type, XmlAdapter adapter)
    {
        if(type == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            coordinator.putAdapter(type, adapter);
            return;
        }
    }

    public XmlAdapter getAdapter(Class type)
    {
        if(type == null)
            throw new IllegalArgumentException();
        if(coordinator.containsAdapter(type))
            return coordinator.getAdapter(type);
        else
            return null;
    }

    public UnmarshalException createUnmarshalException(SAXException e)
    {
        return super.createUnmarshalException(e);
    }

    public boolean handleEvent(ValidationEvent event)
    {
        return event.getSeverity() != 2;
    }

    private static InputSource streamSourceToInputSource(StreamSource ss)
    {
        InputSource is = new InputSource();
        is.setSystemId(ss.getSystemId());
        is.setByteStream(ss.getInputStream());
        is.setCharacterStream(ss.getReader());
        return is;
    }

    public JaxBeanInfo getBeanInfo(Class clazz)
        throws JAXBException
    {
        return context.getBeanInfo(clazz, true);
    }

    public javax.xml.bind.Unmarshaller.Listener getListener()
    {
        return externalListener;
    }

    public void setListener(javax.xml.bind.Unmarshaller.Listener listener)
    {
        externalListener = listener;
    }

    public UnmarshallingContext getContext()
    {
        return coordinator;
    }

    protected void finalize()
        throws Throwable
    {
        ClassFactory.cleanCache();
        super.finalize();
        break MISSING_BLOCK_LABEL_17;
        Exception exception;
        exception;
        super.finalize();
        throw exception;
    }

    public void close()
        throws IOException
    {
        ClassFactory.cleanCache();
    }

    protected final JAXBContextImpl context;
    private Schema schema;
    public final UnmarshallingContext coordinator;
    private javax.xml.bind.Unmarshaller.Listener externalListener;
    private AttachmentUnmarshaller attachmentUnmarshaller;
    private IDResolver idResolver;
    private XMLReader reader;
    private static final DefaultHandler dummyHandler = new DefaultHandler();
    public static final String FACTORY = "com.sun.xml.bind.ObjectFactory";

}
