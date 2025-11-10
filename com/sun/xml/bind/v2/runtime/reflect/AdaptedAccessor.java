// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdaptedAccessor.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.runtime.Coordinator;
import javax.xml.bind.annotation.adapters.XmlAdapter;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Accessor

final class AdaptedAccessor extends Accessor
{

    AdaptedAccessor(Class targetType, Accessor extThis, Class adapter)
    {
        super(targetType);
        core = extThis;
        this.adapter = adapter;
    }

    public boolean isAdapted()
    {
        return true;
    }

    public Object get(Object bean)
        throws AccessorException
    {
        Object v = core.get(bean);
        XmlAdapter a = getAdapter();
        try
        {
            return a.marshal(v);
        }
        catch(Exception e)
        {
            throw new AccessorException(e);
        }
    }

    public void set(Object bean, Object o)
        throws AccessorException
    {
        XmlAdapter a = getAdapter();
        try
        {
            core.set(bean, o != null ? a.unmarshal(o) : null);
        }
        catch(Exception e)
        {
            throw new AccessorException(e);
        }
    }

    public Object getUnadapted(Object bean)
        throws AccessorException
    {
        return core.getUnadapted(bean);
    }

    public void setUnadapted(Object bean, Object value)
        throws AccessorException
    {
        core.setUnadapted(bean, value);
    }

    private XmlAdapter getAdapter()
    {
        Coordinator coordinator = Coordinator._getInstance();
        if(coordinator != null)
            return coordinator.getAdapter(adapter);
        synchronized(this)
        {
            if(staticAdapter == null)
                staticAdapter = (XmlAdapter)ClassFactory.create(adapter);
        }
        return staticAdapter;
    }

    private final Accessor core;
    private final Class adapter;
    private XmlAdapter staticAdapter;
}
