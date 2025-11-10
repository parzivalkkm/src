// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleList.java

package gnu.trove.list;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.procedure.TDoubleProcedure;
import java.util.Random;

public interface TDoubleList
    extends TDoubleCollection
{

    public abstract double getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean add(double d);

    public abstract void add(double ad[]);

    public abstract void add(double ad[], int i, int j);

    public abstract void insert(int i, double d);

    public abstract void insert(int i, double ad[]);

    public abstract void insert(int i, double ad[], int j, int k);

    public abstract double get(int i);

    public abstract double set(int i, double d);

    public abstract void set(int i, double ad[]);

    public abstract void set(int i, double ad[], int j, int k);

    public abstract double replace(int i, double d);

    public abstract void clear();

    public abstract boolean remove(double d);

    public abstract double removeAt(int i);

    public abstract void remove(int i, int j);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract void reverse();

    public abstract void reverse(int i, int j);

    public abstract void shuffle(Random random);

    public abstract TDoubleList subList(int i, int j);

    public abstract double[] toArray();

    public abstract double[] toArray(int i, int j);

    public abstract double[] toArray(double ad[]);

    public abstract double[] toArray(double ad[], int i, int j);

    public abstract double[] toArray(double ad[], int i, int j, int k);

    public abstract boolean forEach(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachDescending(TDoubleProcedure tdoubleprocedure);

    public abstract void sort();

    public abstract void sort(int i, int j);

    public abstract void fill(double d);

    public abstract void fill(int i, int j, double d);

    public abstract int binarySearch(double d);

    public abstract int binarySearch(double d, int i, int j);

    public abstract int indexOf(double d);

    public abstract int indexOf(int i, double d);

    public abstract int lastIndexOf(double d);

    public abstract int lastIndexOf(int i, double d);

    public abstract boolean contains(double d);

    public abstract TDoubleList grep(TDoubleProcedure tdoubleprocedure);

    public abstract TDoubleList inverseGrep(TDoubleProcedure tdoubleprocedure);

    public abstract double max();

    public abstract double min();

    public abstract double sum();
}
