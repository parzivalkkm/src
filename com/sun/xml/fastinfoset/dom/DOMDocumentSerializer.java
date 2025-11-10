// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DOMDocumentSerializer.java

package com.sun.xml.fastinfoset.dom;

import com.sun.xml.fastinfoset.*;
import com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap;
import com.sun.xml.fastinfoset.util.NamespaceContextImplementation;
import com.sun.xml.fastinfoset.vocab.SerializerVocabulary;
import java.io.IOException;
import org.jvnet.fastinfoset.FastInfosetException;
import org.w3c.dom.*;

public class DOMDocumentSerializer extends Encoder
{

    public DOMDocumentSerializer()
    {
        _namespaceScopeContext = new NamespaceContextImplementation();
        _attributes = new Node[32];
    }

    public final void serialize(Node n)
        throws IOException
    {
        switch(n.getNodeType())
        {
        case 9: // '\t'
            serialize((Document)n);
            break;

        case 1: // '\001'
            serializeElementAsDocument(n);
            break;

        case 8: // '\b'
            serializeComment(n);
            break;

        case 7: // '\007'
            serializeProcessingInstruction(n);
            break;
        }
    }

    public final void serialize(Document d)
        throws IOException
    {
        reset();
        encodeHeader(false);
        encodeInitialVocabulary();
        NodeList nl = d.getChildNodes();
        for(int i = 0; i < nl.getLength(); i++)
        {
            Node n = nl.item(i);
            switch(n.getNodeType())
            {
            case 1: // '\001'
                serializeElement(n);
                break;

            case 8: // '\b'
                serializeComment(n);
                break;

            case 7: // '\007'
                serializeProcessingInstruction(n);
                break;
            }
        }

        encodeDocumentTermination();
    }

    protected final void serializeElementAsDocument(Node e)
        throws IOException
    {
        reset();
        encodeHeader(false);
        encodeInitialVocabulary();
        serializeElement(e);
        encodeDocumentTermination();
    }

    protected final void serializeElement(Node e)
        throws IOException
    {
        encodeTermination();
        int attributesSize = 0;
        _namespaceScopeContext.pushContext();
        if(e.hasAttributes())
        {
            NamedNodeMap nnm = e.getAttributes();
            for(int i = 0; i < nnm.getLength(); i++)
            {
                Node a = nnm.item(i);
                String namespaceURI = a.getNamespaceURI();
                if(namespaceURI != null && namespaceURI.equals("http://www.w3.org/2000/xmlns/"))
                {
                    String attrPrefix = a.getLocalName();
                    String attrNamespace = a.getNodeValue();
                    if(attrPrefix == "xmlns" || attrPrefix.equals("xmlns"))
                        attrPrefix = "";
                    _namespaceScopeContext.declarePrefix(attrPrefix, attrNamespace);
                    continue;
                }
                if(attributesSize == _attributes.length)
                {
                    Node attributes[] = new Node[(attributesSize * 3) / 2 + 1];
                    System.arraycopy(_attributes, 0, attributes, 0, attributesSize);
                    _attributes = attributes;
                }
                _attributes[attributesSize++] = a;
                String attrNamespaceURI = a.getNamespaceURI();
                String attrPrefix = a.getPrefix();
                if(attrPrefix != null && !_namespaceScopeContext.getNamespaceURI(attrPrefix).equals(attrNamespaceURI))
                    _namespaceScopeContext.declarePrefix(attrPrefix, attrNamespaceURI);
            }

        }
        String elementNamespaceURI = e.getNamespaceURI();
        String elementPrefix = e.getPrefix();
        if(elementPrefix == null)
            elementPrefix = "";
        if(elementNamespaceURI != null && !_namespaceScopeContext.getNamespaceURI(elementPrefix).equals(elementNamespaceURI))
            _namespaceScopeContext.declarePrefix(elementPrefix, elementNamespaceURI);
        if(!_namespaceScopeContext.isCurrentContextEmpty())
        {
            if(attributesSize > 0)
                write(120);
            else
                write(56);
            for(int i = _namespaceScopeContext.getCurrentContextStartIndex(); i < _namespaceScopeContext.getCurrentContextEndIndex(); i++)
            {
                String prefix = _namespaceScopeContext.getPrefix(i);
                String uri = _namespaceScopeContext.getNamespaceURI(i);
                encodeNamespaceAttribute(prefix, uri);
            }

            write(240);
            _b = 0;
        } else
        {
            _b = attributesSize <= 0 ? 0 : 64;
        }
        String namespaceURI = elementNamespaceURI;
        namespaceURI = namespaceURI != null ? namespaceURI : "";
        encodeElement(namespaceURI, e.getNodeName(), e.getLocalName());
        if(attributesSize > 0)
        {
            for(int i = 0; i < attributesSize; i++)
            {
                Node a = _attributes[i];
                _attributes[i] = null;
                namespaceURI = a.getNamespaceURI();
                namespaceURI = namespaceURI != null ? namespaceURI : "";
                encodeAttribute(namespaceURI, a.getNodeName(), a.getLocalName());
                String value = a.getNodeValue();
                boolean addToTable = isAttributeValueLengthMatchesLimit(value.length());
                encodeNonIdentifyingStringOnFirstBit(value, _v.attributeValue, addToTable, false);
            }

            _b = 240;
            _terminate = true;
        }
        if(e.hasChildNodes())
        {
            NodeList nl = e.getChildNodes();
            for(int i = 0; i < nl.getLength(); i++)
            {
                Node n = nl.item(i);
                switch(n.getNodeType())
                {
                case 1: // '\001'
                    serializeElement(n);
                    break;

                case 3: // '\003'
                    serializeText(n);
                    break;

                case 4: // '\004'
                    serializeCDATA(n);
                    break;

                case 8: // '\b'
                    serializeComment(n);
                    break;

                case 7: // '\007'
                    serializeProcessingInstruction(n);
                    break;
                }
            }

        }
        encodeElementTermination();
        _namespaceScopeContext.popContext();
    }

