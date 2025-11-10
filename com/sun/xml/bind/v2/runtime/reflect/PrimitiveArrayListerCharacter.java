// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveArrayListerCharacter.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.util.Map;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            Lister, Accessor, ListIterator

final class PrimitiveArrayListerCharacter extends Lister
{
    static final class CharacterArrayPack
    {

        void add(Character b)
        {
            if(buf.length == size)
            {
                char nb[] = new char[buf.length * 2];
                System.arraycopy(buf, 0, nb, 0, buf.length);
                buf = nb;
            }
            if(b != null)
                buf[size++] = b.charValue();
        }

        char[] build()
        {
            if(buf.length == size)
            {
                return buf;
            } else
            {
                char r[] = new char[size];
                System.arraycopy(buf, 0, r, 0, size);
                return r;
            }
        }

        char buf[];
        int size;

        CharacterArrayPack()
        {
            buf = new char[16];
        }
    }


    private PrimitiveArrayListerCharacter()
    {
    }

    static void register()
    {
        Lister.primitiveArrayListers.put(Character.TYPE, new PrimitiveArrayListerCharacter());
    }

    public ListIterator iterator(final char objects[], XMLSerializer context)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return idx < objects.length;
            }

            public Character next()
            {
                return Character.valueOf(objects[idx++]);
            }

            public volatile Object next()
                throws SAXException, JAXBException
            {
                return next();
            }

            int idx;
            final char val$objects[];
            final PrimitiveArrayListerCharacter this$0;

            
            {
                this.this$0 = PrimitiveArrayListerCharacter.this;
                objects = ac;
                super();
                idx = 0;
            }
        }
;
    }

    public CharacterArrayPack startPacking(Object current, Accessor acc)
    {
        return new CharacterArrayPack();
    }

    public void addToPack(CharacterArrayPack objects, Character o)
    {
        objects.add(o);
    }

    public void endPacking(CharacterArrayPack pack, Object bean, Accessor acc)
        throws AccessorException
    {
        acc.set(bean, pack.build());
    }

    public void reset(Object o, Accessor acc)
        throws AccessorException
    {
        acc.set(o, new char[0]);
    }

    public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException
    {
        endPacking((CharacterArrayPack)obj, obj1, accessor);
    }

    public volatile void addToPack(Object obj, Object obj1)
        throws AccessorException
    {
        addToPack((CharacterArrayPack)obj, (Character)obj1);
    }

    public volatile Object startPacking(Object obj, Accessor accessor)
        throws AccessorException
    {
        return startPacking(obj, accessor);
    }

    public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
    {
        return iterator((char[])obj, xmlserializer);
    }
}
