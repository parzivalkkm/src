// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndentingXMLFilter.java

package com.sun.xml.txw2.output;

import java.util.Stack;
import org.xml.sax.*;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.XMLFilterImpl;

public class IndentingXMLFilter extends XMLFilterImpl
    implements LexicalHandler
{

    public IndentingXMLFilter()
    {
        state = SEEN_NOTHING;
        stateStack = new Stack();
        indentStep = "";
        depth = 0;
    }

    public IndentingXMLFilter(ContentHandler handler)
    {
        state = SEEN_NOTHING;
        stateStack = new Stack();
        indentStep = "";
        depth = 0;
        setContentHandler(handler);
    }

    public IndentingXMLFilter(ContentHandler handler, LexicalHandler lexical)
    {
        state = SEEN_NOTHING;
        stateStack = new Stack();
        indentStep = "";
        depth = 0;
        setContentHandler(handler);
        setLexicalHandler(lexical);
    }

    public LexicalHandler getLexicalHandler()
    {
        return lexical;
    }

    public void setLexicalHandler(LexicalHandler lexical)
    {
        this.lexical = lexical;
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

    public void startElement(String uri, String localName, String qName, Attributes atts)
        throws SAXException
    {
        stateStack.push(SEEN_ELEMENT);
        state = SEEN_NOTHING;
        if(depth > 0)
            writeNewLine();
        doIndent();
        super.startElement(uri, localName, qName, atts);
        depth++;
    }

    private void writeNewLine()
        throws SAXException
    {
        super.characters(NEWLINE, 0, NEWLINE.length);
    }

    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {
        depth--;
        if(state == SEEN_ELEMENT)
        {
            writeNewLine();
            doIndent();
        }
        super.endElement(uri, localName, qName);
        state = stateStack.pop();
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        state = SEEN_DATA;
        super.characters(ch, start, length);
    }

    public void comment(char ch[], int start, int length)
        throws SAXException
    {
        if(depth > 0)
            writeNewLine();
        doIndent();
        if(lexical != null)
            lexical.comment(ch, start, length);
    }

    public void startDTD(String name, String publicId, String systemId)
        throws SAXException
    {
        if(lexical != null)
            lexical.startDTD(name, publicId, systemId);
    }

    public void endDTD()
        throws SAXException
    {
        if(lexical != null)
            lexical.endDTD();
    }

    public void startEntity(String name)
        throws SAXException
    {
        if(lexical != null)
            lexical.startEntity(name);
    }

    public void endEntity(String name)
        throws SAXException
    {
        if(lexical != null)
            lexical.endEntity(name);
    }

    public void startCDATA()
        throws SAXException
    {
        if(lexical != null)
            lexical.startCDATA();
    }

    public void endCDATA()
        throws SAXException
    {
        if(lexical != null)
            lexical.endCDATA();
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

    private LexicalHandler lexical;
    private static final char NEWLINE[] = {
        '\n'
    };
    private static final Object SEEN_NOTHING = new Object();
    private static final Object SEEN_ELEMENT = new Object();
    private static final Object SEEN_DATA = new Object();
    private Object state;
    private Stack stateStack;
    private String indentStep;
    private int depth;

}
