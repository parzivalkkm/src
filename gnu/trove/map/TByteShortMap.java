// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TByteShortIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.util.Map;

public interface TByteShortMap
{

    public abstract byte getNoEntryKey();

    public abstract short getNoEntryValue();

    public abstract short put(byte byte0, short word0);

    public abstract short putIfAbsent(byte byte0, short word0);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteShortMap tbyteshortmap);

    public abstract short get(byte byte0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract short remove(byte byte0);

    public abstract int size();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract boolean containsValue(short word0);

    public abstract boolean containsKey(byte byte0);

    public abstract TByteShortIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TByteShortProcedure tbyteshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TByteShortProcedure tbyteshortprocedure);

    public abstract boolean increment(byte byte0);

    public abstract boolean adjustValue(byte byte0, short word0);

    public abstract short adjustOrPutValue(byte byte0, short word0, short word1);
}
