// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CartesianList.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableList

final class CartesianList extends AbstractList
    implements RandomAccess
{

    static List create(List lists)
    {
        ImmutableList.Builder axesBuilder = new ImmutableList.Builder(lists.size());
        List copy;
        for(Iterator iterator = lists.iterator(); iterator.hasNext(); axesBuilder.add(copy))
        {
            List list = (List)iterator.next();
            copy = ImmutableList.copyOf(list);
            if(copy.isEmpty())
                return ImmutableList.of();
        }

        return new CartesianList(axesBuilder.build());
    }

    CartesianList(ImmutableList axes)
    {
        this.axes = axes;
        int axesSizeProduct[] = new int[axes.size() + 1];
        axesSizeProduct[axes.size()] = 1;
        try
        {
            for(int i = axes.size() - 1; i >= 0; i--)
                axesSizeProduct[i] = IntMath.checkedMultiply(axesSizeProduct[i + 1], ((List)axes.get(i)).size());

        }
        catch(ArithmeticException e)
        {
            throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
        }
        this.axesSizeProduct = axesSizeProduct;
    }

    private int getAxisIndexForProductIndex(int index, int axis)
    {
        return (index / axesSizeProduct[axis + 1]) % ((List)axes.get(axis)).size();
    }

    public int indexOf(Object o)
    {
        if(!(o instanceof List))
            return -1;
        List list = (List)o;
        if(list.size() != axes.size())
            return -1;
        ListIterator itr = list.listIterator();
        int computedIndex;
        int axisIndex;
        int elemIndex;
        for(computedIndex = 0; itr.hasNext(); computedIndex += elemIndex * axesSizeProduct[axisIndex + 1])
        {
            axisIndex = itr.nextIndex();
            elemIndex = ((List)axes.get(axisIndex)).indexOf(itr.next());
            if(elemIndex == -1)
                return -1;
        }

        return computedIndex;
    }

    public ImmutableList get(final int index)
    {
        Preconditions.checkElementIndex(index, size());
        return new ImmutableList() {

            public int size()
            {
                return axes.size();
            }

            public Object get(int axis)
            {
                Preconditions.checkElementIndex(axis, size());
                int axisIndex = getAxisIndexForProductIndex(index, axis);
                return ((List)axes.get(axis)).get(axisIndex);
            }

            boolean isPartialView()
            {
                return true;
            }

            final int val$index;
            final CartesianList this$0;

            
            {
                this.this$0 = CartesianList.this;
                index = i;
                super();
            }
        }
;
    }

    public int size()
    {
        return axesSizeProduct[0];
    }

    public boolean contains(Object o)
    {
        return indexOf(o) != -1;
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private final transient ImmutableList axes;
    private final transient int axesSizeProduct[];


}
