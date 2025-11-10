// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TCharLongIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.util.Map;

public interface TCharLongMap
{

    public abstract char getNoEntryKey();

    public abstract long getNoEntryValue();

    public abstract long put(char c, long l);

    public abstract long putIfAbsent(char c, long l);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharLongMap tcharlongmap);

    public abstract long get(char c);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract long remove(char c);

    public abstract int size();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract boolean containsValue(long l);

    public abstract boolean containsKey(char c);

    public abstract TCharLongIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TCharLongProcedure tcharlongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TCharLongProcedure tcharlongprocedure);

    public abstract boolean increment(char c);

    public abstract boolean adjustValue(char c, long l);

    public abstract long adjustOrPutValue(char c, long l, long l1);
}
