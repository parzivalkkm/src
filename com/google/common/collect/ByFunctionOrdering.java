// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByFunctionOrdering.java

package com.google.common.collect;

import com.google.common.base.*;
import java.io.Serializable;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class ByFunctionOrdering extends Ordering
    implements Serializable
{

    ByFunctionOrdering(Function function, Ordering ordering)
    {
        this.function = (Function)Preconditions.checkNotNull(function);
        this.ordering = (Ordering)Preconditions.checkNotNull(ordering);
    }

    public int compare(Object left, Object right)
    {
        return ordering.compare(function.apply(left), function.apply(right));
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof ByFunctionOrdering)
        {
            ByFunctionOrdering that = (ByFunctionOrdering)object;
            return function.equals(that.function) && ordering.equals(that.ordering);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            function, ordering
        });
    }

    public String toString()
    {
        return (new StringBuilder()).append(ordering).append(".onResultOf(").append(function).append(")").toString();
    }

    final Function function;
    final Ordering ordering;
    private static final long serialVersionUID = 0L;
}
