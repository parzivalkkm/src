// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullSafeAccessor.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Accessor, Lister

public class NullSafeAccessor extends Accessor
{

    public NullSafeAccessor(Accessor core, Lister lister)
    {
        super(core.getValueType());
        this.core = core;
        this.lister = lister;
    }

    public Object get(Object bean)
        throws AccessorException
    {
        Object v = core.get(bean);
        if(v == null)
        {
            Object pack = lister.startPacking(bean, core);
            lister.endPacking(pack, bean, core);
            v = core.get(bean);
        }
        return v;
    }

    public void set(Object bean, Object value)
        throws AccessorException
    {
        core.set(bean, value);
    }

    private final Accessor core;
    private final Lister lister;
}
