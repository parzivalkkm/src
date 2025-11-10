// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TIntDoubleIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.util.Map;

public interface TIntDoubleMap
{

    public abstract int getNoEntryKey();

    public abstract double getNoEntryValue();

    public abstract double put(int i, double d);

    public abstract double putIfAbsent(int i, double d);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntDoubleMap tintdoublemap);

    public abstract double get(int i);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract double remove(int i);

    public abstract int size();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract boolean containsValue(double d);

    public abstract boolean containsKey(int i);

    public abstract TIntDoubleIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TIntDoubleProcedure tintdoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TIntDoubleProcedure tintdoubleprocedure);

    public abstract boolean increment(int i);

    public abstract boolean adjustValue(int i, double d);

    public abstract double adjustOrPutValue(int i, double d, double d1);
}
