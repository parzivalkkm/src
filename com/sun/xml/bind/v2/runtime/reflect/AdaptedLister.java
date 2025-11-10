// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdaptedLister.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.Coordinator;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import javax.xml.bind.JAXBException;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, ListIterator, Accessor

final class AdaptedLister extends Lister
{
    private final class ListIteratorImpl
        implements ListIterator
    {

        public boolean hasNext()
        {
            return core.hasNext();
        }

        public Object next()
            throws SAXException, JAXBException
        {
            Object next = core.next();
            try
            {
                return getAdapter().marshal(next);
            }
            catch(Exception e)
            {
                serializer.reportError(null, e);
            }
            return null;
        }

        private final ListIterator core;
        private final XMLSerializer serializer;
        final AdaptedLister this$0;

        public ListIteratorImpl(ListIterator core, XMLSerializer serializer)
        {
            this$0 = AdaptedLister.this;
            super();
            this.core = core;
            this.serializer = serializer;
        }
    }


    AdaptedLister(Lister core, Class adapter)
    {
        this.core = core;
        this.adapter = adapter;
    }

    private XmlAdapter getAdapter()
    {
        return Coordinator._getInstance().getAdapter(adapter);
    }

    public ListIterator iterator(Object prop, XMLSerializer context)
    {
        return new ListIteratorImpl(core.iterator(prop, context), context);
    }

    public Object startPacking(Object bean, Accessor accessor)
        throws AccessorException
    {
        return core.startPacking(bean, accessor);
    }

    public void addToPack(Object pack, Object item)
        throws AccessorException
    {
        Object r;
        try
        {
            r = getAdapter().unmarshal(item);
        }
        catch(Exception e)
        {
            throw new AccessorException(e);
        }
        core.addToPack(pack, r);
    }

    public void endPacking(Object pack, Object bean, Accessor accessor)
        throws AccessorException
    {
        core.endPacking(pack, bean, accessor);
    }

    public void reset(Object bean, Accessor accessor)
        throws AccessorException
    {
        core.reset(bean, accessor);
    }

    private final Lister core;
    private final Class adapter;

}
