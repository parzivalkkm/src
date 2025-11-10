// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccessor_Byte.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class MethodAccessor_Byte extends Accessor
{

    public MethodAccessor_Byte()
    {
        super(java/lang/Byte);
    }

    public Object get(Object bean)
    {
        return Byte.valueOf(((Bean)bean).get_byte());
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).set_byte(value != null ? ((Byte)value).byteValue() : 0);
    }
}
