// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayObjectDescription.java

package org.jfree.xml.factory.objects;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import org.jfree.util.Log;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException, ObjectDescription

public class ArrayObjectDescription extends AbstractObjectDescription
{

    public ArrayObjectDescription(Class c)
    {
        super(c);
        if(!c.isArray())
            throw new IllegalArgumentException("Need an array class");
        else
            return;
    }

    public Object createObject()
    {
        Integer size;
        Object o;
        size = (Integer)getParameter("size");
        if(size != null)
            break MISSING_BLOCK_LABEL_116;
        ArrayList l = new ArrayList();
        int counter = 0;
        do
        {
            if(getParameterDefinition(String.valueOf(counter)) == null)
                break;
            Object value = getParameter(String.valueOf(counter));
            if(value == null)
                break;
            l.add(value);
            counter++;
        } while(true);
        o = Array.newInstance(getObjectClass().getComponentType(), l.size());
        for(int i = 0; i < l.size(); i++)
            Array.set(o, i, l.get(i));

        return o;
        Object o;
        o = Array.newInstance(getObjectClass().getComponentType(), size.intValue());
        for(int i = 0; i < size.intValue(); i++)
            Array.set(o, i, getParameter(String.valueOf(i)));

        return o;
        Exception ie;
        ie;
        Log.warn("Unable to instantiate Object", ie);
        return null;
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(o == null)
            throw new ObjectFactoryException("Given object is null.");
        if(!o.getClass().isArray())
            throw new ObjectFactoryException("Given object is no array");
        if(!getObjectClass().isAssignableFrom(o.getClass()))
            throw new ObjectFactoryException("Given object is incompatible with base class");
        int size = Array.getLength(o);
        setParameter("size", new Integer(size));
        for(int i = 0; i < size; i++)
            setParameter(String.valueOf(i), Array.get(o, i));

    }

    private int parseParameterName(String name)
    {
        return Integer.parseInt(name);
        Exception e;
        e;
        return -1;
    }

    public Class getParameterDefinition(String name)
    {
        if(name.equals("size"))
            return Integer.TYPE;
        int par = parseParameterName(name);
        if(par < 0)
            return null;
        else
            return getObjectClass().getComponentType();
    }

    public Iterator getParameterNames()
    {
        Integer size = (Integer)getParameter("size");
        if(size == null)
            return getDefinedParameterNames();
        ArrayList l = new ArrayList();
        l.add("size");
        for(int i = 0; i < size.intValue(); i++)
            l.add(String.valueOf(i));

        return l.iterator();
    }

    public ObjectDescription getInstance()
    {
        return new ArrayObjectDescription(getObjectClass());
    }
}
