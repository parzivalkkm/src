// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataWriter.java

package com.sun.xml.bind.marshaller;

import java.io.IOException;
import java.io.Writer;
import java.util.Stack;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.marshaller:
//            XMLWriter, DumbEscapeHandler, CharacterEscapeHandler

public class DataWriter extends XMLWriter
{

    public DataWriter(Writer writer, String encoding, CharacterEscapeHandler _escapeHandler)
    {
        super(writer, encoding, _escapeHandler);
        state = SEEN_NOTHING;
        stateStack = new Stack();
        indentStep = "";
        depth = 0;
    }

    public DataWriter(Writer writer, String encoding)
    {
        this(writer, encoding, DumbEscapeHandler.theInstance);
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
        StringBuilder buf = new StringBuilder();
        for(; indentStep > 0; indentStep--)
            buf.append(' ');

        setIndentStep(buf.toString());
    }

    public void setIndentStep(String s)
    {
        indentStep = s;
    }

    public void reset()
    {
        depth = 0;
        state = SEEN_NOTHING;
        stateStack = new Stack();
        super.reset();
    }

    protected void writeXmlDecl(String decl)
        throws IOException
    {
        super.writeXmlDecl(decl);
        write('\n');
    }

    public void startElement(String uri, String localName, String qName, Attributes atts)
        throws SAXException
    {
        stateStack.push(SEEN_ELEMENT);
        state = SEEN_NOTHING;
        if(depth > 0)
            super.characters("\n");
        doIndent();
        super.startElement(uri, localName, qName, atts);
        depth++;
    }

    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {
        depth--;
        if(state == SEEN_ELEMENT)
        {
            super.characters("\n");
            doIndent();
        }
        super.endElement(uri, localName, qName);
        state = stateStack.pop();
    }

    public void endDocument()
        throws SAXException
    {
        try
        {
            write('\n');
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        super.endDocument();
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        state = SEEN_DATA;
        super.characters(ch, start, length);
    }

    private void doIndent()
        throws SAXException
    {
        if(depth > 0)
        {
            char ch[] = indentStep.toCharArray();
            for(int i = 0; i < depth; i++)
                characters(ch, 0, ch.length);

        }
    }

    private static final Object SEEN_NOTHING = new Object();
    private static final Object SEEN_ELEMENT = new Object();
    private static final Object SEEN_DATA = new Object();
    private Object state;
    private Stack stateStack;
    private String indentStep;
    private int depth;

}
