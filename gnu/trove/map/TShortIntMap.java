// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TShortIntIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.util.Map;

public interface TShortIntMap
{

    public abstract short getNoEntryKey();

    public abstract int getNoEntryValue();

    public abstract int put(short word0, int i);

    public abstract int putIfAbsent(short word0, int i);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortIntMap tshortintmap);

    public abstract int get(short word0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int remove(short word0);

    public abstract int size();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract boolean containsValue(int i);

    public abstract boolean containsKey(short word0);

    public abstract TShortIntIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TShortIntProcedure tshortintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TShortIntProcedure tshortintprocedure);

    public abstract boolean increment(short word0);

    public abstract boolean adjustValue(short word0, int i);

    public abstract int adjustOrPutValue(short word0, int i, int j);
}
