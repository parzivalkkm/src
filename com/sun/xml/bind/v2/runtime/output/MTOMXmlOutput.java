// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MTOMXmlOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import com.sun.xml.bind.v2.runtime.unmarshaller.Base64Data;
import java.io.IOException;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XmlOutputAbstractImpl, XmlOutput, NamespaceContextImpl, Pcdata

public final class MTOMXmlOutput extends XmlOutputAbstractImpl
{

    public MTOMXmlOutput(XmlOutput next)
    {
        this.next = next;
    }

    public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
        throws IOException, SAXException, XMLStreamException
    {
        super.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
        next.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        next.endDocument(fragment);
        super.endDocument(fragment);
    }

    public void beginStartTag(Name name)
        throws IOException, XMLStreamException
    {
        next.beginStartTag(name);
        nsUri = name.nsUri;
        localName = name.localName;
    }

    public void beginStartTag(int prefix, String localName)
        throws IOException, XMLStreamException
    {
        next.beginStartTag(prefix, localName);
        nsUri = nsContext.getNamespaceURI(prefix);
        this.localName = localName;
    }

    public void attribute(Name name, String value)
        throws IOException, XMLStreamException
    {
        next.attribute(name, value);
    }

    public void attribute(int prefix, String localName, String value)
        throws IOException, XMLStreamException
    {
        next.attribute(prefix, localName, value);
    }

    public void endStartTag()
        throws IOException, SAXException
    {
        next.endStartTag();
    }

    public void endTag(Name name)
        throws IOException, SAXException, XMLStreamException
    {
        next.endTag(name);
    }

    public void endTag(int prefix, String localName)
        throws IOException, SAXException, XMLStreamException
    {
        next.endTag(prefix, localName);
    }

    public void text(String value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        next.text(value, needsSeparatingWhitespace);
    }

    public void text(Pcdata value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        if((value instanceof Base64Data) && !serializer.getInlineBinaryFlag())
        {
            Base64Data b64d = (Base64Data)value;
            String cid;
            if(b64d.hasData())
                cid = serializer.attachmentMarshaller.addMtomAttachment(b64d.get(), 0, b64d.getDataLen(), b64d.getMimeType(), nsUri, localName);
            else
                cid = serializer.attachmentMarshaller.addMtomAttachment(b64d.getDataHandler(), nsUri, localName);
            if(cid != null)
            {
                nsContext.getCurrent().push();
                int prefix = nsContext.declareNsUri("http://www.w3.org/2004/08/xop/include", "xop", false);
                beginStartTag(prefix, "Include");
                attribute(-1, "href", cid);
                endStartTag();
                endTag(prefix, "Include");
                nsContext.getCurrent().pop();
                return;
            }
        }
        next.text(value, needsSeparatingWhitespace);
    }

    private final XmlOutput next;
    private String nsUri;
    private String localName;
}
