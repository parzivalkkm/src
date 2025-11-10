// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TShortByteIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.util.Map;

public interface TShortByteMap
{

    public abstract short getNoEntryKey();

    public abstract byte getNoEntryValue();

    public abstract byte put(short word0, byte byte0);

    public abstract byte putIfAbsent(short word0, byte byte0);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortByteMap tshortbytemap);

    public abstract byte get(short word0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract byte remove(short word0);

    public abstract int size();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract boolean containsValue(byte byte0);

    public abstract boolean containsKey(short word0);

    public abstract TShortByteIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TShortByteProcedure tshortbyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TShortByteProcedure tshortbyteprocedure);

    public abstract boolean increment(short word0);

    public abstract boolean adjustValue(short word0, byte byte0);

    public abstract byte adjustOrPutValue(short word0, byte byte0, byte byte1);
}
