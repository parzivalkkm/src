// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TLongFloatIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.util.Map;

public interface TLongFloatMap
{

    public abstract long getNoEntryKey();

    public abstract float getNoEntryValue();

    public abstract float put(long l, float f);

    public abstract float putIfAbsent(long l, float f);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongFloatMap tlongfloatmap);

    public abstract float get(long l);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract float remove(long l);

    public abstract int size();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract boolean containsValue(float f);

    public abstract boolean containsKey(long l);

    public abstract TLongFloatIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TLongFloatProcedure tlongfloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TLongFloatProcedure tlongfloatprocedure);

    public abstract boolean increment(long l);

    public abstract boolean adjustValue(long l, float f);

    public abstract float adjustOrPutValue(long l, float f, float f1);
}
