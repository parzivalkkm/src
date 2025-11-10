// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TByteDoubleIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.util.Map;

public interface TByteDoubleMap
{

    public abstract byte getNoEntryKey();

    public abstract double getNoEntryValue();

    public abstract double put(byte byte0, double d);

    public abstract double putIfAbsent(byte byte0, double d);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteDoubleMap tbytedoublemap);

    public abstract double get(byte byte0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract double remove(byte byte0);

    public abstract int size();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract boolean containsValue(double d);

    public abstract boolean containsKey(byte byte0);

    public abstract TByteDoubleIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TByteDoubleProcedure tbytedoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TByteDoubleProcedure tbytedoubleprocedure);

    public abstract boolean increment(byte byte0);

    public abstract boolean adjustValue(byte byte0, double d);

    public abstract double adjustOrPutValue(byte byte0, double d, double d1);
}
