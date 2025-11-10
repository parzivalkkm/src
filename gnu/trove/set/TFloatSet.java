// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatSet.java

package gnu.trove.set;

import gnu.trove.TFloatCollection;
import gnu.trove.iterator.TFloatIterator;
import gnu.trove.procedure.TFloatProcedure;
import java.util.Collection;

public interface TFloatSet
    extends TFloatCollection
{

    public abstract float getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(float f);

    public abstract TFloatIterator iterator();

    public abstract float[] toArray();

    public abstract float[] toArray(float af[]);

    public abstract boolean add(float f);

    public abstract boolean remove(float f);

    public abstract boolean containsAll(Collection collection);

    public abstract boolean containsAll(TFloatCollection tfloatcollection);

    public abstract boolean containsAll(float af[]);

    public abstract boolean addAll(Collection collection);

    public abstract boolean addAll(TFloatCollection tfloatcollection);

    public abstract boolean addAll(float af[]);

    public abstract boolean retainAll(Collection collection);

    public abstract boolean retainAll(TFloatCollection tfloatcollection);

    public abstract boolean retainAll(float af[]);

    public abstract boolean removeAll(Collection collection);

    public abstract boolean removeAll(TFloatCollection tfloatcollection);

    public abstract boolean removeAll(float af[]);

    public abstract void clear();

    public abstract boolean forEach(TFloatProcedure tfloatprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
