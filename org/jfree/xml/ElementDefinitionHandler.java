// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementDefinitionHandler.java

package org.jfree.xml;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml:
//            Parser

public interface ElementDefinitionHandler
{

    public abstract void startElement(String s, Attributes attributes)
        throws SAXException;

    public abstract void characters(char ac[], int i, int j)
        throws SAXException;

    public abstract void endElement(String s)
        throws SAXException;

    public abstract Parser getParser();
}
