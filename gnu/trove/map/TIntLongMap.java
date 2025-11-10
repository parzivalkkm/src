// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TIntLongIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.util.Map;

public interface TIntLongMap
{

    public abstract int getNoEntryKey();

    public abstract long getNoEntryValue();

    public abstract long put(int i, long l);

    public abstract long putIfAbsent(int i, long l);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntLongMap tintlongmap);

    public abstract long get(int i);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract long remove(int i);

    public abstract int size();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract boolean containsValue(long l);

    public abstract boolean containsKey(int i);

    public abstract TIntLongIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TIntLongProcedure tintlongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TIntLongProcedure tintlongprocedure);

    public abstract boolean increment(int i);

    public abstract boolean adjustValue(int i, long l);

    public abstract long adjustOrPutValue(int i, long l, long l1);
}
