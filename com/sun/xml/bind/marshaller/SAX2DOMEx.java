// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAX2DOMEx.java

package com.sun.xml.bind.marshaller;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.util.Which;
import com.sun.xml.bind.v2.util.XmlFactory;
import java.util.Stack;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.*;

// Referenced classes of package com.sun.xml.bind.marshaller:
//            Messages

public class SAX2DOMEx
    implements ContentHandler
{

    public SAX2DOMEx(Node node)
    {
        this(node, false);
    }

    public SAX2DOMEx(Node node, boolean isConsolidate)
    {
        this.node = null;
        nodeStack = new Stack();
        unprocessedNamespaces = new FinalArrayList();
        this.node = node;
        this.isConsolidate = isConsolidate;
        nodeStack.push(this.node);
        if(node instanceof Document)
            document = (Document)node;
        else
            document = node.getOwnerDocument();
    }

    public SAX2DOMEx(DocumentBuilderFactory f)
        throws ParserConfigurationException
    {
        node = null;
        nodeStack = new Stack();
        unprocessedNamespaces = new FinalArrayList();
        f.setValidating(false);
        document = f.newDocumentBuilder().newDocument();
        node = document;
        nodeStack.push(document);
    }

    /**
     * @deprecated Method SAX2DOMEx is deprecated
     */

    public SAX2DOMEx()
        throws ParserConfigurationException
    {
        node = null;
        nodeStack = new Stack();
        unprocessedNamespaces = new FinalArrayList();
        DocumentBuilderFactory factory = XmlFactory.createDocumentBuilderFactory(false);
        factory.setValidating(false);
        document = factory.newDocumentBuilder().newDocument();
        node = document;
        nodeStack.push(document);
    }

    public final Element getCurrentElement()
    {
        return (Element)nodeStack.peek();
    }

    public Node getDOM()
    {
        return node;
    }

    public void startDocument()
    {
    }

    public void endDocument()
    {
    }

    protected void namespace(Element element, String prefix, String uri)
    {
        String qname;
        if("".equals(prefix) || prefix == null)
            qname = "xmlns";
        else
            qname = (new StringBuilder()).append("xmlns:").append(prefix).toString();
        if(element.hasAttributeNS("http://www.w3.org/2000/xmlns/", qname))
            element.removeAttributeNS("http://www.w3.org/2000/xmlns/", qname);
        element.setAttributeNS("http://www.w3.org/2000/xmlns/", qname, uri);
    }

    public void startElement(String namespace, String localName, String qName, Attributes attrs)
    {
        Node parent = (Node)nodeStack.peek();
        Element element = document.createElementNS(namespace, qName);
        if(element == null)
            throw new AssertionError(Messages.format("SAX2DOMEx.DomImplDoesntSupportCreateElementNs", document.getClass().getName(), Which.which(document.getClass())));
        for(int i = 0; i < unprocessedNamespaces.size(); i += 2)
        {
            String prefix = (String)unprocessedNamespaces.get(i);
            String uri = (String)unprocessedNamespaces.get(i + 1);
            namespace(element, prefix, uri);
        }

        unprocessedNamespaces.clear();
        if(attrs != null)
        {
            int length = attrs.getLength();
            for(int i = 0; i < length; i++)
            {
                String namespaceuri = attrs.getURI(i);
                String value = attrs.getValue(i);
                String qname = attrs.getQName(i);
                element.setAttributeNS(namespaceuri, qname, value);
            }

        }
        parent.appendChild(element);
        nodeStack.push(element);
    }

    public void endElement(String namespace, String localName, String qName)
    {
        nodeStack.pop();
    }

    public void characters(char ch[], int start, int length)
    {
        characters(new String(ch, start, length));
    }

    protected Text characters(String s)
    {
        Node parent = (Node)nodeStack.peek();
        Node lastChild = parent.getLastChild();
        Text text;
        if(isConsolidate && lastChild != null && lastChild.getNodeType() == 3)
        {
            text = (Text)lastChild;
            text.appendData(s);
        } else
        {
            text = document.createTextNode(s);
            parent.appendChild(text);
        }
        return text;
    }

    public void ignorableWhitespace(char ac[], int i, int j)
    {
    }

    public void processingInstruction(String target, String data)
        throws SAXException
    {
        Node parent = (Node)nodeStack.peek();
        Node n = document.createProcessingInstruction(target, data);
        parent.appendChild(n);
    }

    public void setDocumentLocator(Locator locator1)
    {
    }

    public void skippedEntity(String s)
    {
    }

    public void startPrefixMapping(String prefix, String uri)
    {
        unprocessedNamespaces.add(prefix);
        unprocessedNamespaces.add(uri);
    }

    public void endPrefixMapping(String s)
    {
    }

    private Node node;
    private boolean isConsolidate;
    protected final Stack nodeStack;
    private final FinalArrayList unprocessedNamespaces;
    protected final Document document;
}
