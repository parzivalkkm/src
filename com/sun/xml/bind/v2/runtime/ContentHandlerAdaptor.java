// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentHandlerAdaptor.java

package com.sun.xml.bind.v2.runtime;

import com.sun.istack.FinalArrayList;
import com.sun.istack.SAXException2;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            XMLSerializer, NamespaceContext2

final class ContentHandlerAdaptor extends DefaultHandler
{

    ContentHandlerAdaptor(XMLSerializer _serializer)
    {
        serializer = _serializer;
    }

    public void startDocument()
    {
        prefixMap.clear();
    }

    public void startPrefixMapping(String prefix, String uri)
    {
        prefixMap.add(prefix);
        prefixMap.add(uri);
    }

    private boolean containsPrefixMapping(String prefix, String uri)
    {
        for(int i = 0; i < prefixMap.size(); i += 2)
            if(((String)prefixMap.get(i)).equals(prefix) && ((String)prefixMap.get(i + 1)).equals(uri))
                return true;

        return false;
    }

    public void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        try
        {
            flushText();
            int len = atts.getLength();
            String p = getPrefix(qName);
            if(containsPrefixMapping(p, namespaceURI))
                serializer.startElementForce(namespaceURI, localName, p, null);
            else
                serializer.startElement(namespaceURI, localName, p, null);
            for(int i = 0; i < prefixMap.size(); i += 2)
                serializer.getNamespaceContext().force((String)prefixMap.get(i + 1), (String)prefixMap.get(i));

            for(int i = 0; i < len; i++)
            {
                String qname = atts.getQName(i);
                if(!qname.startsWith("xmlns") && atts.getURI(i).length() != 0)
                {
                    String prefix = getPrefix(qname);
                    serializer.getNamespaceContext().declareNamespace(atts.getURI(i), prefix, true);
                }
            }

            serializer.endNamespaceDecls(null);
            for(int i = 0; i < len; i++)
                if(!atts.getQName(i).startsWith("xmlns"))
                    serializer.attribute(atts.getURI(i), atts.getLocalName(i), atts.getValue(i));

            prefixMap.clear();
            serializer.endAttributes();
        }
        catch(IOException e)
        {
            throw new SAXException2(e);
        }
        catch(XMLStreamException e)
        {
            throw new SAXException2(e);
        }
    }

    private String getPrefix(String qname)
    {
        int idx = qname.indexOf(':');
        String prefix = idx != -1 ? qname.substring(0, idx) : "";
        return prefix;
    }

    public void endElement(String namespaceURI, String localName, String qName)
        throws SAXException
    {
        try
        {
            flushText();
            serializer.endElement();
        }
        catch(IOException e)
        {
            throw new SAXException2(e);
        }
        catch(XMLStreamException e)
        {
            throw new SAXException2(e);
        }
    }

    private void flushText()
        throws SAXException, IOException, XMLStreamException
    {
        if(text.length() != 0)
        {
            serializer.text(text.toString(), null);
            text.setLength(0);
        }
    }

    public void characters(char ch[], int start, int length)
    {
        text.append(ch, start, length);
    }

    private final FinalArrayList prefixMap = new FinalArrayList();
    private final XMLSerializer serializer;
    private final StringBuffer text = new StringBuffer();
}
