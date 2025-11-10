// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TObjectShortIterator;
import gnu.trove.procedure.*;
import java.util.Map;
import java.util.Set;

public interface TObjectShortMap
{

    public abstract short getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(short word0);

    public abstract short get(Object obj);

    public abstract short put(Object obj, short word0);

    public abstract short putIfAbsent(Object obj, short word0);

    public abstract short remove(Object obj);

    public abstract void putAll(Map map);

    public abstract void putAll(TObjectShortMap tobjectshortmap);

    public abstract void clear();

    public abstract Set keySet();

    public abstract Object[] keys();

    public abstract Object[] keys(Object aobj[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract TObjectShortIterator iterator();

    public abstract boolean increment(Object obj);

    public abstract boolean adjustValue(Object obj, short word0);

    public abstract short adjustOrPutValue(Object obj, short word0, short word1);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TObjectShortProcedure tobjectshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TObjectShortProcedure tobjectshortprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
