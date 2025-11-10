// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllEqualOrdering.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

// Referenced classes of package com.google.common.collect:
//            Ordering, Lists, ImmutableList

final class AllEqualOrdering extends Ordering
    implements Serializable
{

    AllEqualOrdering()
    {
    }

    public int compare(Object left, Object right)
    {
        return 0;
    }

    public List sortedCopy(Iterable iterable)
    {
        return Lists.newArrayList(iterable);
    }

    public ImmutableList immutableSortedCopy(Iterable iterable)
    {
        return ImmutableList.copyOf(iterable);
    }

    public Ordering reverse()
    {
        return this;
    }

    private Object readResolve()
    {
        return INSTANCE;
    }

    public String toString()
    {
        return "Ordering.allEqual()";
    }

    static final AllEqualOrdering INSTANCE = new AllEqualOrdering();
    private static final long serialVersionUID = 0L;

}
