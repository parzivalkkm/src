// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerDouble.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerDouble extends Lister
{
    static final class DoubleArrayPack
    {

        void add(Double b)
        {
            if(buf.length == size)
            {
                double nb[] = new double[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.doubleValue();
        }

        double[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                double r[] = new double[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        double buf[];
        int size;

        DoubleArrayPack()
        {
            buf = new double[16];
        }
    }


    private PrimitiveArrayListerDouble()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Double.TYPE, new PrimitiveArrayListerDouble());
    }

    public ListIterator iterator(final double objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Double next()
            {
                return Double.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final double val$objects[];
            final PrimitiveArrayListerDouble this$0;

            
            {
                this.this$0 = PrimitiveArrayListerDouble.this;
                objects = ad;
                super();
                idx = 0;
            }
        }
;
    }

    public DoubleArrayPack startPacking(Object current, Accessor acc)
    {
        return new DoubleArrayPack();
    }

    public void addToPack(DoubleArrayPack objects, Double o)
    {
        objects.add(o);
    }

    public void endPacking(DoubleArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new double[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((DoubleArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((DoubleArrayPack)obj, (Double)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((double[])obj, xmlserializer);
    }
}
