// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExplicitOrdering.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

// Referenced classes of package com.google.common.collect:
//            Ordering, Maps, ImmutableMap

final class ExplicitOrdering extends Ordering
    implements Serializable
{

    ExplicitOrdering(List valuesInOrder)
    {
        this(Maps.indexMap(valuesInOrder));
    }

    ExplicitOrdering(ImmutableMap rankMap)
    {
        this.rankMap = rankMap;
    }

    public int compare(Object left, Object right)
    {
        return rank(left) - rank(right);
    }

    private int rank(Object value)
    {
        Integer rank = (Integer)rankMap.get(value);
        if(rank == null)
            throw new Ordering.IncomparableValueException(value);
        else
            return rank.intValue();
    }

    public boolean equals(Object object)
    {
        if(object instanceof ExplicitOrdering)
        {
            ExplicitOrdering that = (ExplicitOrdering)object;
            return rankMap.equals(that.rankMap);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return rankMap.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("Ordering.explicit(").append(rankMap.keySet()).append(")").toString();
    }

    final ImmutableMap rankMap;
    private static final long serialVersionUID = 0L;
}
