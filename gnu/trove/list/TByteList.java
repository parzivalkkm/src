// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteList.java

package gnu.trove.list;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.procedure.TByteProcedure;
import java.util.Random;

public interface TByteList
    extends TByteCollection
{

    public abstract byte getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean add(byte byte0);

    public abstract void add(byte abyte0[]);

    public abstract void add(byte abyte0[], int i, int j);

    public abstract void insert(int i, byte byte0);

    public abstract void insert(int i, byte abyte0[]);

    public abstract void insert(int i, byte abyte0[], int j, int k);

    public abstract byte get(int i);

    public abstract byte set(int i, byte byte0);

    public abstract void set(int i, byte abyte0[]);

    public abstract void set(int i, byte abyte0[], int j, int k);

    public abstract byte replace(int i, byte byte0);

    public abstract void clear();

    public abstract boolean remove(byte byte0);

    public abstract byte removeAt(int i);

    public abstract void remove(int i, int j);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract void reverse();

    public abstract void reverse(int i, int j);

    public abstract void shuffle(Random random);

    public abstract TByteList subList(int i, int j);

    public abstract byte[] toArray();

    public abstract byte[] toArray(int i, int j);

    public abstract byte[] toArray(byte abyte0[]);

    public abstract byte[] toArray(byte abyte0[], int i, int j);

    public abstract byte[] toArray(byte abyte0[], int i, int j, int k);

    public abstract boolean forEach(TByteProcedure tbyteprocedure);

    public abstract boolean forEachDescending(TByteProcedure tbyteprocedure);

    public abstract void sort();

    public abstract void sort(int i, int j);

    public abstract void fill(byte byte0);

    public abstract void fill(int i, int j, byte byte0);

    public abstract int binarySearch(byte byte0);

    public abstract int binarySearch(byte byte0, int i, int j);

    public abstract int indexOf(byte byte0);

    public abstract int indexOf(int i, byte byte0);

    public abstract int lastIndexOf(byte byte0);

    public abstract int lastIndexOf(int i, byte byte0);

    public abstract boolean contains(byte byte0);

    public abstract TByteList grep(TByteProcedure tbyteprocedure);

    public abstract TByteList inverseGrep(TByteProcedure tbyteprocedure);

    public abstract byte max();

    public abstract byte min();

    public abstract byte sum();
}
