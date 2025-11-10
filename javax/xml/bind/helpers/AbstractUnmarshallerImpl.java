// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnmarshallerImpl.java

package javax.xml.bind.helpers;

import java.io.*;
import java.net.URL;
import javax.xml.bind.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.attachment.AttachmentUnmarshaller;
import javax.xml.parsers.*;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import org.w3c.dom.Node;
import org.xml.sax.*;

// Referenced classes of package javax.xml.bind.helpers:
//            DefaultValidationEventHandler, Messages

public abstract class AbstractUnmarshallerImpl
    implements Unmarshaller
{

    public AbstractUnmarshallerImpl()
    {
        eventHandler = new DefaultValidationEventHandler();
        validating = false;
        reader = null;
    }

    protected XMLReader getXMLReader()
        throws JAXBException
    {
        if(reader == null)
            try
            {
                SAXParserFactory parserFactory = SAXParserFactory.newInstance();
                parserFactory.setNamespaceAware(true);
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

    public Object unmarshal(Source source)
        throws JAXBException
    {
        if(source == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "source"));
        if(source instanceof SAXSource)
            return unmarshal((SAXSource)source);
        if(source instanceof StreamSource)
            return unmarshal(streamSourceToInputSource((StreamSource)source));
        if(source instanceof DOMSource)
            return unmarshal(((DOMSource)source).getNode());
        else
            throw new IllegalArgumentException();
    }

    private Object unmarshal(SAXSource source)
        throws JAXBException
    {
        XMLReader r = source.getXMLReader();
        if(r == null)
            r = getXMLReader();
        return unmarshal(r, source.getInputSource());
    }

    protected abstract Object unmarshal(XMLReader xmlreader, InputSource inputsource)
        throws JAXBException;

    public final Object unmarshal(InputSource source)
        throws JAXBException
    {
        if(source == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "source"));
        else
            return unmarshal(getXMLReader(), source);
    }

    private Object unmarshal(String url)
        throws JAXBException
    {
        return unmarshal(new InputSource(url));
    }

    public final Object unmarshal(URL url)
        throws JAXBException
    {
        if(url == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "url"));
        else
            return unmarshal(url.toExternalForm());
    }

    public final Object unmarshal(File f)
        throws JAXBException
    {
        if(f == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "file"));
        try
        {
            return unmarshal(((InputStream) (new BufferedInputStream(new FileInputStream(f)))));
        }
        catch(FileNotFoundException e)
        {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public final Object unmarshal(InputStream is)
        throws JAXBException
    {
        if(is == null)
        {
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "is"));
        } else
        {
            InputSource isrc = new InputSource(is);
            return unmarshal(isrc);
        }
    }

    public final Object unmarshal(Reader reader)
        throws JAXBException
    {
        if(reader == null)
        {
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "reader"));
        } else
        {
            InputSource isrc = new InputSource(reader);
            return unmarshal(isrc);
        }
    }

    private static InputSource streamSourceToInputSource(StreamSource ss)
    {
        InputSource is = new InputSource();
        is.setSystemId(ss.getSystemId());
        is.setByteStream(ss.getInputStream());
        is.setCharacterStream(ss.getReader());
        return is;
    }

    public boolean isValidating()
        throws JAXBException
    {
        return validating;
    }

    public void setEventHandler(ValidationEventHandler handler)
        throws JAXBException
    {
        if(handler == null)
            eventHandler = new DefaultValidationEventHandler();
        else
            eventHandler = handler;
    }

    public void setValidating(boolean validating)
        throws JAXBException
    {
        this.validating = validating;
    }

    public ValidationEventHandler getEventHandler()
        throws JAXBException
    {
        return eventHandler;
    }

    protected UnmarshalException createUnmarshalException(SAXException e)
    {
        Exception nested = e.getException();
        if(nested instanceof UnmarshalException)
            return (UnmarshalException)nested;
        if(nested instanceof RuntimeException)
            throw (RuntimeException)nested;
        if(nested != null)
            return new UnmarshalException(nested);
        else
            return new UnmarshalException(e);
    }

    public void setProperty(String name, Object value)
        throws PropertyException
    {
        if(name == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "name"));
        else
            throw new PropertyException(name, value);
    }

    public Object getProperty(String name)
        throws PropertyException
    {
        if(name == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "name"));
        else
            throw new PropertyException(name);
    }

    public Object unmarshal(XMLEventReader reader)
        throws JAXBException
    {
        throw new UnsupportedOperationException();
    }

    public Object unmarshal(XMLStreamReader reader)
        throws JAXBException
    {
        throw new UnsupportedOperationException();
    }

    public JAXBElement unmarshal(Node node, Class expectedType)
        throws JAXBException
    {
        throw new UnsupportedOperationException();
    }

    public JAXBElement unmarshal(Source source, Class expectedType)
        throws JAXBException
    {
        throw new UnsupportedOperationException();
    }

    public JAXBElement unmarshal(XMLStreamReader reader, Class expectedType)
        throws JAXBException
    {
        throw new UnsupportedOperationException();
    }

    public JAXBElement unmarshal(XMLEventReader reader, Class expectedType)
        throws JAXBException
    {
        throw new UnsupportedOperationException();
    }

    public void setSchema(Schema schema)
    {
        throw new UnsupportedOperationException();
    }

    public Schema getSchema()
    {
        throw new UnsupportedOperationException();
    }

    public void setAdapter(XmlAdapter adapter)
    {
        if(adapter == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            setAdapter(adapter.getClass(), adapter);
            return;
        }
    }

    public void setAdapter(Class type, XmlAdapter adapter)
    {
        throw new UnsupportedOperationException();
    }

    public XmlAdapter getAdapter(Class type)
    {
        throw new UnsupportedOperationException();
    }

    public void setAttachmentUnmarshaller(AttachmentUnmarshaller au)
    {
        throw new UnsupportedOperationException();
    }

    public AttachmentUnmarshaller getAttachmentUnmarshaller()
    {
        throw new UnsupportedOperationException();
    }

    public void setListener(javax.xml.bind.Unmarshaller.Listener listener)
    {
        throw new UnsupportedOperationException();
    }

    public javax.xml.bind.Unmarshaller.Listener getListener()
    {
        throw new UnsupportedOperationException();
    }

    private ValidationEventHandler eventHandler;
    protected boolean validating;
    private XMLReader reader;
}
