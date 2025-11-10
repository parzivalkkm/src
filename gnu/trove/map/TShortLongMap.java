// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TShortLongIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.util.Map;

public interface TShortLongMap
{

    public abstract short getNoEntryKey();

    public abstract long getNoEntryValue();

    public abstract long put(short word0, long l);

    public abstract long putIfAbsent(short word0, long l);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortLongMap tshortlongmap);

    public abstract long get(short word0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract long remove(short word0);

    public abstract int size();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract boolean containsValue(long l);

    public abstract boolean containsKey(short word0);

    public abstract TShortLongIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TShortLongProcedure tshortlongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TShortLongProcedure tshortlongprocedure);

    public abstract boolean increment(short word0);

    public abstract boolean adjustValue(short word0, long l);

    public abstract long adjustOrPutValue(short word0, long l, long l1);
}
