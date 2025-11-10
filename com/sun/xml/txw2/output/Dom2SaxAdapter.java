// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DomSerializer.java

package com.sun.xml.txw2.output;

import com.sun.xml.txw2.TxwException;
import java.util.ArrayList;
import java.util.Stack;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.*;
import org.xml.sax.ext.LexicalHandler;

class Dom2SaxAdapter
    implements ContentHandler, LexicalHandler
{

    public final Element getCurrentElement()
    {
        return (Element)_nodeStk.peek();
    }

    public Dom2SaxAdapter(Node node)
    {
        _nodeStk = new Stack();
        unprocessedNamespaces = new ArrayList();
        _node = node;
        _nodeStk.push(_node);
        if(node instanceof Document)
            _document = (Document)node;
        else
            _document = node.getOwnerDocument();
    }

    public Dom2SaxAdapter()
        throws ParserConfigurationException
    {
        _nodeStk = new Stack();
        unprocessedNamespaces = new ArrayList();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        factory.setValidating(false);
        _document = factory.newDocumentBuilder().newDocument();
        _node = _document;
        _nodeStk.push(_document);
    }

    public Node getDOM()
    {
        return _node;
    }

    public void startDocument()
    {
    }

    public void endDocument()
    {
    }

    public void startElement(String namespace, String localName, String qName, Attributes attrs)
    {
        Element element = _document.createElementNS(namespace, qName);
        if(element == null)
            throw new TxwException("Your DOM provider doesn't support the createElementNS method properly");
        for(int i = 0; i < unprocessedNamespaces.size(); i += 2)
        {
            String prefix = (String)unprocessedNamespaces.get(i + 0);
            String uri = (String)unprocessedNamespaces.get(i + 1);
            String qname;
            if("".equals(prefix) || prefix == null)
                qname = "xmlns";
            else
                qname = (new StringBuilder()).append("xmlns:").append(prefix).toString();
            if(element.hasAttributeNS("http://www.w3.org/2000/xmlns/", qname))
                element.removeAttributeNS("http://www.w3.org/2000/xmlns/", qname);
            element.setAttributeNS("http://www.w3.org/2000/xmlns/", qname, uri);
        }

        unprocessedNamespaces.clear();
        int length = attrs.getLength();
        for(int i = 0; i < length; i++)
        {
            String namespaceuri = attrs.getURI(i);
            String value = attrs.getValue(i);
            String qname = attrs.getQName(i);
            element.setAttributeNS(namespaceuri, qname, value);
        }

        getParent().appendChild(element);
        _nodeStk.push(element);
    }

    private final Node getParent()
    {
        return (Node)_nodeStk.peek();
    }

    public void endElement(String namespace, String localName, String qName)
    {
        _nodeStk.pop();
    }

    public void characters(char ch[], int start, int length)
    {
        Node text;
        if(inCDATA)
            text = _document.createCDATASection(new String(ch, start, length));
        else
            text = _document.createTextNode(new String(ch, start, length));
        getParent().appendChild(text);
    }

    public void comment(char ch[], int start, int length)
        throws SAXException
    {
        getParent().appendChild(_document.createComment(new String(ch, start, length)));
    }

    public void ignorableWhitespace(char ac[], int i, int j)
    {
    }

    public void processingInstruction(String target, String data)
        throws SAXException
    {
        Node node = _document.createProcessingInstruction(target, data);
        getParent().appendChild(node);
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

    public void startDTD(String s, String s1, String s2)
        throws SAXException
    {
    }

    public void endDTD()
        throws SAXException
    {
    }

    public void startEntity(String s)
        throws SAXException
    {
    }

    public void endEntity(String s)
        throws SAXException
    {
    }

    public void startCDATA()
        throws SAXException
    {
        inCDATA = true;
    }

    public void endCDATA()
        throws SAXException
    {
        inCDATA = false;
    }

    private final Node _node;
    private final Stack _nodeStk;
    private boolean inCDATA;
    private final Document _document;
    private ArrayList unprocessedNamespaces;
}
