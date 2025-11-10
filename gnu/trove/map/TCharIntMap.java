// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TCharIntIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.util.Map;

public interface TCharIntMap
{

    public abstract char getNoEntryKey();

    public abstract int getNoEntryValue();

    public abstract int put(char c, int i);

    public abstract int putIfAbsent(char c, int i);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharIntMap tcharintmap);

    public abstract int get(char c);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int remove(char c);

    public abstract int size();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract boolean containsValue(int i);

    public abstract boolean containsKey(char c);

    public abstract TCharIntIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TCharIntProcedure tcharintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TCharIntProcedure tcharintprocedure);

    public abstract boolean increment(char c);

    public abstract boolean adjustValue(char c, int i);

    public abstract int adjustOrPutValue(char c, int i, int j);
}
