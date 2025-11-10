// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldAccessor_Boolean.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class FieldAccessor_Boolean extends Accessor
{

    public FieldAccessor_Boolean()
    {
        super(java/lang/Boolean);
    }

    public Object get(Object bean)
    {
        return Boolean.valueOf(((Bean)bean).f_boolean);
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).f_boolean = value != null ? ((Boolean)value).booleanValue() : false;
    }
}
