// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterTransducer.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.AccessorException;
import java.io.IOException;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            Transducer, XMLSerializer, Name

public abstract class FilterTransducer
    implements Transducer
{

    protected FilterTransducer(Transducer core)
    {
        this.core = core;
    }

    public boolean useNamespace()
    {
        return core.useNamespace();
    }

    public void declareNamespace(Object o, XMLSerializer w)
        throws AccessorException
    {
        core.declareNamespace(o, w);
    }

    public CharSequence print(Object o)
        throws AccessorException
    {
        return core.print(o);
    }

    public Object parse(CharSequence lexical)
        throws AccessorException, SAXException
    {
        return core.parse(lexical);
    }

    public void writeText(XMLSerializer w, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        core.writeText(w, o, fieldName);
    }

    public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        core.writeLeafElement(w, tagName, o, fieldName);
    }

    public QName getTypeName(Object instance)
    {
        return null;
    }

    protected final Transducer core;
}
