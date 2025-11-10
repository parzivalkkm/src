// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TDoubleShortIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.util.Map;

public interface TDoubleShortMap
{

    public abstract double getNoEntryKey();

    public abstract short getNoEntryValue();

    public abstract short put(double d, short word0);

    public abstract short putIfAbsent(double d, short word0);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleShortMap tdoubleshortmap);

    public abstract short get(double d);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract short remove(double d);

    public abstract int size();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract boolean containsValue(short word0);

    public abstract boolean containsKey(double d);

    public abstract TDoubleShortIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TDoubleShortProcedure tdoubleshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TDoubleShortProcedure tdoubleshortprocedure);

    public abstract boolean increment(double d);

    public abstract boolean adjustValue(double d, short word0);

    public abstract short adjustOrPutValue(double d, short word0, short word1);
}
