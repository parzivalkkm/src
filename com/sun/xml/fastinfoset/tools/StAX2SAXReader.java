// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAX2SAXReader.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.AttributesImpl;

public class StAX2SAXReader
{

    public StAX2SAXReader(XMLStreamReader reader, ContentHandler handler)
    {
        _handler = handler;
        _reader = reader;
    }

    public StAX2SAXReader(XMLStreamReader reader)
    {
        _reader = reader;
    }

    public void setContentHandler(ContentHandler handler)
    {
        _handler = handler;
    }

    public void setLexicalHandler(LexicalHandler lexicalHandler)
    {
        _lexicalHandler = lexicalHandler;
    }

    public void adapt()
        throws XMLStreamException, SAXException
    {
        AttributesImpl attrs = new AttributesImpl();
        _handler.startDocument();
        try
        {
            do
            {
                if(!_reader.hasNext())
                    break;
                int event = _reader.next();
                switch(event)
                {
                case 1: // '\001'
                {
                    int nsc = _reader.getNamespaceCount();
                    for(int i = 0; i < nsc; i++)
                        _handler.startPrefixMapping(_reader.getNamespacePrefix(i), _reader.getNamespaceURI(i));

                    attrs.clear();
                    int nat = _reader.getAttributeCount();
                    for(int i = 0; i < nat; i++)
                    {
                        QName q = _reader.getAttributeName(i);
                        String qName = _reader.getAttributePrefix(i);
                        if(qName == null || qName == "")
                            qName = q.getLocalPart();
                        else
                            qName = (new StringBuilder()).append(qName).append(":").append(q.getLocalPart()).toString();
                        attrs.addAttribute(_reader.getAttributeNamespace(i), q.getLocalPart(), qName, _reader.getAttributeType(i), _reader.getAttributeValue(i));
                    }

                    QName qname = _reader.getName();
                    String prefix = qname.getPrefix();
                    String localPart = qname.getLocalPart();
                    _handler.startElement(_reader.getNamespaceURI(), localPart, prefix.length() <= 0 ? localPart : (new StringBuilder()).append(prefix).append(":").append(localPart).toString(), attrs);
                    break;
                }

                case 2: // '\002'
                {
                    QName qname = _reader.getName();
                    String prefix = qname.getPrefix();
                    String localPart = qname.getLocalPart();
                    _handler.endElement(_reader.getNamespaceURI(), localPart, prefix.length() <= 0 ? localPart : (new StringBuilder()).append(prefix).append(":").append(localPart).toString());
                    int nsc = _reader.getNamespaceCount();
                    int i = 0;
                    while(i < nsc) 
                    {
                        _handler.endPrefixMapping(_reader.getNamespacePrefix(i));
                        i++;
                    }
                    break;
                }

                case 4: // '\004'
                {
                    _handler.characters(_reader.getTextCharacters(), _reader.getTextStart(), _reader.getTextLength());
                    break;
                }

                case 5: // '\005'
                {
                    _lexicalHandler.comment(_reader.getTextCharacters(), _reader.getTextStart(), _reader.getTextLength());
                    break;
                }

                case 3: // '\003'
                {
                    _handler.processingInstruction(_reader.getPITarget(), _reader.getPIData());
                    break;
                }

                case 6: // '\006'
                case 7: // '\007'
                default:
                {
                    throw new RuntimeException(CommonResourceBundle.getInstance().getString("message.StAX2SAXReader", new Object[] {
                        Integer.valueOf(event)
                    }));
                }

                case 8: // '\b'
                    break;
                }
            } while(true);
        }
        catch(XMLStreamException e)
        {
            _handler.endDocument();
            throw e;
        }
        _handler.endDocument();
    }

    ContentHandler _handler;
    LexicalHandler _lexicalHandler;
    XMLStreamReader _reader;
}
