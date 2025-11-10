// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodSorter.java

package org.junit.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

public class MethodSorter
{

    public static Method[] getDeclaredMethods(Class clazz)
    {
        Comparator comparator = getSorter((FixMethodOrder)clazz.getAnnotation(org/junit/FixMethodOrder));
        Method methods[] = clazz.getDeclaredMethods();
        if(comparator != null)
            Arrays.sort(methods, comparator);
        return methods;
    }

    private MethodSorter()
    {
    }

    private static Comparator getSorter(FixMethodOrder fixMethodOrder)
    {
        if(fixMethodOrder == null)
            return DEFAULT;
        else
            return fixMethodOrder.value().getComparator();
    }

    public static final Comparator DEFAULT = new Comparator() {

        public int compare(Method m1, Method m2)
        {
            int i1 = m1.getName().hashCode();
            int i2 = m2.getName().hashCode();
            if(i1 != i2)
                return i1 >= i2 ? 1 : -1;
            else
                return MethodSorter.NAME_ASCENDING.compare(m1, m2);
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Method)x0, (Method)x1);
        }

    }
;
    public static final Comparator NAME_ASCENDING = new Comparator() {

        public int compare(Method m1, Method m2)
        {
            int comparison = m1.getName().compareTo(m2.getName());
            if(comparison != 0)
                return comparison;
            else
                return m1.toString().compareTo(m2.toString());
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Method)x0, (Method)x1);
        }

    }
;

}
