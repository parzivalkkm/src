// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFactoryCollector.java

package org.jfree.xml.factory.objects;

import java.util.ArrayList;
import java.util.Iterator;
import org.jfree.util.ClassComparator;
import org.jfree.util.Configuration;

// Referenced classes of package org.jfree.xml.factory.objects:
//            ClassFactoryImpl, ClassFactory, ObjectDescription

public class ClassFactoryCollector extends ClassFactoryImpl
{

    public ClassFactoryCollector()
    {
        factories = new ArrayList();
    }

    public void addFactory(ClassFactory factory)
    {
        factories.add(factory);
        if(getConfig() != null)
            factory.configure(getConfig());
    }

    public Iterator getFactories()
    {
        return factories.iterator();
    }

    public ObjectDescription getDescriptionForClass(Class c)
    {
        for(int i = 0; i < factories.size(); i++)
        {
            ClassFactory f = (ClassFactory)factories.get(i);
            ObjectDescription od = f.getDescriptionForClass(c);
            if(od != null)
                return od;
        }

        return super.getDescriptionForClass(c);
    }

    public ObjectDescription getSuperClassObjectDescription(Class d, ObjectDescription knownSuperClass)
    {
        for(int i = 0; i < factories.size(); i++)
        {
            ClassFactory f = (ClassFactory)factories.get(i);
            ObjectDescription od = f.getSuperClassObjectDescription(d, knownSuperClass);
            if(od == null)
                continue;
            if(knownSuperClass == null)
            {
                knownSuperClass = od;
                continue;
            }
            if(getComparator().isComparable(knownSuperClass.getObjectClass(), od.getObjectClass()) && getComparator().compare(knownSuperClass.getObjectClass(), od.getObjectClass()) < 0)
                knownSuperClass = od;
        }

        return super.getSuperClassObjectDescription(d, knownSuperClass);
    }

    public Iterator getRegisteredClasses()
    {
        ArrayList list = new ArrayList();
        for(int i = 0; i < factories.size(); i++)
        {
            ClassFactory f = (ClassFactory)factories.get(i);
            for(Iterator iterator = f.getRegisteredClasses(); iterator.hasNext(); list.add(iterator.next()));
        }

        return list.iterator();
    }

    public void configure(Configuration config)
    {
        if(getConfig() != null)
            return;
        super.configure(config);
        ClassFactory od;
        for(Iterator it = factories.iterator(); it.hasNext(); od.configure(config))
            od = (ClassFactory)it.next();

    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof ClassFactoryCollector))
            return false;
        if(!super.equals(o))
            return false;
        ClassFactoryCollector classFactoryCollector = (ClassFactoryCollector)o;
        return factories.equals(classFactoryCollector.factories);
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = 29 * result + factories.hashCode();
        return result;
    }

    private ArrayList factories;
}
