// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TObjectFloatIterator;
import gnu.trove.procedure.*;
import java.util.Map;
import java.util.Set;

public interface TObjectFloatMap
{

    public abstract float getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(float f);

    public abstract float get(Object obj);

    public abstract float put(Object obj, float f);

    public abstract float putIfAbsent(Object obj, float f);

    public abstract float remove(Object obj);

    public abstract void putAll(Map map);

    public abstract void putAll(TObjectFloatMap tobjectfloatmap);

    public abstract void clear();

    public abstract Set keySet();

    public abstract Object[] keys();

    public abstract Object[] keys(Object aobj[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract TObjectFloatIterator iterator();

    public abstract boolean increment(Object obj);

    public abstract boolean adjustValue(Object obj, float f);

    public abstract float adjustOrPutValue(Object obj, float f, float f1);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TObjectFloatProcedure tobjectfloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TObjectFloatProcedure tobjectfloatprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
