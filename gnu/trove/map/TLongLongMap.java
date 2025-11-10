// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TLongLongIterator;
import gnu.trove.procedure.TLongLongProcedure;
import gnu.trove.procedure.TLongProcedure;
import gnu.trove.set.TLongSet;
import java.util.Map;

public interface TLongLongMap
{

    public abstract long getNoEntryKey();

    public abstract long getNoEntryValue();

    public abstract long put(long l, long l1);

    public abstract long putIfAbsent(long l, long l1);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongLongMap tlonglongmap);

    public abstract long get(long l);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract long remove(long l);

    public abstract int size();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract boolean containsValue(long l);

    public abstract boolean containsKey(long l);

    public abstract TLongLongIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TLongLongProcedure tlonglongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TLongLongProcedure tlonglongprocedure);

    public abstract boolean increment(long l);

    public abstract boolean adjustValue(long l, long l1);

    public abstract long adjustOrPutValue(long l, long l1, long l2);
}
