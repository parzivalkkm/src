// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccessor_Character.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Bean, Const

public class MethodAccessor_Character extends Accessor
{

    public MethodAccessor_Character()
    {
        super(java/lang/Character);
    }

    public Object get(Object bean)
    {
        return Character.valueOf(((Bean)bean).get_char());
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).set_char(value != null ? ((Character)value).charValue() : '\0');
    }
}
