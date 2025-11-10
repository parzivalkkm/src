// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldAccessor_Float.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class FieldAccessor_Float extends Accessor
{

    public FieldAccessor_Float()
    {
        super(java/lang/Float);
    }

    public Object get(Object bean)
    {
        return Float.valueOf(((Bean)bean).f_float);
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).f_float = value != null ? ((Float)value).floatValue() : 0.0F;
    }
}
