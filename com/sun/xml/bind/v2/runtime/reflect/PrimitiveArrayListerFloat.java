// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerFloat.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerFloat extends Lister
{
    static final class FloatArrayPack
    {

        void add(Float b)
        {
            if(buf.length == size)
            {
                float nb[] = new float[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.floatValue();
        }

        float[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                float r[] = new float[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        float buf[];
        int size;

        FloatArrayPack()
        {
            buf = new float[16];
        }
    }


    private PrimitiveArrayListerFloat()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Float.TYPE, new PrimitiveArrayListerFloat());
    }

    public ListIterator iterator(final float objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Float next()
            {
                return Float.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final float val$objects[];
            final PrimitiveArrayListerFloat this$0;

            
            {
                this.this$0 = PrimitiveArrayListerFloat.this;
                objects = af;
                super();
                idx = 0;
            }
        }
;
    }

    public FloatArrayPack startPacking(Object current, Accessor acc)
    {
        return new FloatArrayPack();
    }

    public void addToPack(FloatArrayPack objects, Float o)
    {
        objects.add(o);
    }

    public void endPacking(FloatArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new float[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((FloatArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((FloatArrayPack)obj, (Float)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((float[])obj, xmlserializer);
    }
}
