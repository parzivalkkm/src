// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLStreamWriterEx.java

package org.jvnet.staxex;

import java.io.OutputStream;
import javax.activation.DataHandler;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.jvnet.staxex:
//            NamespaceContextEx

public interface XMLStreamWriterEx
    extends XMLStreamWriter
{

    public abstract void writeBinary(byte abyte0[], int i, int j, String s)
        throws XMLStreamException;

    public abstract void writeBinary(DataHandler datahandler)
        throws XMLStreamException;

    public abstract OutputStream writeBinary(String s)
        throws XMLStreamException;

    public abstract void writePCDATA(CharSequence charsequence)
        throws XMLStreamException;

    public abstract NamespaceContextEx getNamespaceContext();
}
