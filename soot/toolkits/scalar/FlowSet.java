// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowSet.java

package soot.toolkits.scalar;

import java.util.Iterator;
import java.util.List;

public interface FlowSet
    extends Iterable
{

    public abstract FlowSet clone();

    public abstract FlowSet emptySet();

    public abstract void copy(FlowSet flowset);

    public abstract void clear();

    public abstract void union(FlowSet flowset);

    public abstract void union(FlowSet flowset, FlowSet flowset1);

    public abstract void intersection(FlowSet flowset);

    public abstract void intersection(FlowSet flowset, FlowSet flowset1);

    public abstract void difference(FlowSet flowset);

    public abstract void difference(FlowSet flowset, FlowSet flowset1);

    public abstract boolean isEmpty();

    public abstract int size();

    public abstract void add(Object obj);

    public abstract void add(Object obj, FlowSet flowset);

    public abstract void remove(Object obj);

    public abstract void remove(Object obj, FlowSet flowset);

    public abstract boolean contains(Object obj);

    public abstract boolean isSubSet(FlowSet flowset);

    public abstract Iterator iterator();

    public abstract List toList();

    public void copyFreshToExisting(FlowSet dest)
    {
        copy(dest);
    }
}
