// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatList.java

package gnu.trove.list;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.procedure.TFloatProcedure;
import java.util.Random;

public interface TFloatList
    extends TFloatCollection
{

    public abstract float getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean add(float f);

    public abstract void add(float af[]);

    public abstract void add(float af[], int i, int j);

    public abstract void insert(int i, float f);

    public abstract void insert(int i, float af[]);

    public abstract void insert(int i, float af[], int j, int k);

    public abstract float get(int i);

    public abstract float set(int i, float f);

    public abstract void set(int i, float af[]);

    public abstract void set(int i, float af[], int j, int k);

    public abstract float replace(int i, float f);

    public abstract void clear();

    public abstract boolean remove(float f);

    public abstract float removeAt(int i);

    public abstract void remove(int i, int j);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract void reverse();

    public abstract void reverse(int i, int j);

    public abstract void shuffle(Random random);

    public abstract TFloatList subList(int i, int j);

    public abstract float[] toArray();

    public abstract float[] toArray(int i, int j);

    public abstract float[] toArray(float af[]);

    public abstract float[] toArray(float af[], int i, int j);

    public abstract float[] toArray(float af[], int i, int j, int k);

    public abstract boolean forEach(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachDescending(TFloatProcedure tfloatprocedure);

    public abstract void sort();

    public abstract void sort(int i, int j);

    public abstract void fill(float f);

    public abstract void fill(int i, int j, float f);

    public abstract int binarySearch(float f);

    public abstract int binarySearch(float f, int i, int j);

    public abstract int indexOf(float f);

    public abstract int indexOf(int i, float f);

    public abstract int lastIndexOf(float f);

    public abstract int lastIndexOf(int i, float f);

    public abstract boolean contains(float f);

    public abstract TFloatList grep(TFloatProcedure tfloatprocedure);

    public abstract TFloatList inverseGrep(TFloatProcedure tfloatprocedure);

    public abstract float max();

    public abstract float min();

    public abstract float sum();
}
