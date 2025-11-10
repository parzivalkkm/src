// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unmarshaller.java

package javax.xml.bind;

import java.io.*;
import java.net.URL;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.attachment.AttachmentUnmarshaller;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.Source;
import javax.xml.validation.Schema;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

// Referenced classes of package javax.xml.bind:
//            JAXBException, PropertyException, JAXBElement, UnmarshallerHandler, 
//            ValidationEventHandler

public interface Unmarshaller
{
    public static abstract class Listener
    {

        public void beforeUnmarshal(Object obj, Object obj1)
        {
        }

        public void afterUnmarshal(Object obj, Object obj1)
        {
        }

        public Listener()
        {
        }
    }


    public abstract Object unmarshal(File file)
        throws JAXBException;

    public abstract Object unmarshal(InputStream inputstream)
        throws JAXBException;

    public abstract Object unmarshal(Reader reader)
        throws JAXBException;

    public abstract Object unmarshal(URL url)
        throws JAXBException;

    public abstract Object unmarshal(InputSource inputsource)
        throws JAXBException;

    public abstract Object unmarshal(Node node)
        throws JAXBException;

    public abstract JAXBElement unmarshal(Node node, Class class1)
        throws JAXBException;

    public abstract Object unmarshal(Source source)
        throws JAXBException;

    public abstract JAXBElement unmarshal(Source source, Class class1)
        throws JAXBException;

    public abstract Object unmarshal(XMLStreamReader xmlstreamreader)
        throws JAXBException;

    public abstract JAXBElement unmarshal(XMLStreamReader xmlstreamreader, Class class1)
        throws JAXBException;

    public abstract Object unmarshal(XMLEventReader xmleventreader)
        throws JAXBException;

    public abstract JAXBElement unmarshal(XMLEventReader xmleventreader, Class class1)
        throws JAXBException;

    public abstract UnmarshallerHandler getUnmarshallerHandler();

    /**
     * @deprecated Method setValidating is deprecated
     */

    public abstract void setValidating(boolean flag)
        throws JAXBException;

    /**
     * @deprecated Method isValidating is deprecated
     */

    public abstract boolean isValidating()
        throws JAXBException;

    public abstract void setEventHandler(ValidationEventHandler validationeventhandler)
        throws JAXBException;

    public abstract ValidationEventHandler getEventHandler()
        throws JAXBException;

    public abstract void setProperty(String s, Object obj)
        throws PropertyException;

    public abstract Object getProperty(String s)
        throws PropertyException;

    public abstract void setSchema(Schema schema);

    public abstract Schema getSchema();

    public abstract void setAdapter(XmlAdapter xmladapter);

    public abstract void setAdapter(Class class1, XmlAdapter xmladapter);

    public abstract XmlAdapter getAdapter(Class class1);

    public abstract void setAttachmentUnmarshaller(AttachmentUnmarshaller attachmentunmarshaller);

    public abstract AttachmentUnmarshaller getAttachmentUnmarshaller();

    public abstract void setListener(Listener listener);

    public abstract Listener getListener();
}
