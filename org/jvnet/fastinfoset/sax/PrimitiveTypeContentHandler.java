// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveTypeContentHandler.java

package org.jvnet.fastinfoset.sax;

import org.xml.sax.SAXException;

public interface PrimitiveTypeContentHandler
{

    public abstract void booleans(boolean aflag[], int i, int j)
        throws SAXException;

    public abstract void bytes(byte abyte0[], int i, int j)
        throws SAXException;

    public abstract void shorts(short aword0[], int i, int j)
        throws SAXException;

    public abstract void ints(int ai[], int i, int j)
        throws SAXException;

    public abstract void longs(long al[], int i, int j)
        throws SAXException;

    public abstract void floats(float af[], int i, int j)
        throws SAXException;

    public abstract void doubles(double ad[], int i, int j)
        throws SAXException;

    public abstract void uuids(long al[], int i, int j)
        throws SAXException;
}
