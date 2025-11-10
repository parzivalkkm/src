// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TFloatByteIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.util.Map;

public interface TFloatByteMap
{

    public abstract float getNoEntryKey();

    public abstract byte getNoEntryValue();

    public abstract byte put(float f, byte byte0);

    public abstract byte putIfAbsent(float f, byte byte0);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatByteMap tfloatbytemap);

    public abstract byte get(float f);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract byte remove(float f);

    public abstract int size();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract boolean containsValue(byte byte0);

    public abstract boolean containsKey(float f);

    public abstract TFloatByteIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TFloatByteProcedure tfloatbyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TFloatByteProcedure tfloatbyteprocedure);

    public abstract boolean increment(float f);

    public abstract boolean adjustValue(float f, byte byte0);

    public abstract byte adjustOrPutValue(float f, byte byte0, byte byte1);
}
