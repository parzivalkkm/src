// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TIntCharIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.util.Map;

public interface TIntCharMap
{

    public abstract int getNoEntryKey();

    public abstract char getNoEntryValue();

    public abstract char put(int i, char c);

    public abstract char putIfAbsent(int i, char c);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntCharMap tintcharmap);

    public abstract char get(int i);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract char remove(int i);

    public abstract int size();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract boolean containsValue(char c);

    public abstract boolean containsKey(int i);

    public abstract TIntCharIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TIntCharProcedure tintcharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TIntCharProcedure tintcharprocedure);

    public abstract boolean increment(int i);

    public abstract boolean adjustValue(int i, char c);

    public abstract char adjustOrPutValue(int i, char c, char c1);
}
