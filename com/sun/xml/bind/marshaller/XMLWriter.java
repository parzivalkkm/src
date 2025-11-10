// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLWriter.java

package com.sun.xml.bind.marshaller;

import java.io.*;
import java.util.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.XMLFilterImpl;

// Referenced classes of package com.sun.xml.bind.marshaller:
//            DumbEscapeHandler, CharacterEscapeHandler

public class XMLWriter extends XMLFilterImpl
{

    public XMLWriter(Writer writer, String encoding, CharacterEscapeHandler _escapeHandler)
    {
        locallyDeclaredPrefix = new HashMap();
        EMPTY_ATTS = new AttributesImpl();
        elementLevel = 0;
        writeXmlDecl = true;
        header = null;
        startTagIsClosed = true;
        init(writer, encoding);
        escapeHandler = _escapeHandler;
    }

    public XMLWriter(Writer writer, String encoding)
    {
        this(writer, encoding, DumbEscapeHandler.theInstance);
    }

    private void init(Writer writer, String encoding)
    {
        setOutput(writer, encoding);
    }

    public void reset()
    {
        elementLevel = 0;
        startTagIsClosed = true;
    }

    public void flush()
        throws IOException
    {
        output.flush();
    }

    public void setOutput(Writer writer, String _encoding)
    {
        if(writer == null)
            output = new OutputStreamWriter(System.out);
        else
            output = writer;
        encoding = _encoding;
    }

    public void setXmlDecl(boolean _writeXmlDecl)
    {
        writeXmlDecl = _writeXmlDecl;
    }

    public void setHeader(String _header)
    {
        header = _header;
    }

    public void startPrefixMapping(String prefix, String uri)
        throws SAXException
    {
        locallyDeclaredPrefix.put(prefix, uri);
    }

    public void startDocument()
        throws SAXException
    {
        try
        {
            reset();
            if(writeXmlDecl)
            {
                String e = "";
                if(encoding != null)
                    e = (new StringBuilder()).append(" encoding=\"").append(encoding).append('"').toString();
                writeXmlDecl((new StringBuilder()).append("<?xml version=\"1.0\"").append(e).append(" standalone=\"yes\"?>").toString());
            }
            if(header != null)
                write(header);
            super.startDocument();
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    protected void writeXmlDecl(String decl)
        throws IOException
    {
        write(decl);
    }

    public void endDocument()
        throws SAXException
    {
        try
        {
            super.endDocument();
            flush();
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void startElement(String uri, String localName, String qName, Attributes atts)
        throws SAXException
    {
        try
        {
            if(!startTagIsClosed)
                write(">");
            elementLevel++;
            write('<');
            write(qName);
            writeAttributes(atts);
            if(!locallyDeclaredPrefix.isEmpty())
            {
                for(Iterator iterator = locallyDeclaredPrefix.entrySet().iterator(); iterator.hasNext(); write('"'))
                {
                    java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
                    String p = (String)e.getKey();
                    String u = (String)e.getValue();
                    if(u == null)
                        u = "";
                    write(' ');
                    if("".equals(p))
                    {
                        write("xmlns=\"");
                    } else
                    {
                        write("xmlns:");
                        write(p);
                        write("=\"");
                    }
                    char ch[] = u.toCharArray();
                    writeEsc(ch, 0, ch.length, true);
                }

                locallyDeclaredPrefix.clear();
            }
            super.startElement(uri, localName, qName, atts);
            startTagIsClosed = false;
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {
        try
        {
            if(startTagIsClosed)
            {
                write("</");
                write(qName);
                write('>');
            } else
            {
                write("/>");
                startTagIsClosed = true;
            }
            super.endElement(uri, localName, qName);
            elementLevel--;
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void characters(char ch[], int start, int len)
        throws SAXException
    {
        try
        {
            if(!startTagIsClosed)
            {
                write('>');
                startTagIsClosed = true;
            }
            writeEsc(ch, start, len, false);
            super.characters(ch, start, len);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void ignorableWhitespace(char ch[], int start, int length)
        throws SAXException
    {
        try
        {
            writeEsc(ch, start, length, false);
            super.ignorableWhitespace(ch, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void processingInstruction(String target, String data)
        throws SAXException
    {
        try
        {
            if(!startTagIsClosed)
            {
                write('>');
                startTagIsClosed = true;
            }
            write("<?");
            write(target);
            write(' ');
            write(data);
            write("?>");
            if(elementLevel < 1)
                write('\n');
            super.processingInstruction(target, data);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public void startElement(String uri, String localName)
        throws SAXException
    {
        startElement(uri, localName, "", EMPTY_ATTS);
    }

    public void startElement(String localName)
        throws SAXException
    {
        startElement("", localName, "", EMPTY_ATTS);
    }

    public void endElement(String uri, String localName)
        throws SAXException
    {
        endElement(uri, localName, "");
    }

    public void endElement(String localName)
        throws SAXException
    {
        endElement("", localName, "");
    }

    public void dataElement(String uri, String localName, String qName, Attributes atts, String content)
        throws SAXException
    {
        startElement(uri, localName, qName, atts);
        characters(content);
        endElement(uri, localName, qName);
    }

    public void dataElement(String uri, String localName, String content)
        throws SAXException
    {
        dataElement(uri, localName, "", EMPTY_ATTS, content);
    }

    public void dataElement(String localName, String content)
        throws SAXException
    {
        dataElement("", localName, "", EMPTY_ATTS, content);
    }

    public void characters(String data)
        throws SAXException
    {
        try
        {
            if(!startTagIsClosed)
            {
                write('>');
                startTagIsClosed = true;
            }
            char ch[] = data.toCharArray();
            characters(ch, 0, ch.length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    protected final void write(char c)
        throws IOException
    {
        output.write(c);
    }

    protected final void write(String s)
        throws IOException
    {
        output.write(s);
    }

    private void writeAttributes(Attributes atts)
        throws IOException
    {
        int len = atts.getLength();
        for(int i = 0; i < len; i++)
        {
            char ch[] = atts.getValue(i).toCharArray();
            write(' ');
            write(atts.getQName(i));
            write("=\"");
            writeEsc(ch, 0, ch.length, true);
            write('"');
        }

    }

    private void writeEsc(char ch[], int start, int length, boolean isAttVal)
        throws IOException
    {
        escapeHandler.escape(ch, start, length, isAttVal, output);
    }

    private final HashMap locallyDeclaredPrefix;
    private final Attributes EMPTY_ATTS;
    private int elementLevel;
    private Writer output;
    private String encoding;
    private boolean writeXmlDecl;
    private String header;
    private final CharacterEscapeHandler escapeHandler;
    private boolean startTagIsClosed;
}
