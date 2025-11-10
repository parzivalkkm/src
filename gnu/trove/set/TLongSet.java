// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongSet.java

package gnu.trove.set;

import gnu.trove.TLongCollection;
import gnu.trove.iterator.TLongIterator;
import gnu.trove.procedure.TLongProcedure;
import java.util.Collection;

public interface TLongSet
    extends TLongCollection
{

    public abstract long getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(long l);

    public abstract TLongIterator iterator();

    public abstract long[] toArray();

    public abstract long[] toArray(long al[]);

    public abstract boolean add(long l);

    public abstract boolean remove(long l);

    public abstract boolean containsAll(Collection collection);

    public abstract boolean containsAll(TLongCollection tlongcollection);

    public abstract boolean containsAll(long al[]);

    public abstract boolean addAll(Collection collection);

    public abstract boolean addAll(TLongCollection tlongcollection);

    public abstract boolean addAll(long al[]);

    public abstract boolean retainAll(Collection collection);

    public abstract boolean retainAll(TLongCollection tlongcollection);

    public abstract boolean retainAll(long al[]);

    public abstract boolean removeAll(Collection collection);

    public abstract boolean removeAll(TLongCollection tlongcollection);

    public abstract boolean removeAll(long al[]);

    public abstract void clear();

    public abstract boolean forEach(TLongProcedure tlongprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
