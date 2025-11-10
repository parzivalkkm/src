// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassComparator.java

package org.jfree.xml.factory.objects;

import java.io.Serializable;
import java.util.Comparator;

/**
 * @deprecated Class ClassComparator is deprecated
 */

public class ClassComparator
    implements Comparator, Serializable
{

    public ClassComparator()
    {
    }

    public int compare(Object o1, Object o2)
    {
        Class c1 = (Class)o1;
        Class c2 = (Class)o2;
        if(c1.equals(o2))
            return 0;
        if(c1.isAssignableFrom(c2))
            return -1;
        if(!c2.isAssignableFrom(c2))
            throw new IllegalArgumentException("The classes share no relation");
        else
            return 1;
    }

    public boolean isComparable(Class c1, Class c2)
    {
        return c1.isAssignableFrom(c2) || c2.isAssignableFrom(c1);
    }
}
