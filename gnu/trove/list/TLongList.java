// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongList.java

package gnu.trove.list;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.procedure.TLongProcedure;
import java.util.Random;

public interface TLongList
    extends TLongCollection
{

    public abstract long getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean add(long l);

    public abstract void add(long al[]);

    public abstract void add(long al[], int i, int j);

    public abstract void insert(int i, long l);

    public abstract void insert(int i, long al[]);

    public abstract void insert(int i, long al[], int j, int k);

    public abstract long get(int i);

    public abstract long set(int i, long l);

    public abstract void set(int i, long al[]);

    public abstract void set(int i, long al[], int j, int k);

    public abstract long replace(int i, long l);

    public abstract void clear();

    public abstract boolean remove(long l);

    public abstract long removeAt(int i);

    public abstract void remove(int i, int j);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract void reverse();

    public abstract void reverse(int i, int j);

    public abstract void shuffle(Random random);

    public abstract TLongList subList(int i, int j);

    public abstract long[] toArray();

    public abstract long[] toArray(int i, int j);

    public abstract long[] toArray(long al[]);

    public abstract long[] toArray(long al[], int i, int j);

    public abstract long[] toArray(long al[], int i, int j, int k);

    public abstract boolean forEach(TLongProcedure tlongprocedure);

    public abstract boolean forEachDescending(TLongProcedure tlongprocedure);

    public abstract void sort();

    public abstract void sort(int i, int j);

    public abstract void fill(long l);

    public abstract void fill(int i, int j, long l);

    public abstract int binarySearch(long l);

    public abstract int binarySearch(long l, int i, int j);

    public abstract int indexOf(long l);

    public abstract int indexOf(int i, long l);

    public abstract int lastIndexOf(long l);

    public abstract int lastIndexOf(int i, long l);

    public abstract boolean contains(long l);

    public abstract TLongList grep(TLongProcedure tlongprocedure);

    public abstract TLongList inverseGrep(TLongProcedure tlongprocedure);

    public abstract long max();

    public abstract long min();

    public abstract long sum();
}
