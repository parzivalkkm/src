// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TShortDoubleIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.util.Map;

public interface TShortDoubleMap
{

    public abstract short getNoEntryKey();

    public abstract double getNoEntryValue();

    public abstract double put(short word0, double d);

    public abstract double putIfAbsent(short word0, double d);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortDoubleMap tshortdoublemap);

    public abstract double get(short word0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract double remove(short word0);

    public abstract int size();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract boolean containsValue(double d);

    public abstract boolean containsKey(short word0);

    public abstract TShortDoubleIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TShortDoubleProcedure tshortdoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TShortDoubleProcedure tshortdoubleprocedure);

    public abstract boolean increment(short word0);

    public abstract boolean adjustValue(short word0, double d);

    public abstract double adjustOrPutValue(short word0, double d, double d1);
}
