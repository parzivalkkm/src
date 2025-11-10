// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerBoolean.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerBoolean extends Lister
{
    static final class BooleanArrayPack
    {

        void add(Boolean b)
        {
            if(buf.length == size)
            {
                boolean nb[] = new boolean[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.booleanValue();
        }

        boolean[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                boolean r[] = new boolean[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        boolean buf[];
        int size;

        BooleanArrayPack()
        {
            buf = new boolean[16];
        }
    }


    private PrimitiveArrayListerBoolean()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Boolean.TYPE, new PrimitiveArrayListerBoolean());
    }

    public ListIterator iterator(final boolean objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Boolean next()
            {
                return Boolean.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final boolean val$objects[];
            final PrimitiveArrayListerBoolean this$0;

            
            {
                this.this$0 = PrimitiveArrayListerBoolean.this;
                objects = aflag;
                super();
                idx = 0;
            }
        }
;
    }

    public BooleanArrayPack startPacking(Object current, Accessor acc)
    {
        return new BooleanArrayPack();
    }

    public void addToPack(BooleanArrayPack objects, Boolean o)
    {
        objects.add(o);
    }

    public void endPacking(BooleanArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new boolean[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((BooleanArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((BooleanArrayPack)obj, (Boolean)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((boolean[])obj, xmlserializer);
    }
}
