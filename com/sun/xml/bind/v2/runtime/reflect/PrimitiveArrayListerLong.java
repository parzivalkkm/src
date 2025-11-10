// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerLong.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerLong extends Lister
{
    static final class LongArrayPack
    {

        void add(Long b)
        {
            if(buf.length == size)
            {
                long nb[] = new long[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.longValue();
        }

        long[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                long r[] = new long[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        long buf[];
        int size;

        LongArrayPack()
        {
            buf = new long[16];
        }
    }


    private PrimitiveArrayListerLong()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Long.TYPE, new PrimitiveArrayListerLong());
    }

    public ListIterator iterator(final long objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Long next()
            {
                return Long.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final long val$objects[];
            final PrimitiveArrayListerLong this$0;

            
            {
                this.this$0 = PrimitiveArrayListerLong.this;
                objects = al;
                super();
                idx = 0;
            }
        }
;
    }

    public LongArrayPack startPacking(Object current, Accessor acc)
    {
        return new LongArrayPack();
    }

    public void addToPack(LongArrayPack objects, Long o)
    {
        objects.add(o);
    }

    public void endPacking(LongArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new long[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((LongArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((LongArrayPack)obj, (Long)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((long[])obj, xmlserializer);
    }
}
