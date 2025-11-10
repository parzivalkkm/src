// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TIntShortIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.util.Map;

public interface TIntShortMap
{

    public abstract int getNoEntryKey();

    public abstract short getNoEntryValue();

    public abstract short put(int i, short word0);

    public abstract short putIfAbsent(int i, short word0);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntShortMap tintshortmap);

    public abstract short get(int i);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract short remove(int i);

    public abstract int size();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract boolean containsValue(short word0);

    public abstract boolean containsKey(int i);

    public abstract TIntShortIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TIntShortProcedure tintshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TIntShortProcedure tintshortprocedure);

    public abstract boolean increment(int i);

    public abstract boolean adjustValue(int i, short word0);

    public abstract short adjustOrPutValue(int i, short word0, short word1);
}
