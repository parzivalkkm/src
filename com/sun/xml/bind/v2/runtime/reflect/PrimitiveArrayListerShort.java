// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerShort.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerShort extends Lister
{
    static final class ShortArrayPack
    {

        void add(Short b)
        {
            if(buf.length == size)
            {
                short nb[] = new short[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.shortValue();
        }

        short[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                short r[] = new short[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        short buf[];
        int size;

        ShortArrayPack()
        {
            buf = new short[16];
        }
    }


    private PrimitiveArrayListerShort()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Short.TYPE, new PrimitiveArrayListerShort());
    }

    public ListIterator iterator(final short objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Short next()
            {
                return Short.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final short val$objects[];
            final PrimitiveArrayListerShort this$0;

            
            {
                this.this$0 = PrimitiveArrayListerShort.this;
                objects = aword0;
                super();
                idx = 0;
            }
        }
;
    }

    public ShortArrayPack startPacking(Object current, Accessor acc)
    {
        return new ShortArrayPack();
    }

    public void addToPack(ShortArrayPack objects, Short o)
    {
        objects.add(o);
    }

    public void endPacking(ShortArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new short[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((ShortArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((ShortArrayPack)obj, (Short)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((short[])obj, xmlserializer);
    }
}
