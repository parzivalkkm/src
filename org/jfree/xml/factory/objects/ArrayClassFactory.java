// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayClassFactory.java

package org.jfree.xml.factory.objects;

import java.util.ArrayList;
import java.util.Iterator;
import org.jfree.util.Configuration;

// Referenced classes of package org.jfree.xml.factory.objects:
//            ArrayObjectDescription, ClassFactory, ObjectDescription

public class ArrayClassFactory
    implements ClassFactory
{

    public ArrayClassFactory()
    {
    }

    public ObjectDescription getDescriptionForClass(Class c)
    {
        if(!c.isArray())
            return null;
        else
            return new ArrayObjectDescription(c);
    }

    public ObjectDescription getSuperClassObjectDescription(Class d, ObjectDescription knownSuperClass)
    {
        return null;
    }

    public Iterator getRegisteredClasses()
    {
        ArrayList l = new ArrayList();
        l.add(java.lang.Object[].class);
        return l.iterator();
    }

    public void configure(Configuration configuration)
    {
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        return o instanceof ArrayClassFactory;
    }

    public int hashCode()
    {
        return getClass().hashCode();
    }
}
