// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TShortShortIterator;
import gnu.trove.procedure.TShortProcedure;
import gnu.trove.procedure.TShortShortProcedure;
import gnu.trove.set.TShortSet;
import java.util.Map;

public interface TShortShortMap
{

    public abstract short getNoEntryKey();

    public abstract short getNoEntryValue();

    public abstract short put(short word0, short word1);

    public abstract short putIfAbsent(short word0, short word1);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortShortMap tshortshortmap);

    public abstract short get(short word0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract short remove(short word0);

    public abstract int size();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract boolean containsValue(short word0);

    public abstract boolean containsKey(short word0);

    public abstract TShortShortIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TShortShortProcedure tshortshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TShortShortProcedure tshortshortprocedure);

    public abstract boolean increment(short word0);

    public abstract boolean adjustValue(short word0, short word1);

    public abstract short adjustOrPutValue(short word0, short word1, short word2);
}
