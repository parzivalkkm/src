// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TLongShortIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.util.Map;

public interface TLongShortMap
{

    public abstract long getNoEntryKey();

    public abstract short getNoEntryValue();

    public abstract short put(long l, short word0);

    public abstract short putIfAbsent(long l, short word0);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongShortMap tlongshortmap);

    public abstract short get(long l);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract short remove(long l);

    public abstract int size();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract boolean containsValue(short word0);

    public abstract boolean containsKey(long l);

    public abstract TLongShortIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TLongShortProcedure tlongshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TLongShortProcedure tlongshortprocedure);

    public abstract boolean increment(long l);

    public abstract boolean adjustValue(long l, short word0);

    public abstract short adjustOrPutValue(long l, short word0, short word1);
}
