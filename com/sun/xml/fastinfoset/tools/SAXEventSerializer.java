// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAXEventSerializer.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import java.util.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

public class SAXEventSerializer extends DefaultHandler
    implements LexicalHandler
{
    public static class AttributeValueHolder
        implements Comparable
    {

        public int compareTo(Object o)
        {
            try
            {
                return qName.compareTo(((AttributeValueHolder)o).qName);
            }
            catch(Exception e)
            {
                throw new RuntimeException(CommonResourceBundle.getInstance().getString("message.AttributeValueHolderExpected"));
            }
        }

        public boolean equals(Object o)
        {
            try
            {
                return (o instanceof AttributeValueHolder) && qName.equals(((AttributeValueHolder)o).qName);
            }
            catch(Exception e)
            {
                throw new RuntimeException(CommonResourceBundle.getInstance().getString("message.AttributeValueHolderExpected"));
            }
        }

        public int hashCode()
        {
            int hash = 7;
            hash = 97 * hash + (qName == null ? 0 : qName.hashCode());
            return hash;
        }

        public final String qName;
        public final String localName;
        public final String uri;
        public final String type;
        public final String value;

        public AttributeValueHolder(String qName, String localName, String uri, String type, String value)
        {
            this.qName = qName;
            this.localName = localName;
            this.uri = uri;
            this.type = type;
            this.value = value;
        }
    }


    public SAXEventSerializer(OutputStream s)
        throws IOException
    {
        _namespaceStack = new Stack();
        _writer = new OutputStreamWriter(s);
        _charactersAreCDATA = false;
    }

    public void startDocument()
        throws SAXException
    {
        try
        {
            _writer.write("<sax xmlns=\"http://www.sun.com/xml/sax-events\">\n");
            _writer.write("<startDocument/>\n");
            _writer.flush();
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void endDocument()
        throws SAXException
    {
        try
        {
            _writer.write("<endDocument/>\n");
            _writer.write("</sax>");
            _writer.flush();
            _writer.close();
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void startPrefixMapping(String prefix, String uri)
        throws SAXException
    {
        if(_namespaceAttributes == null)
            _namespaceAttributes = new ArrayList();
        String qName = prefix.length() != 0 ? (new StringBuilder()).append("xmlns").append(prefix).toString() : "xmlns";
        AttributeValueHolder attribute = new AttributeValueHolder(qName, prefix, uri, null, null);
        _namespaceAttributes.add(attribute);
    }

    public void endPrefixMapping(String s)
        throws SAXException
    {
    }

    public void startElement(String uri, String localName, String qName, Attributes attributes)
        throws SAXException
    {
        AttributeValueHolder attrsHolder[];
        try
        {
            outputCharacters();
            if(_namespaceAttributes != null)
            {
                attrsHolder = new AttributeValueHolder[0];
                attrsHolder = (AttributeValueHolder[])_namespaceAttributes.toArray(attrsHolder);
                quicksort(attrsHolder, 0, attrsHolder.length - 1);
                for(int i = 0; i < attrsHolder.length; i++)
                {
                    _writer.write((new StringBuilder()).append("<startPrefixMapping prefix=\"").append(attrsHolder[i].localName).append("\" uri=\"").append(attrsHolder[i].uri).append("\"/>\n").toString());
                    _writer.flush();
                }

                _namespaceStack.push(attrsHolder);
                _namespaceAttributes = null;
            } else
            {
                _namespaceStack.push(null);
            }
            attrsHolder = new AttributeValueHolder[attributes.getLength()];
            for(int i = 0; i < attributes.getLength(); i++)
                attrsHolder[i] = new AttributeValueHolder(attributes.getQName(i), attributes.getLocalName(i), attributes.getURI(i), attributes.getType(i), attributes.getValue(i));

            quicksort(attrsHolder, 0, attrsHolder.length - 1);
            int attributeCount = 0;
            for(int i = 0; i < attrsHolder.length; i++)
                if(!attrsHolder[i].uri.equals("http://www.w3.org/2000/xmlns/"))
                    attributeCount++;

            if(attributeCount == 0)
            {
                _writer.write((new StringBuilder()).append("<startElement uri=\"").append(uri).append("\" localName=\"").append(localName).append("\" qName=\"").append(qName).append("\"/>\n").toString());
                return;
            }
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        _writer.write((new StringBuilder()).append("<startElement uri=\"").append(uri).append("\" localName=\"").append(localName).append("\" qName=\"").append(qName).append("\">\n").toString());
        for(int i = 0; i < attrsHolder.length; i++)
            if(!attrsHolder[i].uri.equals("http://www.w3.org/2000/xmlns/"))
                _writer.write((new StringBuilder()).append("  <attribute qName=\"").append(attrsHolder[i].qName).append("\" localName=\"").append(attrsHolder[i].localName).append("\" uri=\"").append(attrsHolder[i].uri).append("\" value=\"").append(attrsHolder[i].value).append("\"/>\n").toString());

        _writer.write("</startElement>\n");
        _writer.flush();
    }

    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {
        try
        {
            outputCharacters();
            _writer.write((new StringBuilder()).append("<endElement uri=\"").append(uri).append("\" localName=\"").append(localName).append("\" qName=\"").append(qName).append("\"/>\n").toString());
            _writer.flush();
            AttributeValueHolder attrsHolder[] = (AttributeValueHolder[])_namespaceStack.pop();
            if(attrsHolder != null)
            {
                for(int i = 0; i < attrsHolder.length; i++)
                {
                    _writer.write((new StringBuilder()).append("<endPrefixMapping prefix=\"").append(attrsHolder[i].localName).append("\"/>\n").toString());
                    _writer.flush();
                }

            }
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        if(length == 0)
            return;
        if(_characters == null)
            _characters = new StringBuffer();
        _characters.append(ch, start, length);
    }

    private void outputCharacters()
        throws SAXException
    {
        if(_characters == null)
            return;
        try
        {
            _writer.write((new StringBuilder()).append("<characters>").append(_charactersAreCDATA ? "<![CDATA[" : "").append(_characters).append(_charactersAreCDATA ? "]]>" : "").append("</characters>\n").toString());
            _writer.flush();
            _characters = null;
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void ignorableWhitespace(char ch[], int start, int length)
        throws SAXException
    {
        characters(ch, start, length);
    }

    public void processingInstruction(String target, String data)
        throws SAXException
    {
        try
        {
            outputCharacters();
            _writer.write((new StringBuilder()).append("<processingInstruction target=\"").append(target).append("\" data=\"").append(data).append("\"/>\n").toString());
            _writer.flush();
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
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
        _charactersAreCDATA = true;
    }

    public void endCDATA()
        throws SAXException
    {
        _charactersAreCDATA = false;
    }

    public void comment(char ch[], int start, int length)
        throws SAXException
    {
        try
        {
            outputCharacters();
            _writer.write((new StringBuilder()).append("<comment>").append(new String(ch, start, length)).append("</comment>\n").toString());
            _writer.flush();
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    private void quicksort(AttributeValueHolder attrs[], int p, int r)
    {
        int q;
        for(; p < r; p = q + 1)
        {
            q = partition(attrs, p, r);
            quicksort(attrs, p, q);
        }

    }

    private int partition(AttributeValueHolder attrs[], int p, int r)
    {
        AttributeValueHolder x = attrs[p + r >>> 1];
        int i = p - 1;
        do
        {
            int j;
            for(j = r + 1; x.compareTo(attrs[--j]) < 0;);
            while(x.compareTo(attrs[++i]) > 0) ;
            if(i < j)
            {
                AttributeValueHolder t = attrs[i];
                attrs[i] = attrs[j];
                attrs[j] = t;
            } else
            {
                return j;
            }
        } while(true);
    }

    private Writer _writer;
    private boolean _charactersAreCDATA;
    private StringBuffer _characters;
    private Stack _namespaceStack;
    protected List _namespaceAttributes;
}
