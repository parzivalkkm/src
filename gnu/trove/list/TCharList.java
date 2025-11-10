// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharList.java

package gnu.trove.list;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.procedure.TCharProcedure;
import java.util.Random;

public interface TCharList
    extends TCharCollection
{

    public abstract char getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean add(char c);

    public abstract void add(char ac[]);

    public abstract void add(char ac[], int i, int j);

    public abstract void insert(int i, char c);

    public abstract void insert(int i, char ac[]);

    public abstract void insert(int i, char ac[], int j, int k);

    public abstract char get(int i);

    public abstract char set(int i, char c);

    public abstract void set(int i, char ac[]);

    public abstract void set(int i, char ac[], int j, int k);

    public abstract char replace(int i, char c);

    public abstract void clear();

    public abstract boolean remove(char c);

    public abstract char removeAt(int i);

    public abstract void remove(int i, int j);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract void reverse();

    public abstract void reverse(int i, int j);

    public abstract void shuffle(Random random);

    public abstract TCharList subList(int i, int j);

    public abstract char[] toArray();

    public abstract char[] toArray(int i, int j);

    public abstract char[] toArray(char ac[]);

    public abstract char[] toArray(char ac[], int i, int j);

    public abstract char[] toArray(char ac[], int i, int j, int k);

    public abstract boolean forEach(TCharProcedure tcharprocedure);

    public abstract boolean forEachDescending(TCharProcedure tcharprocedure);

    public abstract void sort();

    public abstract void sort(int i, int j);

    public abstract void fill(char c);

    public abstract void fill(int i, int j, char c);

    public abstract int binarySearch(char c);

    public abstract int binarySearch(char c, int i, int j);

    public abstract int indexOf(char c);

    public abstract int indexOf(int i, char c);

    public abstract int lastIndexOf(char c);

    public abstract int lastIndexOf(int i, char c);

    public abstract boolean contains(char c);

    public abstract TCharList grep(TCharProcedure tcharprocedure);

    public abstract TCharList inverseGrep(TCharProcedure tcharprocedure);

    public abstract char max();

    public abstract char min();

    public abstract char sum();
}
