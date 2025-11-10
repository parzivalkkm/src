// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerByte.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerByte extends Lister
{
    static final class ByteArrayPack
    {

        void add(Byte b)
        {
            if(buf.length == size)
            {
                byte nb[] = new byte[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.byteValue();
        }

        byte[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                byte r[] = new byte[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        byte buf[];
        int size;

        ByteArrayPack()
        {
            buf = new byte[16];
        }
    }


    private PrimitiveArrayListerByte()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Byte.TYPE, new PrimitiveArrayListerByte());
    }

    public ListIterator iterator(final byte objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Byte next()
            {
                return Byte.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final byte val$objects[];
            final PrimitiveArrayListerByte this$0;

            
            {
                this.this$0 = PrimitiveArrayListerByte.this;
                objects = abyte0;
                super();
                idx = 0;
            }
        }
;
    }

    public ByteArrayPack startPacking(Object current, Accessor acc)
    {
        return new ByteArrayPack();
    }

    public void addToPack(ByteArrayPack objects, Byte o)
    {
        objects.add(o);
    }

    public void endPacking(ByteArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new byte[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((ByteArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((ByteArrayPack)obj, (Byte)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((byte[])obj, xmlserializer);
    }
}
