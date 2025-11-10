// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectDoubleMap.java

package gnu.trove.map;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TObjectDoubleIterator;
import gnu.trove.procedure.*;
import java.util.Map;
import java.util.Set;

public interface TObjectDoubleMap
{

    public abstract double getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(double d);

    public abstract double get(Object obj);

    public abstract double put(Object obj, double d);

    public abstract double putIfAbsent(Object obj, double d);

    public abstract double remove(Object obj);

    public abstract void putAll(Map map);

    public abstract void putAll(TObjectDoubleMap tobjectdoublemap);

    public abstract void clear();

    public abstract Set keySet();

    public abstract Object[] keys();

    public abstract Object[] keys(Object aobj[]);

    public abstract TDoubleCollection valueCollection();

    public abstract double[] values();

    public abstract double[] values(double ad[]);

    public abstract TObjectDoubleIterator iterator();

    public abstract boolean increment(Object obj);

    public abstract boolean adjustValue(Object obj, double d);

    public abstract double adjustOrPutValue(Object obj, double d, double d1);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachEntry(TObjectDoubleProcedure tobjectdoubleprocedure);

    public abstract void transformValues(TDoubleFunction tdoublefunction);

    public abstract boolean retainEntries(TObjectDoubleProcedure tobjectdoubleprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
