// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleSet.java

package gnu.trove.set;

import gnu.trove.TDoubleCollection;
import gnu.trove.iterator.TDoubleIterator;
import gnu.trove.procedure.TDoubleProcedure;
import java.util.Collection;

public interface TDoubleSet
    extends TDoubleCollection
{

    public abstract double getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(double d);

    public abstract TDoubleIterator iterator();

    public abstract double[] toArray();

    public abstract double[] toArray(double ad[]);

    public abstract boolean add(double d);

    public abstract boolean remove(double d);

    public abstract boolean containsAll(Collection collection);

    public abstract boolean containsAll(TDoubleCollection tdoublecollection);

    public abstract boolean containsAll(double ad[]);

    public abstract boolean addAll(Collection collection);

    public abstract boolean addAll(TDoubleCollection tdoublecollection);

    public abstract boolean addAll(double ad[]);

    public abstract boolean retainAll(Collection collection);

    public abstract boolean retainAll(TDoubleCollection tdoublecollection);

    public abstract boolean retainAll(double ad[]);

    public abstract boolean removeAll(Collection collection);

    public abstract boolean removeAll(TDoubleCollection tdoublecollection);

    public abstract boolean removeAll(double ad[]);

    public abstract void clear();

    public abstract boolean forEach(TDoubleProcedure tdoubleprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
