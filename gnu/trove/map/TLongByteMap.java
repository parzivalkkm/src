// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TLongByteIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.util.Map;

public interface TLongByteMap
{

    public abstract long getNoEntryKey();

    public abstract byte getNoEntryValue();

    public abstract byte put(long l, byte byte0);

    public abstract byte putIfAbsent(long l, byte byte0);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongByteMap tlongbytemap);

    public abstract byte get(long l);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract byte remove(long l);

    public abstract int size();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract boolean containsValue(byte byte0);

    public abstract boolean containsKey(long l);

    public abstract TLongByteIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TLongByteProcedure tlongbyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TLongByteProcedure tlongbyteprocedure);

    public abstract boolean increment(long l);

    public abstract boolean adjustValue(long l, byte byte0);

    public abstract byte adjustOrPutValue(long l, byte byte0, byte byte1);
}
