// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccessor_Integer.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class MethodAccessor_Integer extends Accessor
{

    public MethodAccessor_Integer()
    {
        super(java/lang/Integer);
    }

    public Object get(Object bean)
    {
        return Integer.valueOf(((Bean)bean).get_int());
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).set_int(value != null ? ((Integer)value).intValue() : 0);
    }
}
