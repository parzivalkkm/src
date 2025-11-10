// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TDoubleCharIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.util.Map;

public interface TDoubleCharMap
{

    public abstract double getNoEntryKey();

    public abstract char getNoEntryValue();

    public abstract char put(double d, char c);

    public abstract char putIfAbsent(double d, char c);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleCharMap tdoublecharmap);

    public abstract char get(double d);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract char remove(double d);

    public abstract int size();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract boolean containsValue(char c);

    public abstract boolean containsKey(double d);

    public abstract TDoubleCharIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TDoubleCharProcedure tdoublecharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TDoubleCharProcedure tdoublecharprocedure);

    public abstract boolean increment(double d);

    public abstract boolean adjustValue(double d, char c);

    public abstract char adjustOrPutValue(double d, char c, char c1);
}
