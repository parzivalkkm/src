// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodingAlgorithmContentHandler.java

package org.jvnet.fastinfoset.sax;

import org.xml.sax.SAXException;

public interface EncodingAlgorithmContentHandler
{

    public abstract void octets(String s, int i, byte abyte0[], int j, int k)
        throws SAXException;

    public abstract void object(String s, int i, Object obj)
        throws SAXException;
}
