// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayElementLeafProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.runtime.RuntimeElementPropertyInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeTypeRef;
import com.sun.xml.bind.v2.runtime.*;
import java.io.IOException;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            ArrayElementProperty

final class ArrayElementLeafProperty extends ArrayElementProperty
{

    public ArrayElementLeafProperty(JAXBContextImpl p, RuntimeElementPropertyInfo prop)
    {
        super(p, prop);
        if(!$assertionsDisabled && prop.getTypes().size() != 1)
            throw new AssertionError();
        xducer = ((RuntimeTypeRef)prop.getTypes().get(0)).getTransducer();
        if(!$assertionsDisabled && xducer == null)
            throw new AssertionError();
        else
            return;
    }

    public void serializeItem(JaxBeanInfo bi, Object item, XMLSerializer w)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        xducer.declareNamespace(item, w);
        w.endNamespaceDecls(item);
        w.endAttributes();
        xducer.writeText(w, item, fieldName);
    }

    private final Transducer xducer;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/property/ArrayElementLeafProperty.desiredAssertionStatus();

}
