// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMarshallerImpl.java

package javax.xml.bind.helpers;

import java.io.*;
import javax.xml.bind.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.stream.XMLEventWriter;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamResult;
import javax.xml.validation.Schema;
import org.w3c.dom.Node;
import org.xml.sax.ContentHandler;

// Referenced classes of package javax.xml.bind.helpers:
//            DefaultValidationEventHandler, Messages

public abstract class AbstractMarshallerImpl
    implements Marshaller
{

    public AbstractMarshallerImpl()
    {
        eventHandler = new DefaultValidationEventHandler();
        encoding = "UTF-8";
        schemaLocation = null;
        noNSSchemaLocation = null;
        formattedOutput = false;
        fragment = false;
    }

    public final void marshal(Object obj, OutputStream os)
        throws JAXBException
    {
        checkNotNull(obj, "obj", os, "os");
        marshal(obj, ((javax.xml.transform.Result) (new StreamResult(os))));
    }

    public void marshal(Object jaxbElement, File output)
        throws JAXBException
    {
        checkNotNull(jaxbElement, "jaxbElement", output, "output");
        OutputStream os = new BufferedOutputStream(new FileOutputStream(output));
        marshal(jaxbElement, ((javax.xml.transform.Result) (new StreamResult(os))));
        os.close();
        break MISSING_BLOCK_LABEL_68;
        Exception exception;
        exception;
        os.close();
        throw exception;
        IOException e;
        e;
        throw new JAXBException(e);
    }

    public final void marshal(Object obj, Writer w)
        throws JAXBException
    {
        checkNotNull(obj, "obj", w, "writer");
        marshal(obj, ((javax.xml.transform.Result) (new StreamResult(w))));
    }

    public final void marshal(Object obj, ContentHandler handler)
        throws JAXBException
    {
        checkNotNull(obj, "obj", handler, "handler");
        marshal(obj, ((javax.xml.transform.Result) (new SAXResult(handler))));
    }

    public final void marshal(Object obj, Node node)
        throws JAXBException
    {
        checkNotNull(obj, "obj", node, "node");
        marshal(obj, ((javax.xml.transform.Result) (new DOMResult(node))));
    }

    public Node getNode(Object obj)
        throws JAXBException
    {
        checkNotNull(obj, "obj", Boolean.TRUE, "foo");
        throw new UnsupportedOperationException();
    }

    protected String getEncoding()
    {
        return encoding;
    }

    protected void setEncoding(String encoding)
    {
        this.encoding = encoding;
    }

    protected String getSchemaLocation()
    {
        return schemaLocation;
    }

    protected void setSchemaLocation(String location)
    {
        schemaLocation = location;
    }

    protected String getNoNSSchemaLocation()
    {
        return noNSSchemaLocation;
    }

    protected void setNoNSSchemaLocation(String location)
    {
        noNSSchemaLocation = location;
    }

    protected boolean isFormattedOutput()
    {
        return formattedOutput;
    }

    protected void setFormattedOutput(boolean v)
    {
        formattedOutput = v;
    }

    protected boolean isFragment()
    {
        return fragment;
    }

    protected void setFragment(boolean v)
    {
        fragment = v;
    }

    protected String getJavaEncoding(String encoding)
        throws UnsupportedEncodingException
    {
        int i;
        try
        {
            "1".getBytes(encoding);
            return encoding;
        }
        catch(UnsupportedEncodingException e)
        {
            i = 0;
        }
        for(; i < aliases.length; i += 2)
            if(encoding.equals(aliases[i]))
            {
                "1".getBytes(aliases[i + 1]);
                return aliases[i + 1];
            }

        throw new UnsupportedEncodingException(encoding);
    }

    public void setProperty(String name, Object value)
        throws PropertyException
    {
        if(name == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "name"));
        if("jaxb.encoding".equals(name))
        {
            checkString(name, value);
            setEncoding((String)value);
            return;
        }
        if("jaxb.formatted.output".equals(name))
        {
            checkBoolean(name, value);
            setFormattedOutput(((Boolean)value).booleanValue());
            return;
        }
        if("jaxb.noNamespaceSchemaLocation".equals(name))
        {
            checkString(name, value);
            setNoNSSchemaLocation((String)value);
            return;
        }
        if("jaxb.schemaLocation".equals(name))
        {
            checkString(name, value);
            setSchemaLocation((String)value);
            return;
        }
        if("jaxb.fragment".equals(name))
        {
            checkBoolean(name, value);
            setFragment(((Boolean)value).booleanValue());
            return;
        } else
        {
            throw new PropertyException(name, value);
        }
    }

    public Object getProperty(String name)
        throws PropertyException
    {
        if(name == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "name"));
        if("jaxb.encoding".equals(name))
            return getEncoding();
        if("jaxb.formatted.output".equals(name))
            return isFormattedOutput() ? Boolean.TRUE : Boolean.FALSE;
        if("jaxb.noNamespaceSchemaLocation".equals(name))
            return getNoNSSchemaLocation();
        if("jaxb.schemaLocation".equals(name))
            return getSchemaLocation();
        if("jaxb.fragment".equals(name))
            return isFragment() ? Boolean.TRUE : Boolean.FALSE;
        else
            throw new PropertyException(name);
    }

    public ValidationEventHandler getEventHandler()
        throws JAXBException
    {
        return eventHandler;
    }

    public void setEventHandler(ValidationEventHandler handler)
        throws JAXBException
    {
        if(handler == null)
            eventHandler = new DefaultValidationEventHandler();
        else
            eventHandler = handler;
    }

    private void checkBoolean(String name, Object value)
        throws PropertyException
    {
        if(!(value instanceof Boolean))
            throw new PropertyException(Messages.format("AbstractMarshallerImpl.MustBeBoolean", name));
        else
            return;
    }

    private void checkString(String name, Object value)
        throws PropertyException
    {
        if(!(value instanceof String))
            throw new PropertyException(Messages.format("AbstractMarshallerImpl.MustBeString", name));
        else
            return;
    }

    private void checkNotNull(Object o1, String o1Name, Object o2, String o2Name)
    {
        if(o1 == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", o1Name));
        if(o2 == null)
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", o2Name));
        else
            return;
    }

    public void marshal(Object obj, XMLEventWriter writer)
        throws JAXBException
    {
        throw new UnsupportedOperationException();
    }

    public void marshal(Object obj, XMLStreamWriter writer)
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

    public void setAttachmentMarshaller(AttachmentMarshaller am)
    {
        throw new UnsupportedOperationException();
    }

    public AttachmentMarshaller getAttachmentMarshaller()
    {
        throw new UnsupportedOperationException();
    }

    public void setListener(javax.xml.bind.Marshaller.Listener listener)
    {
        throw new UnsupportedOperationException();
    }

    public javax.xml.bind.Marshaller.Listener getListener()
    {
        throw new UnsupportedOperationException();
    }

    private ValidationEventHandler eventHandler;
    private String encoding;
    private String schemaLocation;
    private String noNSSchemaLocation;
    private boolean formattedOutput;
    private boolean fragment;
    static String aliases[] = {
        "UTF-8", "UTF8", "UTF-16", "Unicode", "UTF-16BE", "UnicodeBigUnmarked", "UTF-16LE", "UnicodeLittleUnmarked", "US-ASCII", "ASCII", 
        "TIS-620", "TIS620", "ISO-10646-UCS-2", "Unicode", "EBCDIC-CP-US", "cp037", "EBCDIC-CP-CA", "cp037", "EBCDIC-CP-NL", "cp037", 
        "EBCDIC-CP-WT", "cp037", "EBCDIC-CP-DK", "cp277", "EBCDIC-CP-NO", "cp277", "EBCDIC-CP-FI", "cp278", "EBCDIC-CP-SE", "cp278", 
        "EBCDIC-CP-IT", "cp280", "EBCDIC-CP-ES", "cp284", "EBCDIC-CP-GB", "cp285", "EBCDIC-CP-FR", "cp297", "EBCDIC-CP-AR1", "cp420", 
        "EBCDIC-CP-HE", "cp424", "EBCDIC-CP-BE", "cp500", "EBCDIC-CP-CH", "cp500", "EBCDIC-CP-ROECE", "cp870", "EBCDIC-CP-YU", "cp870", 
        "EBCDIC-CP-IS", "cp871", "EBCDIC-CP-AR2", "cp918"
    };

}
