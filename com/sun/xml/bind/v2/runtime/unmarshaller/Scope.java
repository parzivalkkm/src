// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scope.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.Lister;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            UnmarshallingContext, Loader

public final class Scope
{

    Scope(UnmarshallingContext context)
    {
        this.context = context;
    }

    public boolean hasStarted()
    {
        return bean != null;
    }

    public void reset()
    {
        if(bean == null)
        {
            if(!$assertionsDisabled && !clean())
                throw new AssertionError();
            else
                return;
        } else
        {
            bean = null;
            acc = null;
            pack = null;
            lister = null;
            return;
        }
    }

    public void finish()
        throws AccessorException
    {
        if(hasStarted())
        {
            lister.endPacking(pack, bean, acc);
            reset();
        }
        if(!$assertionsDisabled && !clean())
            throw new AssertionError();
        else
            return;
    }

    private boolean clean()
    {
        return bean == null && acc == null && pack == null && lister == null;
    }

    public void add(Accessor acc, Lister lister, Object value)
        throws SAXException
    {
        try
        {
            if(!hasStarted())
            {
                bean = context.getCurrentState().getTarget();
                this.acc = acc;
                this.lister = lister;
                pack = lister.startPacking(bean, acc);
            }
            lister.addToPack(pack, value);
        }
        catch(AccessorException e)
        {
            Loader.handleGenericException(e, true);
            this.lister = Lister.getErrorInstance();
            this.acc = Accessor.getErrorInstance();
        }
    }

    public void start(Accessor acc, Lister lister)
        throws SAXException
    {
        try
        {
            if(!hasStarted())
            {
                bean = context.getCurrentState().getTarget();
                this.acc = acc;
                this.lister = lister;
                pack = lister.startPacking(bean, acc);
            }
        }
        catch(AccessorException e)
        {
            Loader.handleGenericException(e, true);
            this.lister = Lister.getErrorInstance();
            this.acc = Accessor.getErrorInstance();
        }
    }

    public final UnmarshallingContext context;
    private Object bean;
    private Accessor acc;
    private Object pack;
    private Lister lister;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/unmarshaller/Scope.desiredAssertionStatus();

}
