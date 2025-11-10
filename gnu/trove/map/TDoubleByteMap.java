// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TDoubleByteIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.util.Map;

public interface TDoubleByteMap
{

    public abstract double getNoEntryKey();

    public abstract byte getNoEntryValue();

    public abstract byte put(double d, byte byte0);

    public abstract byte putIfAbsent(double d, byte byte0);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleByteMap tdoublebytemap);

    public abstract byte get(double d);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract byte remove(double d);

    public abstract int size();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract boolean containsValue(byte byte0);

    public abstract boolean containsKey(double d);

    public abstract TDoubleByteIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TDoubleByteProcedure tdoublebyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TDoubleByteProcedure tdoublebyteprocedure);

    public abstract boolean increment(double d);

    public abstract boolean adjustValue(double d, byte byte0);

    public abstract byte adjustOrPutValue(double d, byte byte0, byte byte1);
}
