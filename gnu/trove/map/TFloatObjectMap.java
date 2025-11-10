// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatObjectMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TFloatObjectIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.util.Collection;
import java.util.Map;

public interface TFloatObjectMap
{

    public abstract float getNoEntryKey();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(float f);

    public abstract boolean containsValue(Object obj);

    public abstract Object get(float f);

    public abstract Object put(float f, Object obj);

    public abstract Object putIfAbsent(float f, Object obj);

    public abstract Object remove(float f);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatObjectMap tfloatobjectmap);

    public abstract void clear();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract Collection valueCollection();

    public abstract Object[] values();

    public abstract Object[] values(Object aobj[]);

    public abstract TFloatObjectIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TFloatObjectProcedure tfloatobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);

    public abstract boolean retainEntries(TFloatObjectProcedure tfloatobjectprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
