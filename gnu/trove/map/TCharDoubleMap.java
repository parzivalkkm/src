// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TCharDoubleIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.util.Map;

public interface TCharDoubleMap
{

    public abstract char getNoEntryKey();

    public abstract double getNoEntryValue();

    public abstract double put(char c, double d);

    public abstract double putIfAbsent(char c, double d);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharDoubleMap tchardoublemap);

    public abstract double get(char c);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract double remove(char c);

    public abstract int size();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract boolean containsValue(double d);

    public abstract boolean containsKey(char c);

    public abstract TCharDoubleIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TCharDoubleProcedure tchardoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TCharDoubleProcedure tchardoubleprocedure);

    public abstract boolean increment(char c);

    public abstract boolean adjustValue(char c, double d);

    public abstract double adjustOrPutValue(char c, double d, double d1);
}
