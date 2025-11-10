// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldAccessor_Double.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class FieldAccessor_Double extends Accessor
{

    public FieldAccessor_Double()
    {
        super(java/lang/Double);
    }

    public Object get(Object bean)
    {
        return Double.valueOf(((Bean)bean).f_double);
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).f_double = value != null ? ((Double)value).doubleValue() : 0.0D;
    }
}
