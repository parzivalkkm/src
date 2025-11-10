// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TLongDoubleIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.util.Map;

public interface TLongDoubleMap
{

    public abstract long getNoEntryKey();

    public abstract double getNoEntryValue();

    public abstract double put(long l, double d);

    public abstract double putIfAbsent(long l, double d);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongDoubleMap tlongdoublemap);

    public abstract double get(long l);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract double remove(long l);

    public abstract int size();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract boolean containsValue(double d);

    public abstract boolean containsKey(long l);

    public abstract TLongDoubleIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TLongDoubleProcedure tlongdoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TLongDoubleProcedure tlongdoubleprocedure);

    public abstract boolean increment(long l);

    public abstract boolean adjustValue(long l, double d);

    public abstract double adjustOrPutValue(long l, double d, double d1);
}
