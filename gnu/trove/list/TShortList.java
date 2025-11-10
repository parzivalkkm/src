// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortList.java

package gnu.trove.list;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.procedure.TShortProcedure;
import java.util.Random;

public interface TShortList
    extends TShortCollection
{

    public abstract short getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean add(short word0);

    public abstract void add(short aword0[]);

    public abstract void add(short aword0[], int i, int j);

    public abstract void insert(int i, short word0);

    public abstract void insert(int i, short aword0[]);

    public abstract void insert(int i, short aword0[], int j, int k);

    public abstract short get(int i);

    public abstract short set(int i, short word0);

    public abstract void set(int i, short aword0[]);

    public abstract void set(int i, short aword0[], int j, int k);

    public abstract short replace(int i, short word0);

    public abstract void clear();

    public abstract boolean remove(short word0);

    public abstract short removeAt(int i);

    public abstract void remove(int i, int j);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract void reverse();

    public abstract void reverse(int i, int j);

    public abstract void shuffle(Random random);

    public abstract TShortList subList(int i, int j);

    public abstract short[] toArray();

    public abstract short[] toArray(int i, int j);

    public abstract short[] toArray(short aword0[]);

    public abstract short[] toArray(short aword0[], int i, int j);

    public abstract short[] toArray(short aword0[], int i, int j, int k);

    public abstract boolean forEach(TShortProcedure tshortprocedure);

    public abstract boolean forEachDescending(TShortProcedure tshortprocedure);

    public abstract void sort();

    public abstract void sort(int i, int j);

    public abstract void fill(short word0);

    public abstract void fill(int i, int j, short word0);

    public abstract int binarySearch(short word0);

    public abstract int binarySearch(short word0, int i, int j);

    public abstract int indexOf(short word0);

    public abstract int indexOf(int i, short word0);

    public abstract int lastIndexOf(short word0);

    public abstract int lastIndexOf(int i, short word0);

    public abstract boolean contains(short word0);

    public abstract TShortList grep(TShortProcedure tshortprocedure);

    public abstract TShortList inverseGrep(TShortProcedure tshortprocedure);

    public abstract short max();

    public abstract short min();

    public abstract short sum();
}
