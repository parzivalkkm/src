// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TFloatLongIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.util.Map;

public interface TFloatLongMap
{

    public abstract float getNoEntryKey();

    public abstract long getNoEntryValue();

    public abstract long put(float f, long l);

    public abstract long putIfAbsent(float f, long l);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatLongMap tfloatlongmap);

    public abstract long get(float f);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract long remove(float f);

    public abstract int size();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract boolean containsValue(long l);

    public abstract boolean containsKey(float f);

    public abstract TFloatLongIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TFloatLongProcedure tfloatlongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TFloatLongProcedure tfloatlongprocedure);

    public abstract boolean increment(float f);

    public abstract boolean adjustValue(float f, long l);

    public abstract long adjustOrPutValue(float f, long l, long l1);
}
