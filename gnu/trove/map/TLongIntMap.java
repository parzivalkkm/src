// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TLongIntIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.util.Map;

public interface TLongIntMap
{

    public abstract long getNoEntryKey();

    public abstract int getNoEntryValue();

    public abstract int put(long l, int i);

    public abstract int putIfAbsent(long l, int i);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongIntMap tlongintmap);

    public abstract int get(long l);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int remove(long l);

    public abstract int size();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract boolean containsValue(int i);

    public abstract boolean containsKey(long l);

    public abstract TLongIntIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TLongIntProcedure tlongintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TLongIntProcedure tlongintprocedure);

    public abstract boolean increment(long l);

    public abstract boolean adjustValue(long l, int i);

    public abstract int adjustOrPutValue(long l, int i, int j);
}
