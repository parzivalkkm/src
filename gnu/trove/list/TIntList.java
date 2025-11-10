// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntList.java

package gnu.trove.list;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.procedure.TIntProcedure;
import java.util.Random;

public interface TIntList
    extends TIntCollection
{

    public abstract int getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean add(int i);

    public abstract void add(int ai[]);

    public abstract void add(int ai[], int i, int j);

    public abstract void insert(int i, int j);

    public abstract void insert(int i, int ai[]);

    public abstract void insert(int i, int ai[], int j, int k);

    public abstract int get(int i);

    public abstract int set(int i, int j);

    public abstract void set(int i, int ai[]);

    public abstract void set(int i, int ai[], int j, int k);

    public abstract int replace(int i, int j);

    public abstract void clear();

    public abstract boolean remove(int i);

    public abstract int removeAt(int i);

    public abstract void remove(int i, int j);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract void reverse();

    public abstract void reverse(int i, int j);

    public abstract void shuffle(Random random);

    public abstract TIntList subList(int i, int j);

    public abstract int[] toArray();

    public abstract int[] toArray(int i, int j);

    public abstract int[] toArray(int ai[]);

    public abstract int[] toArray(int ai[], int i, int j);

    public abstract int[] toArray(int ai[], int i, int j, int k);

    public abstract boolean forEach(TIntProcedure tintprocedure);

    public abstract boolean forEachDescending(TIntProcedure tintprocedure);

    public abstract void sort();

    public abstract void sort(int i, int j);

    public abstract void fill(int i);

    public abstract void fill(int i, int j, int k);

    public abstract int binarySearch(int i);

    public abstract int binarySearch(int i, int j, int k);

    public abstract int indexOf(int i);

    public abstract int indexOf(int i, int j);

    public abstract int lastIndexOf(int i);

    public abstract int lastIndexOf(int i, int j);

    public abstract boolean contains(int i);

    public abstract TIntList grep(TIntProcedure tintprocedure);

    public abstract TIntList inverseGrep(TIntProcedure tintprocedure);

    public abstract int max();

    public abstract int min();

    public abstract int sum();
}
