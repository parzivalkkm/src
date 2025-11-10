// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransducedAccessor_method_Long.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.reflect.DefaultTransducedAccessor;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean

public final class TransducedAccessor_method_Long extends DefaultTransducedAccessor
{

    public TransducedAccessor_method_Long()
    {
    }

    public String print(Object o)
    {
        return DatatypeConverterImpl._printLong(((Bean)o).get_long());
    }

    public void parse(Object o, CharSequence lexical)
    {
        ((Bean)o).set_long(DatatypeConverterImpl._parseLong(lexical));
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
