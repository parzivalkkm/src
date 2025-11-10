// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementOrder.java

package com.google.common.graph;

import com.google.common.base.*;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import java.util.Comparator;
import java.util.Map;

public final class ElementOrder
{
    public static final class Type extends Enum
    {

        public static Type[] values()
        {
            return (Type[])$VALUES.clone();
        }

        public static Type valueOf(String name)
        {
            return (Type)Enum.valueOf(com/google/common/graph/ElementOrder$Type, name);
        }

        public static final Type UNORDERED;
        public static final Type INSERTION;
        public static final Type SORTED;
        private static final Type $VALUES[];

        static 
        {
            UNORDERED = new Type("UNORDERED", 0);
            INSERTION = new Type("INSERTION", 1);
            SORTED = new Type("SORTED", 2);
            $VALUES = (new Type[] {
                UNORDERED, INSERTION, SORTED
            });
        }

        private Type(String s, int i)
        {
            super(s, i);
        }
    }


    private ElementOrder(Type type, Comparator comparator)
    {
        this.type = (Type)Preconditions.checkNotNull(type);
        this.comparator = comparator;
        Preconditions.checkState((type == Type.SORTED) == (comparator != null));
    }

    public static ElementOrder unordered()
    {
        return new ElementOrder(Type.UNORDERED, null);
    }

    public static ElementOrder insertion()
    {
        return new ElementOrder(Type.INSERTION, null);
    }

    public static ElementOrder natural()
    {
        return new ElementOrder(Type.SORTED, Ordering.natural());
    }

    public static ElementOrder sorted(Comparator comparator)
    {
        return new ElementOrder(Type.SORTED, comparator);
    }

    public Type type()
    {
        return type;
    }

    public Comparator comparator()
    {
        if(comparator != null)
            return comparator;
        else
            throw new UnsupportedOperationException("This ordering does not define a comparator.");
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ElementOrder))
        {
            return false;
        } else
        {
            ElementOrder other = (ElementOrder)obj;
            return type == other.type && Objects.equal(comparator, other.comparator);
        }
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            type, comparator
        });
    }

    public String toString()
    {
        com.google.common.base.MoreObjects.ToStringHelper helper = MoreObjects.toStringHelper(this).add("type", type);
        if(comparator != null)
            helper.add("comparator", comparator);
        return helper.toString();
    }

    Map createMap(int expectedSize)
    {
        static class _cls1
        {

            static final int $SwitchMap$com$google$common$graph$ElementOrder$Type[];

            static 
            {
                $SwitchMap$com$google$common$graph$ElementOrder$Type = new int[Type.values().length];
                try
                {
                    $SwitchMap$com$google$common$graph$ElementOrder$Type[Type.UNORDERED.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$common$graph$ElementOrder$Type[Type.INSERTION.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$common$graph$ElementOrder$Type[Type.SORTED.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.common.graph.ElementOrder.Type[type.ordinal()])
        {
        case 1: // '\001'
            return Maps.newHashMapWithExpectedSize(expectedSize);

        case 2: // '\002'
            return Maps.newLinkedHashMapWithExpectedSize(expectedSize);

        case 3: // '\003'
            return Maps.newTreeMap(comparator());
        }
        throw new AssertionError();
    }

    ElementOrder cast()
    {
        return this;
    }

    private final Type type;
    private final Comparator comparator;
}
