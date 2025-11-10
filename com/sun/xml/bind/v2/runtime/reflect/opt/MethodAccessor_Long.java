// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccessor_Long.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class MethodAccessor_Long extends Accessor
{

    public MethodAccessor_Long()
    {
        super(java/lang/Long);
    }

    public Object get(Object bean)
    {
        return Long.valueOf(((Bean)bean).get_long());
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).set_long(value != null ? ((Long)value).longValue() : 0L);
    }
}
