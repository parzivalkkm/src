// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TDoubleDoubleIterator;
import gnu.trove.procedure.TDoubleDoubleProcedure;
import gnu.trove.procedure.TDoubleProcedure;
import gnu.trove.set.TDoubleSet;
import java.util.Map;

public interface TDoubleDoubleMap
{

    public abstract double getNoEntryKey();

    public abstract double getNoEntryValue();

    public abstract double put(double d, double d1);

    public abstract double putIfAbsent(double d, double d1);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleDoubleMap tdoubledoublemap);

    public abstract double get(double d);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract double remove(double d);

    public abstract int size();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract boolean containsValue(double d);

    public abstract boolean containsKey(double d);

    public abstract TDoubleDoubleIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TDoubleDoubleProcedure tdoubledoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TDoubleDoubleProcedure tdoubledoubleprocedure);

    public abstract boolean increment(double d);

    public abstract boolean adjustValue(double d, double d1);

    public abstract double adjustOrPutValue(double d, double d1, double d2);
}
