// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccessor_Short.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class MethodAccessor_Short extends Accessor
{

    public MethodAccessor_Short()
    {
        super(java/lang/Short);
    }

    public Object get(Object bean)
    {
        return Short.valueOf(((Bean)bean).get_short());
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).set_short(value != null ? ((Short)value).shortValue() : 0);
    }
}
