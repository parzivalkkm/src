// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Transducer.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.AccessorException;
import java.io.IOException;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            XMLSerializer, Name

public interface Transducer
{

    public abstract boolean useNamespace();

    public abstract void declareNamespace(Object obj, XMLSerializer xmlserializer)
        throws AccessorException;

    public abstract CharSequence print(Object obj)
        throws AccessorException;

    public abstract Object parse(CharSequence charsequence)
        throws AccessorException, SAXException;

    public abstract void writeText(XMLSerializer xmlserializer, Object obj, String s)
        throws IOException, SAXException, XMLStreamException, AccessorException;

    public abstract void writeLeafElement(XMLSerializer xmlserializer, Name name, Object obj, String s)
        throws IOException, SAXException, XMLStreamException, AccessorException;

    public abstract QName getTypeName(Object obj);
}
