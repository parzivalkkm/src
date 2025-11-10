// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RestrictedAlphabetContentHandler.java

package org.jvnet.fastinfoset.sax;

import org.xml.sax.SAXException;

public interface RestrictedAlphabetContentHandler
{

    public abstract void numericCharacters(char ac[], int i, int j)
        throws SAXException;

    public abstract void dateTimeCharacters(char ac[], int i, int j)
        throws SAXException;

    public abstract void alphabetCharacters(String s, char ac[], int i, int j)
        throws SAXException;
}
