// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntObjectMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TIntObjectIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.util.Collection;
import java.util.Map;

public interface TIntObjectMap
{

    public abstract int getNoEntryKey();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(int i);

    public abstract boolean containsValue(Object obj);

    public abstract Object get(int i);

    public abstract Object put(int i, Object obj);

    public abstract Object putIfAbsent(int i, Object obj);

    public abstract Object remove(int i);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntObjectMap tintobjectmap);

    public abstract void clear();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract Collection valueCollection();

    public abstract Object[] values();

    public abstract Object[] values(Object aobj[]);

    public abstract TIntObjectIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TIntObjectProcedure tintobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);

    public abstract boolean retainEntries(TIntObjectProcedure tintobjectprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
