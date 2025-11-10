// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TIntIntIterator;
import gnu.trove.procedure.TIntIntProcedure;
import gnu.trove.procedure.TIntProcedure;
import gnu.trove.set.TIntSet;
import java.util.Map;

public interface TIntIntMap
{

    public abstract int getNoEntryKey();

    public abstract int getNoEntryValue();

    public abstract int put(int i, int j);

    public abstract int putIfAbsent(int i, int j);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntIntMap tintintmap);

    public abstract int get(int i);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int remove(int i);

    public abstract int size();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract boolean containsValue(int i);

    public abstract boolean containsKey(int i);

    public abstract TIntIntIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TIntIntProcedure tintintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TIntIntProcedure tintintprocedure);

    public abstract boolean increment(int i);

    public abstract boolean adjustValue(int i, int j);

    public abstract int adjustOrPutValue(int i, int j, int k);
}
