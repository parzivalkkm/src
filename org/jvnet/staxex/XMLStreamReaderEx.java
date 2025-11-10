// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLStreamReaderEx.java

package org.jvnet.staxex;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

// Referenced classes of package org.jvnet.staxex:
//            NamespaceContextEx

public interface XMLStreamReaderEx
    extends XMLStreamReader
{

    public abstract CharSequence getPCDATA()
        throws XMLStreamException;

    public abstract NamespaceContextEx getNamespaceContext();

    public abstract String getElementTextTrim()
        throws XMLStreamException;
}
