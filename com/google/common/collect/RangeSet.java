// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RangeSet.java

package com.google.common.collect;

import java.util.Set;

// Referenced classes of package com.google.common.collect:
//            Range

public interface RangeSet
{

    public abstract boolean contains(Comparable comparable);

    public abstract Range rangeContaining(Comparable comparable);

    public abstract boolean intersects(Range range);

    public abstract boolean encloses(Range range);

    public abstract boolean enclosesAll(RangeSet rangeset);

    public abstract boolean enclosesAll(Iterable iterable);

    public abstract boolean isEmpty();

    public abstract Range span();

    public abstract Set asRanges();

    public abstract Set asDescendingSetOfRanges();

    public abstract RangeSet complement();

    public abstract RangeSet subRangeSet(Range range);

    public abstract void add(Range range);

    public abstract void remove(Range range);

    public abstract void clear();

    public abstract void addAll(RangeSet rangeset);

    public abstract void addAll(Iterable iterable);

    public abstract void removeAll(RangeSet rangeset);

    public abstract void removeAll(Iterable iterable);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();
}
