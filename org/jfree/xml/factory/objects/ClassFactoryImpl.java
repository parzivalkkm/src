// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFactoryImpl.java

package org.jfree.xml.factory.objects;

import java.util.*;
import org.jfree.util.ClassComparator;
import org.jfree.util.Configuration;

// Referenced classes of package org.jfree.xml.factory.objects:
//            ObjectDescription, ClassFactory

public abstract class ClassFactoryImpl
    implements ClassFactory
{

    public ClassFactoryImpl()
    {
        classes = new HashMap();
        comparator = new ClassComparator();
    }

    public ClassComparator getComparator()
    {
        return comparator;
    }

    public ObjectDescription getDescriptionForClass(Class c)
    {
        ObjectDescription od = (ObjectDescription)classes.get(c);
        if(od == null)
            return null;
        else
            return od.getInstance();
    }

    public ObjectDescription getSuperClassObjectDescription(Class d, ObjectDescription knownSuperClass)
    {
        if(d == null)
            throw new NullPointerException("Description class must not be null.");
        Iterator iterator = classes.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Class keyClass = (Class)iterator.next();
            if(keyClass.isAssignableFrom(d))
            {
                ObjectDescription od = (ObjectDescription)classes.get(keyClass);
                if(knownSuperClass == null)
                    knownSuperClass = od;
                else
                if(comparator.isComparable(knownSuperClass.getObjectClass(), od.getObjectClass()) && comparator.compare(knownSuperClass.getObjectClass(), od.getObjectClass()) < 0)
                    knownSuperClass = od;
            }
        } while(true);
        if(knownSuperClass == null)
            return null;
        else
            return knownSuperClass.getInstance();
    }

    protected void registerClass(Class key, ObjectDescription od)
    {
        classes.put(key, od);
        if(config != null)
            od.configure(config);
    }

    public Iterator getRegisteredClasses()
    {
        return classes.keySet().iterator();
    }

    public void configure(Configuration config)
    {
        if(config == null)
            throw new NullPointerException("The given configuration is null");
        if(this.config != null)
            return;
        this.config = config;
        ObjectDescription od;
        for(Iterator it = classes.values().iterator(); it.hasNext(); od.configure(config))
            od = (ObjectDescription)it.next();

    }

    public Configuration getConfig()
    {
        return config;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof ClassFactoryImpl))
            return false;
        ClassFactoryImpl classFactory = (ClassFactoryImpl)o;
        return classes.equals(classFactory.classes);
    }

    public int hashCode()
    {
        return classes.hashCode();
    }

    private HashMap classes;
    private ClassComparator comparator;
    private Configuration config;
}
