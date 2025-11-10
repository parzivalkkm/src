// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongObjectMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TLongObjectIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.util.Collection;
import java.util.Map;

public interface TLongObjectMap
{

    public abstract long getNoEntryKey();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(long l);

    public abstract boolean containsValue(Object obj);

    public abstract Object get(long l);

    public abstract Object put(long l, Object obj);

    public abstract Object putIfAbsent(long l, Object obj);

    public abstract Object remove(long l);

    public abstract void putAll(Map map);

    public abstract void putAll(TLongObjectMap tlongobjectmap);

    public abstract void clear();

    public abstract TLongSet keySet();

    public abstract long[] keys();

    public abstract long[] keys(long al[]);

    public abstract Collection valueCollection();

    public abstract Object[] values();

    public abstract Object[] values(Object aobj[]);

    public abstract TLongObjectIterator iterator();

    public abstract boolean forEachKey(TLongProcedure tlongprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TLongObjectProcedure tlongobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);

    public abstract boolean retainEntries(TLongObjectProcedure tlongobjectprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
