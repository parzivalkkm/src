// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompoundOrdering.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

// Referenced classes of package com.google.common.collect:
//            Ordering, Iterables

final class CompoundOrdering extends Ordering
    implements Serializable
{

    CompoundOrdering(Comparator primary, Comparator secondary)
    {
        comparators = (Comparator[])(new Comparator[] {
            primary, secondary
        });
    }

    CompoundOrdering(Iterable comparators)
    {
        this.comparators = (Comparator[])Iterables.toArray(comparators, new Comparator[0]);
    }

    public int compare(Object left, Object right)
    {
        for(int i = 0; i < comparators.length; i++)
        {
            int result = comparators[i].compare(left, right);
            if(result != 0)
                return result;
        }

        return 0;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof CompoundOrdering)
        {
            CompoundOrdering that = (CompoundOrdering)object;
            return Arrays.equals(comparators, that.comparators);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Arrays.hashCode(comparators);
    }

    public String toString()
    {
        return (new StringBuilder()).append("Ordering.compound(").append(Arrays.toString(comparators)).append(")").toString();
    }

    final Comparator comparators[];
    private static final long serialVersionUID = 0L;
}
