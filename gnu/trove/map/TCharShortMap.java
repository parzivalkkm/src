// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TCharShortIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.util.Map;

public interface TCharShortMap
{

    public abstract char getNoEntryKey();

    public abstract short getNoEntryValue();

    public abstract short put(char c, short word0);

    public abstract short putIfAbsent(char c, short word0);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharShortMap tcharshortmap);

    public abstract short get(char c);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract short remove(char c);

    public abstract int size();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract boolean containsValue(short word0);

    public abstract boolean containsKey(char c);

    public abstract TCharShortIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TCharShortProcedure tcharshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TCharShortProcedure tcharshortprocedure);

    public abstract boolean increment(char c);

    public abstract boolean adjustValue(char c, short word0);

    public abstract short adjustOrPutValue(char c, short word0, short word1);
}
