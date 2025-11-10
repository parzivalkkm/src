// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexSetComparator.java

package soot.dava.toolkits.base.finders;

import java.util.Comparator;
import java.util.TreeSet;

class IndexSetComparator
    implements Comparator
{

    IndexSetComparator()
    {
    }

    public int compare(Object o1, Object o2)
    {
        if(o1 == o2)
            return 0;
        o1 = ((TreeSet)o1).last();
        o2 = ((TreeSet)o2).last();
        if(o1 instanceof String)
            return 1;
        if(o2 instanceof String)
            return -1;
        else
            return ((Integer)o1).intValue() - ((Integer)o2).intValue();
    }

    public boolean equals(Object o)
    {
        return o instanceof IndexSetComparator;
    }
}
