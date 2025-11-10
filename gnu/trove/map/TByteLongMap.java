// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteLongMap.java

package gnu.trove.map;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TByteLongIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.util.Map;

public interface TByteLongMap
{

    public abstract byte getNoEntryKey();

    public abstract long getNoEntryValue();

    public abstract long put(byte byte0, long l);

    public abstract long putIfAbsent(byte byte0, long l);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteLongMap tbytelongmap);

    public abstract long get(byte byte0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract long remove(byte byte0);

    public abstract int size();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract TLongCollection valueCollection();

    public abstract long[] values();

    public abstract long[] values(long al[]);

    public abstract boolean containsValue(long l);

    public abstract boolean containsKey(byte byte0);

    public abstract TByteLongIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TLongProcedure tlongprocedure);

    public abstract boolean forEachEntry(TByteLongProcedure tbytelongprocedure);

    public abstract void transformValues(TLongFunction tlongfunction);

    public abstract boolean retainEntries(TByteLongProcedure tbytelongprocedure);

    public abstract boolean increment(byte byte0);

    public abstract boolean adjustValue(byte byte0, long l);

    public abstract long adjustOrPutValue(byte byte0, long l, long l1);
}
