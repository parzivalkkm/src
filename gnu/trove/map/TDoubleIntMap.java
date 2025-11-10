// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TDoubleIntIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.util.Map;

public interface TDoubleIntMap
{

    public abstract double getNoEntryKey();

    public abstract int getNoEntryValue();

    public abstract int put(double d, int i);

    public abstract int putIfAbsent(double d, int i);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleIntMap tdoubleintmap);

    public abstract int get(double d);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int remove(double d);

    public abstract int size();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract boolean containsValue(int i);

    public abstract boolean containsKey(double d);

    public abstract TDoubleIntIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TDoubleIntProcedure tdoubleintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TDoubleIntProcedure tdoubleintprocedure);

    public abstract boolean increment(double d);

    public abstract boolean adjustValue(double d, int i);

    public abstract int adjustOrPutValue(double d, int i, int j);
}
