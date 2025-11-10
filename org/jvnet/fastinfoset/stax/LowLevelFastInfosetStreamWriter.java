// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LowLevelFastInfosetStreamWriter.java

package org.jvnet.fastinfoset.stax;

import java.io.IOException;
import javax.xml.stream.XMLStreamException;

public interface LowLevelFastInfosetStreamWriter
{

    public abstract void initiateLowLevelWriting()
        throws XMLStreamException;

    public abstract int getNextElementIndex();

    public abstract int getNextAttributeIndex();

    public abstract int getLocalNameIndex();

    public abstract int getNextLocalNameIndex();

    public abstract void writeLowLevelTerminationAndMark()
        throws IOException;

    public abstract void writeLowLevelStartElementIndexed(int i, int j)
        throws IOException;

    public abstract boolean writeLowLevelStartElement(int i, String s, String s1, String s2)
        throws IOException;

    public abstract void writeLowLevelStartNamespaces()
        throws IOException;

    public abstract void writeLowLevelNamespace(String s, String s1)
        throws IOException;

    public abstract void writeLowLevelEndNamespaces()
        throws IOException;

    public abstract void writeLowLevelStartAttributes()
        throws IOException;

    public abstract void writeLowLevelAttributeIndexed(int i)
        throws IOException;

    public abstract boolean writeLowLevelAttribute(String s, String s1, String s2)
        throws IOException;

    public abstract void writeLowLevelAttributeValue(String s)
        throws IOException;

    public abstract void writeLowLevelStartNameLiteral(int i, String s, byte abyte0[], String s1)
        throws IOException;

    public abstract void writeLowLevelStartNameLiteral(int i, String s, int j, String s1)
        throws IOException;

    public abstract void writeLowLevelEndStartElement()
        throws IOException;

    public abstract void writeLowLevelEndElement()
        throws IOException;

    public abstract void writeLowLevelText(char ac[], int i)
        throws IOException;

    public abstract void writeLowLevelText(String s)
        throws IOException;

    public abstract void writeLowLevelOctets(byte abyte0[], int i)
        throws IOException;
}
