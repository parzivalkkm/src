// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntCollection.java

package gnu.trove;

import gnu.trove.iterator.TIntIterator;
import gnu.trove.procedure.TIntProcedure;
import java.util.Collection;

public interface TIntCollection
{

    public abstract int getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(int i);

    public abstract TIntIterator iterator();

    public abstract int[] toArray();

    public abstract int[] toArray(int ai[]);

    public abstract boolean add(int i);

    public abstract boolean remove(int i);

    public abstract boolean containsAll(Collection collection);

    public abstract boolean containsAll(TIntCollection tintcollection);

    public abstract boolean containsAll(int ai[]);

    public abstract boolean addAll(Collection collection);

    public abstract boolean addAll(TIntCollection tintcollection);

    public abstract boolean addAll(int ai[]);

    public abstract boolean retainAll(Collection collection);

    public abstract boolean retainAll(TIntCollection tintcollection);

    public abstract boolean retainAll(int ai[]);

    public abstract boolean removeAll(Collection collection);

    public abstract boolean removeAll(TIntCollection tintcollection);

    public abstract boolean removeAll(int ai[]);

    public abstract void clear();

    public abstract boolean forEach(TIntProcedure tintprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public static final long serialVersionUID = 1L;
}
