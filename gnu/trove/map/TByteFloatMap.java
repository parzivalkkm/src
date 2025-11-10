// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TByteFloatIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.util.Map;

public interface TByteFloatMap
{

    public abstract byte getNoEntryKey();

    public abstract float getNoEntryValue();

    public abstract float put(byte byte0, float f);

    public abstract float putIfAbsent(byte byte0, float f);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteFloatMap tbytefloatmap);

    public abstract float get(byte byte0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract float remove(byte byte0);

    public abstract int size();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract boolean containsValue(float f);

    public abstract boolean containsKey(byte byte0);

    public abstract TByteFloatIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TByteFloatProcedure tbytefloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TByteFloatProcedure tbytefloatprocedure);

    public abstract boolean increment(byte byte0);

    public abstract boolean adjustValue(byte byte0, float f);

    public abstract float adjustOrPutValue(byte byte0, float f, float f1);
}
