// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleObjectMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TDoubleObjectIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.util.Collection;
import java.util.Map;

public interface TDoubleObjectMap
{

    public abstract double getNoEntryKey();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(double d);

    public abstract boolean containsValue(Object obj);

    public abstract Object get(double d);

    public abstract Object put(double d, Object obj);

    public abstract Object putIfAbsent(double d, Object obj);

    public abstract Object remove(double d);

    public abstract void putAll(Map map);

    public abstract void putAll(TDoubleObjectMap tdoubleobjectmap);

    public abstract void clear();

    public abstract TDoubleSet keySet();

    public abstract double[] keys();

    public abstract double[] keys(double ad[]);

    public abstract Collection valueCollection();

    public abstract Object[] values();

    public abstract Object[] values(Object aobj[]);

    public abstract TDoubleObjectIterator iterator();

    public abstract boolean forEachKey(TDoubleProcedure tdoubleprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TDoubleObjectProcedure tdoubleobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);

    public abstract boolean retainEntries(TDoubleObjectProcedure tdoubleobjectprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
