// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetStreamReader.java

package org.jvnet.fastinfoset.stax;

import javax.xml.stream.XMLStreamException;

public interface FastInfosetStreamReader
{

    public abstract int peekNext()
        throws XMLStreamException;

    public abstract int accessNamespaceCount();

    public abstract String accessLocalName();

    public abstract String accessNamespaceURI();

    public abstract String accessPrefix();

    public abstract char[] accessTextCharacters();

    public abstract int accessTextStart();

    public abstract int accessTextLength();
}
