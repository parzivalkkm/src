// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteCollection.java

package gnu.trove;

import gnu.trove.iterator.TByteIterator;
import gnu.trove.procedure.TByteProcedure;
import java.util.Collection;

public interface TByteCollection
{

    public abstract byte getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(byte byte0);

    public abstract TByteIterator iterator();

    public abstract byte[] toArray();

    public abstract byte[] toArray(byte abyte0[]);

    public abstract boolean add(byte byte0);

    public abstract boolean remove(byte byte0);

    public abstract boolean containsAll(Collection collection);

    public abstract boolean containsAll(TByteCollection tbytecollection);

    public abstract boolean containsAll(byte abyte0[]);

    public abstract boolean addAll(Collection collection);

    public abstract boolean addAll(TByteCollection tbytecollection);

    public abstract boolean addAll(byte abyte0[]);

    public abstract boolean retainAll(Collection collection);

    public abstract boolean retainAll(TByteCollection tbytecollection);

    public abstract boolean retainAll(byte abyte0[]);

    public abstract boolean removeAll(Collection collection);

    public abstract boolean removeAll(TByteCollection tbytecollection);

    public abstract boolean removeAll(byte abyte0[]);

    public abstract void clear();

    public abstract boolean forEach(TByteProcedure tbyteprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public static final long serialVersionUID = 1L;
}
