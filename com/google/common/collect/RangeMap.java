// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RangeMap.java

package com.google.common.collect;

import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            Range

public interface RangeMap
{

    public abstract Object get(Comparable comparable);

    public abstract java.util.Map.Entry getEntry(Comparable comparable);

    public abstract Range span();

    public abstract void put(Range range, Object obj);

    public abstract void putCoalescing(Range range, Object obj);

    public abstract void putAll(RangeMap rangemap);

    public abstract void clear();

    public abstract void remove(Range range);

    public abstract Map asMapOfRanges();

    public abstract Map asDescendingMapOfRanges();

    public abstract RangeMap subRangeMap(Range range);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();
}
