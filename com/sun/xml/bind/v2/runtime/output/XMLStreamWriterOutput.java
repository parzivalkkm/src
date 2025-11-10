// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLStreamWriterOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.marshaller.CharacterEscapeHandler;
import com.sun.xml.bind.marshaller.NoEscapeHandler;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Constructor;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XmlOutputAbstractImpl, XmlOutput, NamespaceContextImpl, Pcdata

public class XMLStreamWriterOutput extends XmlOutputAbstractImpl
{
    private static final class XmlStreamOutWriterAdapter extends Writer
    {

        public void write(char cbuf[], int off, int len)
            throws IOException
        {
            try
            {
                writer.writeCharacters(cbuf, off, len);
            }
            catch(XMLStreamException e)
            {
                throw new IOException("Error writing XML stream", e);
            }
        }

        public void writeEntityRef(String entityReference)
            throws XMLStreamException
        {
            writer.writeEntityRef(entityReference);
        }

        public void flush()
            throws IOException
        {
            try
            {
                writer.flush();
            }
            catch(XMLStreamException e)
            {
                throw new IOException("Error flushing XML stream", e);
            }
        }

        public void close()
            throws IOException
        {
            try
            {
                writer.close();
            }
            catch(XMLStreamException e)
            {
                throw new IOException("Error closing XML stream", e);
            }
        }

        private final XMLStreamWriter writer;

        private XmlStreamOutWriterAdapter(XMLStreamWriter writer)
        {
            this.writer = writer;
        }

    }


    public static XmlOutput create(XMLStreamWriter out, JAXBContextImpl context, CharacterEscapeHandler escapeHandler)
    {
        Class writerClass = out.getClass();
        if(writerClass == FI_STAX_WRITER_CLASS)
            try
            {
                return (XmlOutput)FI_OUTPUT_CTOR.newInstance(new Object[] {
                    out, context
                });
            }
            catch(Exception exception) { }
        if(STAXEX_WRITER_CLASS != null && STAXEX_WRITER_CLASS.isAssignableFrom(writerClass))
            try
            {
                return (XmlOutput)STAXEX_OUTPUT_CTOR.newInstance(new Object[] {
                    out
                });
            }
            catch(Exception exception1) { }
        CharacterEscapeHandler xmlStreamEscapeHandler = ((CharacterEscapeHandler) (escapeHandler == null ? ((CharacterEscapeHandler) (NoEscapeHandler.theInstance)) : escapeHandler));
        return new XMLStreamWriterOutput(out, xmlStreamEscapeHandler);
    }

    protected XMLStreamWriterOutput(XMLStreamWriter out, CharacterEscapeHandler escapeHandler)
    {
        this.out = out;
        this.escapeHandler = escapeHandler;
        writerWrapper = new XmlStreamOutWriterAdapter(out);
    }

    public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
        throws IOException, SAXException, XMLStreamException
    {
        super.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
        if(!fragment)
            out.writeStartDocument();
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        if(!fragment)
        {
            out.writeEndDocument();
            out.flush();
        }
        super.endDocument(fragment);
    }

    public void beginStartTag(int prefix, String localName)
        throws IOException, XMLStreamException
    {
        out.writeStartElement(nsContext.getPrefix(prefix), localName, nsContext.getNamespaceURI(prefix));
        NamespaceContextImpl.Element nse = nsContext.getCurrent();
        if(nse.count() > 0)
        {
            for(int i = nse.count() - 1; i >= 0; i--)
            {
                String uri = nse.getNsUri(i);
                if(uri.length() != 0 || nse.getBase() != 1)
                    out.writeNamespace(nse.getPrefix(i), uri);
            }

        }
    }

    public void attribute(int prefix, String localName, String value)
        throws IOException, XMLStreamException
    {
        if(prefix == -1)
            out.writeAttribute(localName, value);
        else
            out.writeAttribute(nsContext.getPrefix(prefix), nsContext.getNamespaceURI(prefix), localName, value);
    }

    public void endStartTag()
        throws IOException, SAXException
    {
    }

    public void endTag(int prefix, String localName)
        throws IOException, SAXException, XMLStreamException
    {
        out.writeEndElement();
    }

    public void text(String value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        if(needsSeparatingWhitespace)
            out.writeCharacters(" ");
        escapeHandler.escape(value.toCharArray(), 0, value.length(), false, writerWrapper);
    }

    public void text(Pcdata value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        if(needsSeparatingWhitespace)
            out.writeCharacters(" ");
        int len = value.length();
        if(len < buf.length)
        {
            value.writeTo(buf, 0);
            out.writeCharacters(buf, 0, len);
        } else
        {
            out.writeCharacters(value.toString());
        }
    }

    private static Class initFIStAXWriterClass()
    {
        try
        {
            Class llfisw = Class.forName("org.jvnet.fastinfoset.stax.LowLevelFastInfosetStreamWriter");
            Class sds = Class.forName("com.sun.xml.fastinfoset.stax.StAXDocumentSerializer");
            if(llfisw.isAssignableFrom(sds))
                return sds;
        }
        catch(Throwable e)
        {
            return null;
        }
        return null;
    }

    private static Constructor initFastInfosetOutputClass()
    {
        Class c;
        try
        {
            if(FI_STAX_WRITER_CLASS == null)
                return null;
        }
        catch(Throwable e)
        {
            return null;
        }
        c = Class.forName("com.sun.xml.bind.v2.runtime.output.FastInfosetStreamWriterOutput");
        return c.getConstructor(new Class[] {
            FI_STAX_WRITER_CLASS, com/sun/xml/bind/v2/runtime/JAXBContextImpl
        });
    }

    private static Class initStAXExWriterClass()
    {
        try
        {
            return Class.forName("org.jvnet.staxex.XMLStreamWriterEx");
        }
        catch(Throwable e)
        {
            return null;
        }
    }

    private static Constructor initStAXExOutputClass()
    {
        try
        {
            Class c = Class.forName("com.sun.xml.bind.v2.runtime.output.StAXExStreamWriterOutput");
            return c.getConstructor(new Class[] {
                STAXEX_WRITER_CLASS
            });
        }
        catch(Throwable e)
        {
            return null;
        }
    }

    private final XMLStreamWriter out;
    private final CharacterEscapeHandler escapeHandler;
    private final XmlStreamOutWriterAdapter writerWrapper;
    protected final char buf[] = new char[256];
    private static final Class FI_STAX_WRITER_CLASS = initFIStAXWriterClass();
    private static final Constructor FI_OUTPUT_CTOR = initFastInfosetOutputClass();
    private static final Class STAXEX_WRITER_CLASS = initStAXExWriterClass();
    private static final Constructor STAXEX_OUTPUT_CTOR = initStAXExOutputClass();

}
