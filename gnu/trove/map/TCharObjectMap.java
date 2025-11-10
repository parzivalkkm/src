// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharObjectMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TCharObjectIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.util.Collection;
import java.util.Map;

public interface TCharObjectMap
{

    public abstract char getNoEntryKey();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(char c);

    public abstract boolean containsValue(Object obj);

    public abstract Object get(char c);

    public abstract Object put(char c, Object obj);

    public abstract Object putIfAbsent(char c, Object obj);

    public abstract Object remove(char c);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharObjectMap tcharobjectmap);

    public abstract void clear();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract Collection valueCollection();

    public abstract Object[] values();

    public abstract Object[] values(Object aobj[]);

    public abstract TCharObjectIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TCharObjectProcedure tcharobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);

    public abstract boolean retainEntries(TCharObjectProcedure tcharobjectprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
