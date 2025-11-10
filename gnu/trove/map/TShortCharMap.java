// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TShortCharIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.util.Map;

public interface TShortCharMap
{

    public abstract short getNoEntryKey();

    public abstract char getNoEntryValue();

    public abstract char put(short word0, char c);

    public abstract char putIfAbsent(short word0, char c);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortCharMap tshortcharmap);

    public abstract char get(short word0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract char remove(short word0);

    public abstract int size();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract boolean containsValue(char c);

    public abstract boolean containsKey(short word0);

    public abstract TShortCharIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TShortCharProcedure tshortcharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TShortCharProcedure tshortcharprocedure);

    public abstract boolean increment(short word0);

    public abstract boolean adjustValue(short word0, char c);

    public abstract char adjustOrPutValue(short word0, char c, char c1);
}
