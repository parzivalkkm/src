// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TObjectCharIterator;
import gnu.trove.procedure.*;
import java.util.Map;
import java.util.Set;

public interface TObjectCharMap
{

    public abstract char getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(char c);

    public abstract char get(Object obj);

    public abstract char put(Object obj, char c);

    public abstract char putIfAbsent(Object obj, char c);

    public abstract char remove(Object obj);

    public abstract void putAll(Map map);

    public abstract void putAll(TObjectCharMap tobjectcharmap);

    public abstract void clear();

    public abstract Set keySet();

    public abstract Object[] keys();

    public abstract Object[] keys(Object aobj[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract TObjectCharIterator iterator();

    public abstract boolean increment(Object obj);

    public abstract boolean adjustValue(Object obj, char c);

    public abstract char adjustOrPutValue(Object obj, char c, char c1);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TObjectCharProcedure tobjectcharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TObjectCharProcedure tobjectcharprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
