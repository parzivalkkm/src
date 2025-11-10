// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyedValueComparator.java

package org.jfree.data;

import java.util.Comparator;
import org.jfree.util.SortOrder;

// Referenced classes of package org.jfree.data:
//            KeyedValue, KeyedValueComparatorType

public class KeyedValueComparator
    implements Comparator
{

    public KeyedValueComparator(KeyedValueComparatorType type, SortOrder order)
    {
        if(order == null)
        {
            throw new IllegalArgumentException("Null 'order' argument.");
        } else
        {
            this.type = type;
            this.order = order;
            return;
        }
    }

    public KeyedValueComparatorType getType()
    {
        return type;
    }

    public SortOrder getOrder()
    {
        return order;
    }

    public int compare(Object o1, Object o2)
    {
        if(o2 == null)
            return -1;
        if(o1 == null)
            return 1;
        KeyedValue kv1 = (KeyedValue)o1;
        KeyedValue kv2 = (KeyedValue)o2;
        int result;
        if(type == KeyedValueComparatorType.BY_KEY)
        {
            if(order.equals(SortOrder.ASCENDING))
                result = kv1.getKey().compareTo(kv2.getKey());
            else
            if(order.equals(SortOrder.DESCENDING))
                result = kv2.getKey().compareTo(kv1.getKey());
            else
                throw new IllegalArgumentException("Unrecognised sort order.");
        } else
        if(type == KeyedValueComparatorType.BY_VALUE)
        {
            Number n1 = kv1.getValue();
            Number n2 = kv2.getValue();
            if(n2 == null)
                return -1;
            if(n1 == null)
                return 1;
            double d1 = n1.doubleValue();
            double d2 = n2.doubleValue();
            if(order.equals(SortOrder.ASCENDING))
            {
                if(d1 > d2)
                    result = 1;
                else
                if(d1 < d2)
                    result = -1;
                else
                    result = 0;
            } else
            if(order.equals(SortOrder.DESCENDING))
            {
                if(d1 > d2)
                    result = -1;
                else
                if(d1 < d2)
                    result = 1;
                else
                    result = 0;
            } else
            {
                throw new IllegalArgumentException("Unrecognised sort order.");
            }
        } else
        {
            throw new IllegalArgumentException("Unrecognised type.");
        }
        return result;
    }

    private KeyedValueComparatorType type;
    private SortOrder order;
}
