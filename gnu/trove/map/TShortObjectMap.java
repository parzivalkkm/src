// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortObjectMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TShortObjectIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.util.Collection;
import java.util.Map;

public interface TShortObjectMap
{

    public abstract short getNoEntryKey();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(short word0);

    public abstract boolean containsValue(Object obj);

    public abstract Object get(short word0);

    public abstract Object put(short word0, Object obj);

    public abstract Object putIfAbsent(short word0, Object obj);

    public abstract Object remove(short word0);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortObjectMap tshortobjectmap);

    public abstract void clear();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract Collection valueCollection();

    public abstract Object[] values();

    public abstract Object[] values(Object aobj[]);

    public abstract TShortObjectIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TShortObjectProcedure tshortobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);

    public abstract boolean retainEntries(TShortObjectProcedure tshortobjectprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
