// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerInteger.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerInteger extends Lister
{
    static final class IntegerArrayPack
    {

        void add(Integer b)
        {
            if(buf.length == size)
            {
                int nb[] = new int[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.intValue();
        }

        int[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                int r[] = new int[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        int buf[];
        int size;

        IntegerArrayPack()
        {
            buf = new int[16];
        }
    }


    private PrimitiveArrayListerInteger()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Integer.TYPE, new PrimitiveArrayListerInteger());
    }

    public ListIterator iterator(final int objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Integer next()
            {
                return Integer.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final int val$objects[];
            final PrimitiveArrayListerInteger this$0;

            
            {
                this.this$0 = PrimitiveArrayListerInteger.this;
                objects = ai;
                super();
                idx = 0;
            }
        }
;
    }

    public IntegerArrayPack startPacking(Object current, Accessor acc)
    {
        return new IntegerArrayPack();
    }

    public void addToPack(IntegerArrayPack objects, Integer o)
    {
        objects.add(o);
    }

    public void endPacking(IntegerArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new int[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((IntegerArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((IntegerArrayPack)obj, (Integer)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((int[])obj, xmlserializer);
    }
}
