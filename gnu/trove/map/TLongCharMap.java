// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TLongCharIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.util.Map;

public interface TLongCharMap
{

    public abstract long getNoEntryKey();

    public abstract char getNoEntryValue();

    public abstract char put(long l, char c);

    public abstract char putIfAbsent(long l, char c);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongCharMap tlongcharmap);

    public abstract char get(long l);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract char remove(long l);

    public abstract int size();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract boolean containsValue(char c);

    public abstract boolean containsKey(long l);

    public abstract TLongCharIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TLongCharProcedure tlongcharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TLongCharProcedure tlongcharprocedure);

    public abstract boolean increment(long l);

    public abstract boolean adjustValue(long l, char c);

    public abstract char adjustOrPutValue(long l, char c, char c1);
}
