// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetDefaultHandler.java

package org.jvnet.fastinfoset.sax.helpers;

import org.jvnet.fastinfoset.sax.EncodingAlgorithmContentHandler;
import org.jvnet.fastinfoset.sax.PrimitiveTypeContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

public class FastInfosetDefaultHandler extends DefaultHandler
    implements LexicalHandler, EncodingAlgorithmContentHandler, PrimitiveTypeContentHandler
{

    public FastInfosetDefaultHandler()
    {
    }

    public void comment(char ac[], int i, int j)
        throws SAXException
    {
    }

    public void startCDATA()
        throws SAXException
    {
    }

    public void endCDATA()
        throws SAXException
    {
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

    public void octets(String s, int i, byte abyte0[], int j, int k)
        throws SAXException
    {
    }

    public void object(String s, int i, Object obj)
        throws SAXException
    {
    }

    public void booleans(boolean aflag[], int i, int j)
        throws SAXException
    {
    }

    public void bytes(byte abyte0[], int i, int j)
        throws SAXException
    {
    }

    public void shorts(short aword0[], int i, int j)
        throws SAXException
    {
    }

    public void ints(int ai[], int j, int k)
        throws SAXException
    {
    }

    public void longs(long al[], int i, int j)
        throws SAXException
    {
    }

    public void floats(float af[], int i, int j)
        throws SAXException
    {
    }

    public void doubles(double ad[], int i, int j)
        throws SAXException
    {
    }

    public void uuids(long al[], int i, int j)
        throws SAXException
    {
    }
}
