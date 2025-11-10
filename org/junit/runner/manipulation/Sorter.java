// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sorter.java

package org.junit.runner.manipulation;

import java.util.Comparator;
import org.junit.runner.Description;

// Referenced classes of package org.junit.runner.manipulation:
//            Sortable

public class Sorter
    implements Comparator
{

    public Sorter(Comparator comparator)
    {
        this.comparator = comparator;
    }

    public void apply(Object object)
    {
        if(object instanceof Sortable)
        {
            Sortable sortable = (Sortable)object;
            sortable.sort(this);
        }
    }

    public int compare(Description o1, Description o2)
    {
        return comparator.compare(o1, o2);
    }

    public volatile int compare(Object x0, Object x1)
    {
        return compare((Description)x0, (Description)x1);
    }

    public static final Sorter NULL = new Sorter(new Comparator() {

        public int compare(Description o1, Description o2)
        {
            return 0;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Description)x0, (Description)x1);
        }

    }
);
    private final Comparator comparator;

}
