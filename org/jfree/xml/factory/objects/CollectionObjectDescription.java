// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionObjectDescription.java

package org.jfree.xml.factory.objects;

import java.util.*;
import org.jfree.util.Log;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class CollectionObjectDescription extends AbstractObjectDescription
{

    public CollectionObjectDescription(Class c)
    {
        super(c);
        if(!(java.util.Collection.class).isAssignableFrom(c))
            throw new ClassCastException("The given class is no Collection instance");
        else
            return;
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
            return java.lang.Object.class;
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

    public Object createObject()
    {
        Collection l;
        l = (Collection)getObjectClass().newInstance();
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
        return l;
        Exception ie;
        ie;
        Log.warn("Unable to instantiate Object", ie);
        return null;
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(o == null)
            throw new NullPointerException("Given object is null");
        Class c = getObjectClass();
        if(!c.isInstance(o))
            throw new ObjectFactoryException("Object is no instance of " + c + "(is " + o.getClass() + ")");
        Collection l = (Collection)o;
        Iterator it = l.iterator();
        for(int counter = 0; it.hasNext(); counter++)
        {
            Object ob = it.next();
            setParameter(String.valueOf(counter), ob);
        }

    }
}
