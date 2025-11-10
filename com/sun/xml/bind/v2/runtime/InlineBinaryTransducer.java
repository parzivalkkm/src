// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InlineBinaryTransducer.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.AccessorException;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            FilterTransducer, XMLSerializer, Name, Transducer

public class InlineBinaryTransducer extends FilterTransducer
{

    public InlineBinaryTransducer(Transducer core)
    {
        super(core);
    }

    public CharSequence print(Object o)
        throws AccessorException
    {
        XMLSerializer w;
        boolean old;
        w = XMLSerializer.getInstance();
        old = w.setInlineBinaryFlag(true);
        CharSequence charsequence = core.print(o);
        w.setInlineBinaryFlag(old);
        return charsequence;
        Exception exception;
        exception;
        w.setInlineBinaryFlag(old);
        throw exception;
    }

    public void writeText(XMLSerializer w, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        boolean old = w.setInlineBinaryFlag(true);
        core.writeText(w, o, fieldName);
        w.setInlineBinaryFlag(old);
        break MISSING_BLOCK_LABEL_41;
        Exception exception;
        exception;
        w.setInlineBinaryFlag(old);
        throw exception;
    }

    public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        boolean old = w.setInlineBinaryFlag(true);
        core.writeLeafElement(w, tagName, o, fieldName);
        w.setInlineBinaryFlag(old);
        break MISSING_BLOCK_LABEL_43;
        Exception exception;
        exception;
        w.setInlineBinaryFlag(old);
        throw exception;
    }
}
