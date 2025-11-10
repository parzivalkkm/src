// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractElementDefinitionHandler.java

package org.jfree.xml;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml:
//            ElementDefinitionHandler, Parser

public abstract class AbstractElementDefinitionHandler
    implements ElementDefinitionHandler
{

    public AbstractElementDefinitionHandler(Parser parser)
    {
        this.parser = parser;
    }

    public void startElement(String s, Attributes attributes)
        throws SAXException
    {
    }

    public void characters(char ac[], int i, int j)
        throws SAXException
    {
    }

    public void endElement(String s)
        throws SAXException
    {
    }

    public Parser getParser()
    {
        return parser;
    }

    private Parser parser;
}
