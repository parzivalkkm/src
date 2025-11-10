// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccessor_Ref.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            Ref, Bean

public class MethodAccessor_Ref extends Accessor
{

    public MethodAccessor_Ref()
    {
        super(com/sun/xml/bind/v2/runtime/reflect/opt/Ref);
    }

    public Object get(Object bean)
    {
        return ((Bean)bean).get_ref();
    }

    public void set(Object bean, Object value)
    {
        ((Bean)bean).set_ref((Ref)value);
    }
}
