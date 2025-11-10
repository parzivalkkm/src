// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MimeTypedTransducer.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.AccessorException;
import java.io.IOException;
import javax.activation.MimeType;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            FilterTransducer, XMLSerializer, Name, Transducer

public final class MimeTypedTransducer extends FilterTransducer
{

    public MimeTypedTransducer(Transducer core, MimeType expectedMimeType)
    {
        super(core);
        this.expectedMimeType = expectedMimeType;
    }

    public CharSequence print(Object o)
        throws AccessorException
    {
        XMLSerializer w;
        MimeType old;
        w = XMLSerializer.getInstance();
        old = w.setExpectedMimeType(expectedMimeType);
        CharSequence charsequence = core.print(o);
        w.setExpectedMimeType(old);
        return charsequence;
        Exception exception;
        exception;
        w.setExpectedMimeType(old);
        throw exception;
    }

    public void writeText(XMLSerializer w, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        MimeType old = w.setExpectedMimeType(expectedMimeType);
        core.writeText(w, o, fieldName);
        w.setExpectedMimeType(old);
        break MISSING_BLOCK_LABEL_44;
        Exception exception;
        exception;
        w.setExpectedMimeType(old);
        throw exception;
    }

    public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        MimeType old = w.setExpectedMimeType(expectedMimeType);
        core.writeLeafElement(w, tagName, o, fieldName);
        w.setExpectedMimeType(old);
        break MISSING_BLOCK_LABEL_46;
        Exception exception;
        exception;
        w.setExpectedMimeType(old);
        throw exception;
    }

    private final MimeType expectedMimeType;
}
