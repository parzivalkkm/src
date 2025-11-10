// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TIntFloatIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.util.Map;

public interface TIntFloatMap
{

    public abstract int getNoEntryKey();

    public abstract float getNoEntryValue();

    public abstract float put(int i, float f);

    public abstract float putIfAbsent(int i, float f);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntFloatMap tintfloatmap);

    public abstract float get(int i);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract float remove(int i);

    public abstract int size();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract boolean containsValue(float f);

    public abstract boolean containsKey(int i);

    public abstract TIntFloatIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TIntFloatProcedure tintfloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TIntFloatProcedure tintfloatprocedure);

    public abstract boolean increment(int i);

    public abstract boolean adjustValue(int i, float f);

    public abstract float adjustOrPutValue(int i, float f, float f1);
}
