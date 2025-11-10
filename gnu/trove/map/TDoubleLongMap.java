// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TDoubleLongIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.util.Map;

public interface TDoubleLongMap
{

    public abstract double getNoEntryKey();

    public abstract long getNoEntryValue();

    public abstract long put(double d, long l);

    public abstract long putIfAbsent(double d, long l);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleLongMap tdoublelongmap);

    public abstract long get(double d);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract long remove(double d);

    public abstract int size();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract boolean containsValue(long l);

    public abstract boolean containsKey(double d);

    public abstract TDoubleLongIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TDoubleLongProcedure tdoublelongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TDoubleLongProcedure tdoublelongprocedure);

    public abstract boolean increment(double d);

    public abstract boolean adjustValue(double d, long l);

    public abstract long adjustOrPutValue(double d, long l, long l1);
}
