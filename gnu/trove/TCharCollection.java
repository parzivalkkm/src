// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharCollection.java

package gnu.trove;

import gnu.trove.iterator.TCharIterator;
import gnu.trove.procedure.TCharProcedure;
import java.util.Collection;

public interface TCharCollection
{

    public abstract char getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(char c);

    public abstract TCharIterator iterator();

    public abstract char[] toArray();

    public abstract char[] toArray(char ac[]);

    public abstract boolean add(char c);

    public abstract boolean remove(char c);

    public abstract boolean containsAll(Collection collection);

    public abstract boolean containsAll(TCharCollection tcharcollection);

    public abstract boolean containsAll(char ac[]);

    public abstract boolean addAll(Collection collection);

    public abstract boolean addAll(TCharCollection tcharcollection);

    public abstract boolean addAll(char ac[]);

    public abstract boolean retainAll(Collection collection);

    public abstract boolean retainAll(TCharCollection tcharcollection);

    public abstract boolean retainAll(char ac[]);

    public abstract boolean removeAll(Collection collection);

    public abstract boolean removeAll(TCharCollection tcharcollection);

    public abstract boolean removeAll(char ac[]);

    public abstract void clear();

    public abstract boolean forEach(TCharProcedure tcharprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public static final long serialVersionUID = 1L;
}
