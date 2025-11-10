// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransducedAccessor_field_Short.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.reflect.DefaultTransducedAccessor;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean

public final class TransducedAccessor_field_Short extends DefaultTransducedAccessor
{

    public TransducedAccessor_field_Short()
    {
    }

    public String print(Object o)
    {
        return DatatypeConverterImpl._printShort(((Bean)o).f_short);
    }

    public void parse(Object o, CharSequence lexical)
    {
        ((Bean)o).f_short = DatatypeConverterImpl._parseShort(lexical);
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
