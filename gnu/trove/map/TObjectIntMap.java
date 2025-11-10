// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TObjectIntIterator;
import gnu.trove.procedure.*;
import java.util.Map;
import java.util.Set;

public interface TObjectIntMap
{

    public abstract int getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(int i);

    public abstract int get(Object obj);

    public abstract int put(Object obj, int i);

    public abstract int putIfAbsent(Object obj, int i);

    public abstract int remove(Object obj);

    public abstract void putAll(Map map);

    public abstract void putAll(TObjectIntMap tobjectintmap);

    public abstract void clear();

    public abstract Set keySet();

    public abstract Object[] keys();

    public abstract Object[] keys(Object aobj[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract TObjectIntIterator iterator();

    public abstract boolean increment(Object obj);

    public abstract boolean adjustValue(Object obj, int i);

    public abstract int adjustOrPutValue(Object obj, int i, int j);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TObjectIntProcedure tobjectintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TObjectIntProcedure tobjectintprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
