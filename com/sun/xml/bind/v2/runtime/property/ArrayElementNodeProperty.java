// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayElementNodeProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.v2.model.runtime.RuntimeElementPropertyInfo;
import com.sun.xml.bind.v2.runtime.*;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            ArrayElementProperty

final class ArrayElementNodeProperty extends ArrayElementProperty
{

    public ArrayElementNodeProperty(JAXBContextImpl p, RuntimeElementPropertyInfo prop)
    {
        super(p, prop);
    }

    public void serializeItem(JaxBeanInfo expected, Object item, XMLSerializer w)
        throws SAXException, IOException, XMLStreamException
    {
        if(item == null)
            w.writeXsiNilTrue();
        else
            w.childAsXsiType(item, fieldName, expected, false);
    }
}
