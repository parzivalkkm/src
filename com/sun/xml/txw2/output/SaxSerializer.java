// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SaxSerializer.java

package com.sun.xml.txw2.output;

import com.sun.xml.txw2.TxwException;
import java.util.Stack;
import javax.xml.transform.sax.SAXResult;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.AttributesImpl;

// Referenced classes of package com.sun.xml.txw2.output:
//            IndentingXMLFilter, XmlSerializer

public class SaxSerializer
    implements XmlSerializer
{

    public SaxSerializer(ContentHandler handler)
    {
        this(handler, null, true);
    }

    public SaxSerializer(ContentHandler handler, LexicalHandler lex)
    {
        this(handler, lex, true);
    }

    public SaxSerializer(ContentHandler handler, LexicalHandler lex, boolean indenting)
    {
        prefixBindings = new Stack();
        elementBindings = new Stack();
        attrs = new AttributesImpl();
        if(!indenting)
        {
            writer = handler;
            lexical = lex;
        } else
        {
            IndentingXMLFilter indenter = new IndentingXMLFilter(handler, lex);
            writer = indenter;
            lexical = indenter;
        }
    }

    public SaxSerializer(SAXResult result)
    {
        this(result.getHandler(), result.getLexicalHandler());
    }

    public void startDocument()
    {
        try
        {
            writer.startDocument();
        }
        catch(SAXException e)
        {
            throw new TxwException(e);
        }
    }

    public void writeXmlns(String prefix, String uri)
    {
        if(prefix == null)
            prefix = "";
        if(prefix.equals("xml"))
        {
            return;
        } else
        {
            prefixBindings.add(uri);
            prefixBindings.add(prefix);
            return;
        }
    }

    public void beginStartTag(String uri, String localName, String prefix)
    {
        elementBindings.add(getQName(prefix, localName));
        elementBindings.add(localName);
        elementBindings.add(uri);
    }

    public void writeAttribute(String uri, String localName, String prefix, StringBuilder value)
    {
        attrs.addAttribute(uri, localName, getQName(prefix, localName), "CDATA", value.toString());
    }

    public void endStartTag(String uri, String localName, String prefix)
    {
        try
        {
            for(; prefixBindings.size() != 0; writer.startPrefixMapping((String)prefixBindings.pop(), (String)prefixBindings.pop()));
            writer.startElement(uri, localName, getQName(prefix, localName), attrs);
            attrs.clear();
        }
        catch(SAXException e)
        {
            throw new TxwException(e);
        }
    }

    public void endTag()
    {
        try
        {
            writer.endElement((String)elementBindings.pop(), (String)elementBindings.pop(), (String)elementBindings.pop());
        }
        catch(SAXException e)
        {
            throw new TxwException(e);
        }
    }

    public void text(StringBuilder text)
    {
        try
        {
            writer.characters(text.toString().toCharArray(), 0, text.length());
        }
        catch(SAXException e)
        {
            throw new TxwException(e);
        }
    }

    public void cdata(StringBuilder text)
    {
        if(lexical == null)
            throw new UnsupportedOperationException("LexicalHandler is needed to write PCDATA");
        try
        {
            lexical.startCDATA();
            text(text);
            lexical.endCDATA();
        }
        catch(SAXException e)
        {
            throw new TxwException(e);
        }
    }

    public void comment(StringBuilder comment)
    {
        try
        {
            if(lexical == null)
                throw new UnsupportedOperationException("LexicalHandler is needed to write comments");
            lexical.comment(comment.toString().toCharArray(), 0, comment.length());
        }
        catch(SAXException e)
        {
            throw new TxwException(e);
        }
    }

    public void endDocument()
    {
        try
        {
            writer.endDocument();
        }
        catch(SAXException e)
        {
            throw new TxwException(e);
        }
    }

    public void flush()
    {
    }

    private static String getQName(String prefix, String localName)
    {
        String qName;
        if(prefix == null || prefix.length() == 0)
            qName = localName;
        else
            qName = (new StringBuilder()).append(prefix).append(':').append(localName).toString();
        return qName;
    }

    private final ContentHandler writer;
    private final LexicalHandler lexical;
    private final Stack prefixBindings;
    private final Stack elementBindings;
    private final AttributesImpl attrs;
}
