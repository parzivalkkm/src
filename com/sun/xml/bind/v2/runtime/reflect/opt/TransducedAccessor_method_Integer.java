// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransducedAccessor_method_Integer.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import com.sun.xml.bind.v2.runtime.reflect.DefaultTransducedAccessor;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean

public final class TransducedAccessor_method_Integer extends DefaultTransducedAccessor
{

    public TransducedAccessor_method_Integer()
    {
    }

    public String print(Object o)
    {
        return DatatypeConverterImpl._printInt(((Bean)o).get_int());
    }

    public void parse(Object o, CharSequence lexical)
    {
        ((Bean)o).set_int(DatatypeConverterImpl._parseInt(lexical));
    }

    public boolean hasValue(Object o)
    {
        return true;
    }

    public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        w.leafElement(tagName, ((Bean)o).get_int(), fieldName);
    }

    public volatile CharSequence print(Object obj)
        throws AccessorException, SAXException
    {
        return print(obj);
    }
}
