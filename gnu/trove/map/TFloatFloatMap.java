// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TFloatFloatIterator;
import gnu.trove.procedure.TFloatFloatProcedure;
import gnu.trove.procedure.TFloatProcedure;
import gnu.trove.set.TFloatSet;
import java.util.Map;

public interface TFloatFloatMap
{

    public abstract float getNoEntryKey();

    public abstract float getNoEntryValue();

    public abstract float put(float f, float f1);

    public abstract float putIfAbsent(float f, float f1);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatFloatMap tfloatfloatmap);

    public abstract float get(float f);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract float remove(float f);

    public abstract int size();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract boolean containsValue(float f);

    public abstract boolean containsKey(float f);

    public abstract TFloatFloatIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TFloatFloatProcedure tfloatfloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TFloatFloatProcedure tfloatfloatprocedure);

    public abstract boolean increment(float f);

    public abstract boolean adjustValue(float f, float f1);

    public abstract float adjustOrPutValue(float f, float f1, float f2);
}
