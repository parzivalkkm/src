// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TObjectLongIterator;
import gnu.trove.procedure.*;
import java.util.Map;
import java.util.Set;

public interface TObjectLongMap
{

    public abstract long getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(long l);

    public abstract long get(Object obj);

    public abstract long put(Object obj, long l);

    public abstract long putIfAbsent(Object obj, long l);

    public abstract long remove(Object obj);

    public abstract void putAll(Map map);

    public abstract void putAll(TObjectLongMap tobjectlongmap);

    public abstract void clear();

    public abstract Set keySet();

    public abstract Object[] keys();

    public abstract Object[] keys(Object aobj[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract TObjectLongIterator iterator();

    public abstract boolean increment(Object obj);

    public abstract boolean adjustValue(Object obj, long l);

    public abstract long adjustOrPutValue(Object obj, long l, long l1);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TObjectLongProcedure tobjectlongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TObjectLongProcedure tobjectlongprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
