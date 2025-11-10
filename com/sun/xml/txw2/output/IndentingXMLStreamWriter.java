// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndentingXMLStreamWriter.java

package com.sun.xml.txw2.output;

import java.util.Stack;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package com.sun.xml.txw2.output:
//            DelegatingXMLStreamWriter

public class IndentingXMLStreamWriter extends DelegatingXMLStreamWriter
{

    public IndentingXMLStreamWriter(XMLStreamWriter writer)
    {
        super(writer);
        state = SEEN_NOTHING;
        stateStack = new Stack();
        indentStep = "  ";
        depth = 0;
    }

    /**
     * @deprecated Method getIndentStep is deprecated
     */

    public int getIndentStep()
    {
        return indentStep.length();
    }

    /**
     * @deprecated Method setIndentStep is deprecated
     */

    public void setIndentStep(int indentStep)
    {
        StringBuilder s = new StringBuilder();
        for(; indentStep > 0; indentStep--)
            s.append(' ');

        setIndentStep(s.toString());
    }

    public void setIndentStep(String s)
    {
        indentStep = s;
    }

    private void onStartElement()
        throws XMLStreamException
    {
        stateStack.push(SEEN_ELEMENT);
        state = SEEN_NOTHING;
        if(depth > 0)
            super.writeCharacters("\n");
        doIndent();
        depth++;
    }

    private void onEndElement()
        throws XMLStreamException
    {
        depth--;
        if(state == SEEN_ELEMENT)
        {
            super.writeCharacters("\n");
            doIndent();
        }
        state = stateStack.pop();
    }

    private void onEmptyElement()
        throws XMLStreamException
    {
        state = SEEN_ELEMENT;
        if(depth > 0)
            super.writeCharacters("\n");
        doIndent();
    }

    private void doIndent()
        throws XMLStreamException
    {
        if(depth > 0)
        {
            for(int i = 0; i < depth; i++)
                super.writeCharacters(indentStep);

        }
    }

    public void writeStartDocument()
        throws XMLStreamException
    {
        super.writeStartDocument();
        super.writeCharacters("\n");
    }

    public void writeStartDocument(String version)
        throws XMLStreamException
    {
        super.writeStartDocument(version);
        super.writeCharacters("\n");
    }

    public void writeStartDocument(String encoding, String version)
        throws XMLStreamException
    {
        super.writeStartDocument(encoding, version);
        super.writeCharacters("\n");
    }

    public void writeStartElement(String localName)
        throws XMLStreamException
    {
        onStartElement();
        super.writeStartElement(localName);
    }

    public void writeStartElement(String namespaceURI, String localName)
        throws XMLStreamException
    {
        onStartElement();
        super.writeStartElement(namespaceURI, localName);
    }

    public void writeStartElement(String prefix, String localName, String namespaceURI)
        throws XMLStreamException
    {
        onStartElement();
        super.writeStartElement(prefix, localName, namespaceURI);
    }

    public void writeEmptyElement(String namespaceURI, String localName)
        throws XMLStreamException
    {
        onEmptyElement();
        super.writeEmptyElement(namespaceURI, localName);
    }

    public void writeEmptyElement(String prefix, String localName, String namespaceURI)
        throws XMLStreamException
    {
        onEmptyElement();
        super.writeEmptyElement(prefix, localName, namespaceURI);
    }

    public void writeEmptyElement(String localName)
        throws XMLStreamException
    {
        onEmptyElement();
        super.writeEmptyElement(localName);
    }

    public void writeEndElement()
        throws XMLStreamException
    {
        onEndElement();
        super.writeEndElement();
    }

    public void writeCharacters(String text)
        throws XMLStreamException
    {
        state = SEEN_DATA;
        super.writeCharacters(text);
    }

    public void writeCharacters(char text[], int start, int len)
        throws XMLStreamException
    {
        state = SEEN_DATA;
        super.writeCharacters(text, start, len);
    }

    public void writeCData(String data)
        throws XMLStreamException
    {
        state = SEEN_DATA;
        super.writeCData(data);
    }

    public volatile Object getProperty(String s)
        throws IllegalArgumentException
    {
        return super.getProperty(s);
    }

    public volatile NamespaceContext getNamespaceContext()
    {
        return super.getNamespaceContext();
    }

    public volatile void setNamespaceContext(NamespaceContext namespacecontext)
        throws XMLStreamException
    {
        super.setNamespaceContext(namespacecontext);
    }

    public volatile void setDefaultNamespace(String s)
        throws XMLStreamException
    {
        super.setDefaultNamespace(s);
    }

    public volatile void setPrefix(String s, String s1)
        throws XMLStreamException
    {
        super.setPrefix(s, s1);
    }

    public volatile String getPrefix(String s)
        throws XMLStreamException
    {
        return super.getPrefix(s);
    }

    public volatile void writeEntityRef(String s)
        throws XMLStreamException
    {
        super.writeEntityRef(s);
    }

    public volatile void writeDTD(String s)
        throws XMLStreamException
    {
        super.writeDTD(s);
    }

    public volatile void writeProcessingInstruction(String s, String s1)
        throws XMLStreamException
    {
        super.writeProcessingInstruction(s, s1);
    }

    public volatile void writeProcessingInstruction(String s)
        throws XMLStreamException
    {
        super.writeProcessingInstruction(s);
    }

    public volatile void writeComment(String s)
        throws XMLStreamException
    {
        super.writeComment(s);
    }

    public volatile void writeDefaultNamespace(String s)
        throws XMLStreamException
    {
        super.writeDefaultNamespace(s);
    }

    public volatile void writeNamespace(String s, String s1)
        throws XMLStreamException
    {
        super.writeNamespace(s, s1);
    }

    public volatile void writeAttribute(String s, String s1, String s2)
        throws XMLStreamException
    {
        super.writeAttribute(s, s1, s2);
    }

    public volatile void writeAttribute(String s, String s1, String s2, String s3)
        throws XMLStreamException
    {
        super.writeAttribute(s, s1, s2, s3);
    }

    public volatile void writeAttribute(String s, String s1)
        throws XMLStreamException
    {
        super.writeAttribute(s, s1);
    }

    public volatile void flush()
        throws XMLStreamException
    {
        super.flush();
    }

    public volatile void close()
        throws XMLStreamException
    {
        super.close();
    }

    public volatile void writeEndDocument()
        throws XMLStreamException
    {
        super.writeEndDocument();
    }

    private static final Object SEEN_NOTHING = new Object();
    private static final Object SEEN_ELEMENT = new Object();
    private static final Object SEEN_DATA = new Object();
    private Object state;
    private Stack stateStack;
    private String indentStep;
    private int depth;

}
