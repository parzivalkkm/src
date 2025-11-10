// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Marshaller.java

package javax.xml.bind;

import java.io.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.stream.XMLEventWriter;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.transform.Result;
import javax.xml.validation.Schema;
import org.w3c.dom.Node;
import org.xml.sax.ContentHandler;

// Referenced classes of package javax.xml.bind:
//            JAXBException, PropertyException, ValidationEventHandler

public interface Marshaller
{
    public static abstract class Listener
    {

        public void beforeMarshal(Object obj)
        {
        }

        public void afterMarshal(Object obj)
        {
        }

        public Listener()
        {
        }
    }


    public abstract void marshal(Object obj, Result result)
        throws JAXBException;

    public abstract void marshal(Object obj, OutputStream outputstream)
        throws JAXBException;

    public abstract void marshal(Object obj, File file)
        throws JAXBException;

    public abstract void marshal(Object obj, Writer writer)
        throws JAXBException;

    public abstract void marshal(Object obj, ContentHandler contenthandler)
        throws JAXBException;

    public abstract void marshal(Object obj, Node node)
        throws JAXBException;

    public abstract void marshal(Object obj, XMLStreamWriter xmlstreamwriter)
        throws JAXBException;

    public abstract void marshal(Object obj, XMLEventWriter xmleventwriter)
        throws JAXBException;

    public abstract Node getNode(Object obj)
        throws JAXBException;

    public abstract void setProperty(String s, Object obj)
        throws PropertyException;

    public abstract Object getProperty(String s)
        throws PropertyException;

    public abstract void setEventHandler(ValidationEventHandler validationeventhandler)
        throws JAXBException;

    public abstract ValidationEventHandler getEventHandler()
        throws JAXBException;

    public abstract void setAdapter(XmlAdapter xmladapter);

    public abstract void setAdapter(Class class1, XmlAdapter xmladapter);

    public abstract XmlAdapter getAdapter(Class class1);

    public abstract void setAttachmentMarshaller(AttachmentMarshaller attachmentmarshaller);

    public abstract AttachmentMarshaller getAttachmentMarshaller();

    public abstract void setSchema(Schema schema);

    public abstract Schema getSchema();

    public abstract void setListener(Listener listener);

    public abstract Listener getListener();

    public static final String JAXB_ENCODING = "jaxb.encoding";
    public static final String JAXB_FORMATTED_OUTPUT = "jaxb.formatted.output";
    public static final String JAXB_SCHEMA_LOCATION = "jaxb.schemaLocation";
    public static final String JAXB_NO_NAMESPACE_SCHEMA_LOCATION = "jaxb.noNamespaceSchemaLocation";
    public static final String JAXB_FRAGMENT = "jaxb.fragment";
}
