// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DOMScanner.java

package com.sun.xml.bind.unmarshaller;

import com.sun.xml.bind.v2.runtime.unmarshaller.LocatorEx;
import java.util.Enumeration;
import javax.xml.bind.ValidationEventLocator;
import javax.xml.bind.helpers.ValidationEventLocatorImpl;
import org.w3c.dom.*;
import org.xml.sax.*;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.NamespaceSupport;

// Referenced classes of package com.sun.xml.bind.unmarshaller:
//            InfosetScanner

public class DOMScanner
    implements LocatorEx, InfosetScanner
{

    public DOMScanner()
    {
        currentNode = null;
        receiver = null;
        locator = this;
    }

    public void setLocator(Locator loc)
    {
        locator = loc;
    }

    public void scan(Object node)
        throws SAXException
    {
        if(node instanceof Document)
            scan((Document)node);
        else
            scan((Element)node);
    }

    public void scan(Document doc)
        throws SAXException
    {
        scan(doc.getDocumentElement());
    }

    public void scan(Element e)
        throws SAXException
    {
        setCurrentLocation(e);
        receiver.setDocumentLocator(locator);
        receiver.startDocument();
        NamespaceSupport nss = new NamespaceSupport();
        buildNamespaceSupport(nss, e.getParentNode());
        String prefix;
        for(Enumeration en = nss.getPrefixes(); en.hasMoreElements(); receiver.startPrefixMapping(prefix, nss.getURI(prefix)))
            prefix = (String)en.nextElement();

        visit(e);
        String prefix;
        for(Enumeration en = nss.getPrefixes(); en.hasMoreElements(); receiver.endPrefixMapping(prefix))
            prefix = (String)en.nextElement();

        setCurrentLocation(e);
        receiver.endDocument();
    }

    /**
     * @deprecated Method parse is deprecated
     */

    public void parse(Element e, ContentHandler handler)
        throws SAXException
    {
        receiver = handler;
        setCurrentLocation(e);
        receiver.startDocument();
        receiver.setDocumentLocator(locator);
        visit(e);
        setCurrentLocation(e);
        receiver.endDocument();
    }

    /**
     * @deprecated Method parseWithContext is deprecated
     */

    public void parseWithContext(Element e, ContentHandler handler)
        throws SAXException
    {
        setContentHandler(handler);
        scan(e);
    }

    private void buildNamespaceSupport(NamespaceSupport nss, Node node)
    {
        if(node == null || node.getNodeType() != 1)
            return;
        buildNamespaceSupport(nss, node.getParentNode());
        nss.pushContext();
        NamedNodeMap atts = node.getAttributes();
        for(int i = 0; i < atts.getLength(); i++)
        {
            Attr a = (Attr)atts.item(i);
            if("xmlns".equals(a.getPrefix()))
            {
                nss.declarePrefix(a.getLocalName(), a.getValue());
                continue;
            }
            if("xmlns".equals(a.getName()))
                nss.declarePrefix("", a.getValue());
        }

    }

    public void visit(Element e)
        throws SAXException
    {
        setCurrentLocation(e);
        NamedNodeMap attributes = e.getAttributes();
        atts.clear();
        int len = attributes != null ? attributes.getLength() : 0;
        for(int i = len - 1; i >= 0; i--)
        {
            Attr a = (Attr)attributes.item(i);
            String name = a.getName();
            if(name.startsWith("xmlns"))
            {
                if(name.length() == 5)
                {
                    receiver.startPrefixMapping("", a.getValue());
                    continue;
                }
                String localName = a.getLocalName();
                if(localName == null)
                    localName = name.substring(6);
                receiver.startPrefixMapping(localName, a.getValue());
                continue;
            }
            String uri = a.getNamespaceURI();
            if(uri == null)
                uri = "";
            String local = a.getLocalName();
            if(local == null)
                local = a.getName();
            atts.addAttribute(uri, local, a.getName(), "CDATA", a.getValue());
        }

        String uri = e.getNamespaceURI();
        if(uri == null)
            uri = "";
        String local = e.getLocalName();
        String qname = e.getTagName();
        if(local == null)
            local = qname;
        receiver.startElement(uri, local, qname, atts);
        NodeList children = e.getChildNodes();
        int clen = children.getLength();
        for(int i = 0; i < clen; i++)
            visit(children.item(i));

        setCurrentLocation(e);
        receiver.endElement(uri, local, qname);
        for(int i = len - 1; i >= 0; i--)
        {
            Attr a = (Attr)attributes.item(i);
            String name = a.getName();
            if(!name.startsWith("xmlns"))
                continue;
            if(name.length() == 5)
                receiver.endPrefixMapping("");
            else
                receiver.endPrefixMapping(a.getLocalName());
        }

    }

    private void visit(Node n)
        throws SAXException
    {
        setCurrentLocation(n);
        switch(n.getNodeType())
        {
        case 3: // '\003'
        case 4: // '\004'
            String value = n.getNodeValue();
            receiver.characters(value.toCharArray(), 0, value.length());
            break;

        case 1: // '\001'
            visit((Element)n);
            break;

        case 5: // '\005'
            receiver.skippedEntity(n.getNodeName());
            break;

        case 7: // '\007'
            ProcessingInstruction pi = (ProcessingInstruction)n;
            receiver.processingInstruction(pi.getTarget(), pi.getData());
            break;
        }
    }

    private void setCurrentLocation(Node currNode)
    {
        currentNode = currNode;
    }

    public Node getCurrentLocation()
    {
        return currentNode;
    }

    public Object getCurrentElement()
    {
        return currentNode;
    }

    public LocatorEx getLocator()
    {
        return this;
    }

    public void setContentHandler(ContentHandler handler)
    {
        receiver = handler;
    }

    public ContentHandler getContentHandler()
    {
        return receiver;
    }

    public String getPublicId()
    {
        return null;
    }

    public String getSystemId()
    {
        return null;
    }

    public int getLineNumber()
    {
        return -1;
    }

    public int getColumnNumber()
    {
        return -1;
    }

    public ValidationEventLocator getLocation()
    {
        return new ValidationEventLocatorImpl(getCurrentLocation());
    }

    private Node currentNode;
    private final AttributesImpl atts = new AttributesImpl();
    private ContentHandler receiver;
    private Locator locator;
}
