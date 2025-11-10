// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TDoubleFloatIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.util.Map;

public interface TDoubleFloatMap
{

    public abstract double getNoEntryKey();

    public abstract float getNoEntryValue();

    public abstract float put(double d, float f);

    public abstract float putIfAbsent(double d, float f);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleFloatMap tdoublefloatmap);

    public abstract float get(double d);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract float remove(double d);

    public abstract int size();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract boolean containsValue(float f);

    public abstract boolean containsKey(double d);

    public abstract TDoubleFloatIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TDoubleFloatProcedure tdoublefloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TDoubleFloatProcedure tdoublefloatprocedure);

    public abstract boolean increment(double d);

    public abstract boolean adjustValue(double d, float f);

    public abstract float adjustOrPutValue(double d, float f, float f1);
}
