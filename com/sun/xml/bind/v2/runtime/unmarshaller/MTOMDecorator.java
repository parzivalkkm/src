// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MTOMDecorator.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.WellKnownNamespace;
import javax.activation.DataHandler;
import javax.xml.bind.ValidationEventHandler;
import javax.xml.bind.attachment.AttachmentUnmarshaller;
import javax.xml.namespace.NamespaceContext;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Base64Data, XmlVisitor, TagName, UnmarshallerImpl, 
//            LocatorEx, UnmarshallingContext

final class MTOMDecorator
    implements XmlVisitor
{

    public MTOMDecorator(UnmarshallerImpl parent, XmlVisitor next, AttachmentUnmarshaller au)
    {
        this.parent = parent;
        this.next = next;
        this.au = au;
    }

    public void startDocument(LocatorEx loc, NamespaceContext nsContext)
        throws SAXException
    {
        next.startDocument(loc, nsContext);
    }

    public void endDocument()
        throws SAXException
    {
        next.endDocument();
    }

    public void startElement(TagName tagName)
        throws SAXException
    {
        if(tagName.local.equals("Include") && tagName.uri.equals("http://www.w3.org/2004/08/xop/include"))
        {
            String href = tagName.atts.getValue("href");
            DataHandler attachment = au.getAttachmentAsDataHandler(href);
            if(attachment == null)
                parent.getEventHandler().handleEvent(null);
            base64data.set(attachment);
            next.text(base64data);
            inXopInclude = true;
            followXop = true;
        } else
        {
            next.startElement(tagName);
        }
    }

    public void endElement(TagName tagName)
        throws SAXException
    {
        if(inXopInclude)
        {
            inXopInclude = false;
            followXop = true;
            return;
        } else
        {
            next.endElement(tagName);
            return;
        }
    }

    public void startPrefixMapping(String prefix, String nsUri)
        throws SAXException
    {
        next.startPrefixMapping(prefix, nsUri);
    }

    public void endPrefixMapping(String prefix)
        throws SAXException
    {
        next.endPrefixMapping(prefix);
    }

    public void text(CharSequence pcdata)
        throws SAXException
    {
        if(!followXop)
            next.text(pcdata);
        else
            followXop = false;
    }

    public UnmarshallingContext getContext()
    {
        return next.getContext();
    }

    public XmlVisitor.TextPredictor getPredictor()
    {
        return next.getPredictor();
    }

    private final XmlVisitor next;
    private final AttachmentUnmarshaller au;
    private UnmarshallerImpl parent;
    private final Base64Data base64data = new Base64Data();
    private boolean inXopInclude;
    private boolean followXop;
}
