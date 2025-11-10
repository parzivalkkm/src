// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLStreamReaderToXMLStreamWriter.java

package org.jvnet.staxex.util;

import java.io.IOException;
import javax.xml.XMLConstants;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.stream.*;
import org.jvnet.staxex.*;

// Referenced classes of package org.jvnet.staxex.util:
//            MtomStreamWriter

public class XMLStreamReaderToXMLStreamWriter
{
    public static class Breakpoint
    {

        public XMLStreamReader reader()
        {
            return reader;
        }

        public XMLStreamWriter writer()
        {
            return writer;
        }

        public boolean proceedBeforeStartElement()
        {
            return true;
        }

        public boolean proceedAfterStartElement()
        {
            return true;
        }

        protected XMLStreamReader reader;
        protected XMLStreamWriter writer;

        public Breakpoint(XMLStreamReader r, XMLStreamWriter w)
        {
            reader = r;
            writer = w;
        }
    }


    public XMLStreamReaderToXMLStreamWriter()
    {
        optimizeBase64Data = false;
    }

    public void bridge(XMLStreamReader in, XMLStreamWriter out)
        throws XMLStreamException
    {
        bridge(in, out, null);
    }

    public void bridge(Breakpoint breakPoint)
        throws XMLStreamException
    {
        bridge(breakPoint.reader(), breakPoint.writer(), breakPoint);
    }

    private void bridge(XMLStreamReader in, XMLStreamWriter out, Breakpoint breakPoint)
        throws XMLStreamException
    {
        if(!$assertionsDisabled && (in == null || out == null))
            throw new AssertionError();
        this.in = in;
        this.out = out;
        optimizeBase64Data = in instanceof XMLStreamReaderEx;
        if((out instanceof XMLStreamWriterEx) && (out instanceof MtomStreamWriter))
            mtomAttachmentMarshaller = ((MtomStreamWriter)out).getAttachmentMarshaller();
        int depth = 0;
        buf = new char[4096];
        int event = getEventType();
        if(event != 1)
            throw new IllegalStateException((new StringBuilder()).append("The current event is not START_ELEMENT\n but ").append(event).toString());
        do
        {
            switch(event)
            {
            case 1: // '\001'
                if(breakPoint != null && !breakPoint.proceedBeforeStartElement())
                    return;
                depth++;
                handleStartElement();
                if(breakPoint != null && !breakPoint.proceedAfterStartElement())
                    return;
                break;

            case 2: // '\002'
                handleEndElement();
                if(--depth == 0)
                    return;
                break;

            case 4: // '\004'
                handleCharacters();
                break;

            case 9: // '\t'
                handleEntityReference();
                break;

            case 3: // '\003'
                handlePI();
                break;

            case 5: // '\005'
                handleComment();
                break;

            case 11: // '\013'
                handleDTD();
                break;

            case 12: // '\f'
                handleCDATA();
                break;

            case 6: // '\006'
                handleSpace();
                break;

            case 8: // '\b'
                throw new XMLStreamException((new StringBuilder()).append("Malformed XML at depth=").append(depth).append(", Reached EOF. Event=").append(event).toString());

            case 7: // '\007'
            case 10: // '\n'
            default:
                throw new XMLStreamException((new StringBuilder()).append("Cannot process event: ").append(event).toString());
            }
            event = getNextEvent();
        } while(depth != 0);
    }

    protected void handlePI()
        throws XMLStreamException
    {
        out.writeProcessingInstruction(in.getPITarget(), in.getPIData());
    }

    protected void handleCharacters()
        throws XMLStreamException
    {
        CharSequence c = null;
        if(optimizeBase64Data)
            c = ((XMLStreamReaderEx)in).getPCDATA();
        if(c != null && (c instanceof Base64Data))
        {
            if(mtomAttachmentMarshaller != null)
            {
                Base64Data b64d = (Base64Data)c;
                ((XMLStreamWriterEx)out).writeBinary(b64d.getDataHandler());
            } else
            {
                try
                {
                    ((Base64Data)c).writeTo(out);
                }
                catch(IOException e)
                {
                    throw new XMLStreamException(e);
                }
            }
        } else
        {
            int start = 0;
            for(int read = buf.length; read == buf.length;)
            {
                read = in.getTextCharacters(start, buf, 0, buf.length);
                out.writeCharacters(buf, 0, read);
                start += buf.length;
            }

        }
    }

    protected void handleEndElement()
        throws XMLStreamException
    {
        out.writeEndElement();
    }

    protected void handleStartElement()
        throws XMLStreamException
    {
        String nsUri = in.getNamespaceURI();
        if(nsUri == null)
            out.writeStartElement(in.getLocalName());
        else
            out.writeStartElement(fixNull(in.getPrefix()), in.getLocalName(), nsUri);
        int nsCount = in.getNamespaceCount();
        for(int i = 0; i < nsCount; i++)
            out.writeNamespace(fixNull(in.getNamespacePrefix(i)), fixNull(in.getNamespaceURI(i)));

        int attCount = in.getAttributeCount();
        for(int i = 0; i < attCount; i++)
            handleAttribute(i);

    }

    protected void handleAttribute(int i)
        throws XMLStreamException
    {
        String nsUri = in.getAttributeNamespace(i);
        String prefix = in.getAttributePrefix(i);
        if(fixNull(nsUri).equals("http://www.w3.org/2000/xmlns/"))
            return;
        if(nsUri == null || prefix == null || prefix.equals(""))
            out.writeAttribute(in.getAttributeLocalName(i), in.getAttributeValue(i));
        else
            out.writeAttribute(prefix, nsUri, in.getAttributeLocalName(i), in.getAttributeValue(i));
    }

    protected void handleDTD()
        throws XMLStreamException
    {
        out.writeDTD(in.getText());
    }

    protected void handleComment()
        throws XMLStreamException
    {
        out.writeComment(in.getText());
    }

    protected void handleEntityReference()
        throws XMLStreamException
    {
        out.writeEntityRef(in.getText());
    }

    protected void handleSpace()
        throws XMLStreamException
    {
        handleCharacters();
    }

    protected void handleCDATA()
        throws XMLStreamException
    {
        out.writeCData(in.getText());
    }

    private static String fixNull(String s)
    {
        if(s == null)
            return "";
        else
            return s;
    }

    private int getEventType()
        throws XMLStreamException
    {
        int event = in.getEventType();
        if(event == 7)
            do
            {
                if(in.isStartElement())
                    break;
                event = in.next();
                if(event == 5)
                    handleComment();
            } while(true);
        return event;
    }

    private int getNextEvent()
        throws XMLStreamException
    {
        in.next();
        return getEventType();
    }

    private static final int BUF_SIZE = 4096;
    protected XMLStreamReader in;
    protected XMLStreamWriter out;
    private char buf[];
    boolean optimizeBase64Data;
    AttachmentMarshaller mtomAttachmentMarshaller;
    static final boolean $assertionsDisabled = !org/jvnet/staxex/util/XMLStreamReaderToXMLStreamWriter.desiredAssertionStatus();

}
