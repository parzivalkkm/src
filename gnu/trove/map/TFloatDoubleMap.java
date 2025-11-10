// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TFloatDoubleIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.util.Map;

public interface TFloatDoubleMap
{

    public abstract float getNoEntryKey();

    public abstract double getNoEntryValue();

    public abstract double put(float f, double d);

    public abstract double putIfAbsent(float f, double d);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatDoubleMap tfloatdoublemap);

    public abstract double get(float f);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract double remove(float f);

    public abstract int size();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract boolean containsValue(double d);

    public abstract boolean containsKey(float f);

    public abstract TFloatDoubleIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TFloatDoubleProcedure tfloatdoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TFloatDoubleProcedure tfloatdoubleprocedure);

    public abstract boolean increment(float f);

    public abstract boolean adjustValue(float f, double d);

    public abstract double adjustOrPutValue(float f, double d, double d1);
}