    protected final void serializeText(Node t)
        throws IOException
    {
        String text = t.getNodeValue();
        int length = text == null ? 0 : text.length();
        if(length == 0)
            return;
        if(length < _charBuffer.length)
        {
            text.getChars(0, length, _charBuffer, 0);
            if(getIgnoreWhiteSpaceTextContent() && isWhiteSpace(_charBuffer, 0, length))
                return;
            encodeTermination();
            encodeCharacters(_charBuffer, 0, length);
        } else
        {
            char ch[] = text.toCharArray();
            if(getIgnoreWhiteSpaceTextContent() && isWhiteSpace(ch, 0, length))
                return;
            encodeTermination();
            encodeCharactersNoClone(ch, 0, length);
        }
    }

    protected final void serializeCDATA(Node t)
        throws IOException
    {
        String text = t.getNodeValue();
        int length = text == null ? 0 : text.length();
        if(length == 0)
            return;
        char ch[] = text.toCharArray();
        if(getIgnoreWhiteSpaceTextContent() && isWhiteSpace(ch, 0, length))
            return;
        encodeTermination();
        try
        {
            encodeCIIBuiltInAlgorithmDataAsCDATA(ch, 0, length);
        }
        catch(FastInfosetException e)
        {
            throw new IOException("");
        }
    }

    protected final void serializeComment(Node c)
        throws IOException
    {
        if(getIgnoreComments())
            return;
        encodeTermination();
        String comment = c.getNodeValue();
        int length = comment == null ? 0 : comment.length();
        if(length == 0)
            encodeComment(_charBuffer, 0, 0);
        else
        if(length < _charBuffer.length)
        {
            comment.getChars(0, length, _charBuffer, 0);
            encodeComment(_charBuffer, 0, length);
        } else
        {
            char ch[] = comment.toCharArray();
            encodeCommentNoClone(ch, 0, length);
        }
    }

    protected final void serializeProcessingInstruction(Node pi)
        throws IOException
    {
        if(getIgnoreProcesingInstructions())
        {
            return;
        } else
        {
            encodeTermination();
            String target = pi.getNodeName();
            String data = pi.getNodeValue();
            encodeProcessingInstruction(target, data);
            return;
        }
    }

    protected final void encodeElement(String namespaceURI, String qName, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.elementName.obtainEntry(qName);
        if(entry._valueIndex > 0)
        {
            QualifiedName names[] = entry._value;
            for(int i = 0; i < entry._valueIndex; i++)
                if(namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName))
                {
                    encodeNonZeroIntegerOnThirdBit(names[i].index);
                    return;
                }

        }
        if(localName != null)
            encodeLiteralElementQualifiedNameOnThirdBit(namespaceURI, getPrefixFromQualifiedName(qName), localName, entry);
        else
            encodeLiteralElementQualifiedNameOnThirdBit(namespaceURI, "", qName, entry);
    }

    protected final void encodeAttribute(String namespaceURI, String qName, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.attributeName.obtainEntry(qName);
        if(entry._valueIndex > 0)
        {
            QualifiedName names[] = entry._value;
            for(int i = 0; i < entry._valueIndex; i++)
                if(namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName))
                {
                    encodeNonZeroIntegerOnSecondBitFirstBitZero(names[i].index);
                    return;
                }

        }
        if(localName != null)
            encodeLiteralAttributeQualifiedNameOnSecondBit(namespaceURI, getPrefixFromQualifiedName(qName), localName, entry);
        else
            encodeLiteralAttributeQualifiedNameOnSecondBit(namespaceURI, "", qName, entry);
    }

    protected NamespaceContextImplementation _namespaceScopeContext;
    protected Node _attributes[];
}
