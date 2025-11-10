// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessorFactoryImpl.java

package com.sun.xml.bind;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

// Referenced classes of package com.sun.xml.bind:
//            InternalAccessorFactory

public class AccessorFactoryImpl
    implements InternalAccessorFactory
{

    private AccessorFactoryImpl()
    {
    }

    public static AccessorFactoryImpl getInstance()
    {
        return instance;
    }

    public Accessor createFieldAccessor(Class bean, Field field, boolean readOnly)
    {
        return ((Accessor) (readOnly ? new com.sun.xml.bind.v2.runtime.reflect.Accessor.ReadOnlyFieldReflection(field) : new com.sun.xml.bind.v2.runtime.reflect.Accessor.FieldReflection(field)));
    }

    public Accessor createFieldAccessor(Class bean, Field field, boolean readOnly, boolean supressWarning)
    {
        return ((Accessor) (readOnly ? new com.sun.xml.bind.v2.runtime.reflect.Accessor.ReadOnlyFieldReflection(field, supressWarning) : new com.sun.xml.bind.v2.runtime.reflect.Accessor.FieldReflection(field, supressWarning)));
    }

    public Accessor createPropertyAccessor(Class bean, Method getter, Method setter)
    {
        if(getter == null)
            return new com.sun.xml.bind.v2.runtime.reflect.Accessor.SetterOnlyReflection(setter);
        if(setter == null)
            return new com.sun.xml.bind.v2.runtime.reflect.Accessor.GetterOnlyReflection(getter);
        else
            return new com.sun.xml.bind.v2.runtime.reflect.Accessor.GetterSetterReflection(getter, setter);
    }

    private static AccessorFactoryImpl instance = new AccessorFactoryImpl();

}
