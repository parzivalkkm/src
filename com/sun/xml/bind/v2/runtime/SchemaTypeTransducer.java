// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SchemaTypeTransducer.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.AccessorException;
import java.io.IOException;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            FilterTransducer, XMLSerializer, Name, Transducer

public class SchemaTypeTransducer extends FilterTransducer
{

    public SchemaTypeTransducer(Transducer core, QName schemaType)
    {
        super(core);
        this.schemaType = schemaType;
    }

    public CharSequence print(Object o)
        throws AccessorException
    {
        XMLSerializer w;
        QName old;
        w = XMLSerializer.getInstance();
        old = w.setSchemaType(schemaType);
        CharSequence charsequence = core.print(o);
        w.setSchemaType(old);
        return charsequence;
        Exception exception;
        exception;
        w.setSchemaType(old);
        throw exception;
    }

    public void writeText(XMLSerializer w, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        QName old = w.setSchemaType(schemaType);
        core.writeText(w, o, fieldName);
        w.setSchemaType(old);
        break MISSING_BLOCK_LABEL_44;
        Exception exception;
        exception;
        w.setSchemaType(old);
        throw exception;
    }

    public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        QName old = w.setSchemaType(schemaType);
        core.writeLeafElement(w, tagName, o, fieldName);
        w.setSchemaType(old);
        break MISSING_BLOCK_LABEL_46;
        Exception exception;
        exception;
        w.setSchemaType(old);
        throw exception;
    }

    private final QName schemaType;
}
