// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransducedAccessor_method_Float.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.reflect.DefaultTransducedAccessor;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean

public final class TransducedAccessor_method_Float extends DefaultTransducedAccessor
{

    public TransducedAccessor_method_Float()
    {
    }

    public String print(Object o)
    {
        return DatatypeConverterImpl._printFloat(((Bean)o).get_float());
    }

    public void parse(Object o, CharSequence lexical)
    {
        ((Bean)o).set_float(DatatypeConverterImpl._parseFloat(lexical));
    }

    public boolean hasValue(Object o)
    {
        return true;
    }

    public volatile CharSequence print(Object obj)
        throws AccessorException, SAXException
    {
        return print(obj);
    }
}
