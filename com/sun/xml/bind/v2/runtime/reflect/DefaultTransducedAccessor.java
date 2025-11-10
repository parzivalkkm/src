// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultTransducedAccessor.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            TransducedAccessor

public abstract class DefaultTransducedAccessor extends TransducedAccessor
{

    public DefaultTransducedAccessor()
    {
    }

    public abstract String print(Object obj)
        throws AccessorException, SAXException;

    public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        w.leafElement(tagName, print(o), fieldName);
    }

    public void writeText(XMLSerializer w, Object o, String fieldName)
        throws AccessorException, SAXException, IOException, XMLStreamException
    {
        w.text(print(o), fieldName);
    }

    public volatile CharSequence print(Object obj)
        throws AccessorException, SAXException
    {
        return print(obj);
    }
}
