// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TByteByteIterator;
import gnu.trove.procedure.TByteByteProcedure;
import gnu.trove.procedure.TByteProcedure;
import gnu.trove.set.TByteSet;
import java.util.Map;

public interface TByteByteMap
{

    public abstract byte getNoEntryKey();

    public abstract byte getNoEntryValue();

    public abstract byte put(byte byte0, byte byte1);

    public abstract byte putIfAbsent(byte byte0, byte byte1);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteByteMap tbytebytemap);

    public abstract byte get(byte byte0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract byte remove(byte byte0);

    public abstract int size();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract boolean containsValue(byte byte0);

    public abstract boolean containsKey(byte byte0);

    public abstract TByteByteIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TByteByteProcedure tbytebyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TByteByteProcedure tbytebyteprocedure);

    public abstract boolean increment(byte byte0);

    public abstract boolean adjustValue(byte byte0, byte byte1);

    public abstract byte adjustOrPutValue(byte byte0, byte byte1, byte byte2);
}
