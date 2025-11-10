// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TFloatIntIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.util.Map;

public interface TFloatIntMap
{

    public abstract float getNoEntryKey();

    public abstract int getNoEntryValue();

    public abstract int put(float f, int i);

    public abstract int putIfAbsent(float f, int i);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatIntMap tfloatintmap);

    public abstract int get(float f);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int remove(float f);

    public abstract int size();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract boolean containsValue(int i);

    public abstract boolean containsKey(float f);

    public abstract TFloatIntIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TFloatIntProcedure tfloatintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TFloatIntProcedure tfloatintprocedure);

    public abstract boolean increment(float f);

    public abstract boolean adjustValue(float f, int i);

    public abstract int adjustOrPutValue(float f, int i, int j);
}
