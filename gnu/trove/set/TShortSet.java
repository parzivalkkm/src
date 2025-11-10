// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortSet.java

package gnu.trove.set;

import gnu.trove.TShortCollection;
import gnu.trove.iterator.TShortIterator;
import gnu.trove.procedure.TShortProcedure;
import java.util.Collection;

public interface TShortSet
    extends TShortCollection
{

    public abstract short getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(short word0);

    public abstract TShortIterator iterator();

    public abstract short[] toArray();

    public abstract short[] toArray(short aword0[]);

    public abstract boolean add(short word0);

    public abstract boolean remove(short word0);

    public abstract boolean containsAll(Collection collection);

    public abstract boolean containsAll(TShortCollection tshortcollection);

    public abstract boolean containsAll(short aword0[]);

    public abstract boolean addAll(Collection collection);

    public abstract boolean addAll(TShortCollection tshortcollection);

    public abstract boolean addAll(short aword0[]);

    public abstract boolean retainAll(Collection collection);

    public abstract boolean retainAll(TShortCollection tshortcollection);

    public abstract boolean retainAll(short aword0[]);

    public abstract boolean removeAll(Collection collection);

    public abstract boolean removeAll(TShortCollection tshortcollection);

    public abstract boolean removeAll(short aword0[]);

    public abstract void clear();

    public abstract boolean forEach(TShortProcedure tshortprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
