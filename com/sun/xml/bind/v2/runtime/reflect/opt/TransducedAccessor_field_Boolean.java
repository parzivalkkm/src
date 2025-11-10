// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransducedAccessor_field_Boolean.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.reflect.DefaultTransducedAccessor;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean

public final class TransducedAccessor_field_Boolean extends DefaultTransducedAccessor
{

    public TransducedAccessor_field_Boolean()
    {
    }

    public String print(Object o)
    {
        return DatatypeConverterImpl._printBoolean(((Bean)o).f_boolean);
    }

    public void parse(Object o, CharSequence lexical)
    {
        Boolean b = DatatypeConverterImpl._parseBoolean(lexical);
        if(b != null)
            ((Bean)o).f_boolean = b.booleanValue();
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
