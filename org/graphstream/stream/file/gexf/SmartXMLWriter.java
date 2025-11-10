// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmartXMLWriter.java

package org.graphstream.stream.file.gexf;

import java.io.Writer;
import java.util.LinkedList;
import javax.xml.stream.*;

public class SmartXMLWriter
{

    public SmartXMLWriter(Writer output, boolean smart)
        throws XMLStreamException, FactoryConfigurationError
    {
        stream = XMLOutputFactory.newFactory().createXMLStreamWriter(output);
        stream.writeStartDocument("UTF-8", "1.0");
        this.smart = smart;
        depth = 0;
        childrenCount = new LinkedList();
        childrenCount.add(Integer.valueOf(0));
    }

    public void startElement(String name)
        throws XMLStreamException
    {
        if(smart)
        {
            stream.writeCharacters("\n");
            for(int i = 0; i < depth; i++)
                stream.writeCharacters(" ");

        }
        childrenCount.set(0, Integer.valueOf(((Integer)childrenCount.get(0)).intValue() + 1));
        childrenCount.addFirst(Integer.valueOf(0));
        stream.writeStartElement(name);
        depth++;
    }

    public void endElement()
        throws XMLStreamException
    {
        depth--;
        boolean leaf = ((Integer)childrenCount.pop()).intValue() == 0;
        if(smart && !leaf)
        {
            stream.writeCharacters("\n");
            for(int i = 0; i < depth; i++)
                stream.writeCharacters(" ");

        }
        stream.writeEndElement();
    }

    public void leafWithText(String name, String content)
        throws XMLStreamException
    {
        startElement(name);
        stream.writeCharacters(content);
        endElement();
    }

    public void flush()
    {
        try
        {
            stream.flush();
        }
        catch(XMLStreamException e) { }
    }

    public void close()
        throws XMLStreamException
    {
        stream.writeEndDocument();
        stream.flush();
        stream.close();
    }

    public final XMLStreamWriter stream;
    boolean smart;
    int depth;
    LinkedList childrenCount;
}
