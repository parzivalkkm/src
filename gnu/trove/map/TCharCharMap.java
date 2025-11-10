// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TCharCharIterator;
import gnu.trove.procedure.TCharCharProcedure;
import gnu.trove.procedure.TCharProcedure;
import gnu.trove.set.TCharSet;
import java.util.Map;

public interface TCharCharMap
{

    public abstract char getNoEntryKey();

    public abstract char getNoEntryValue();

    public abstract char put(char c, char c1);

    public abstract char putIfAbsent(char c, char c1);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharCharMap tcharcharmap);

    public abstract char get(char c);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract char remove(char c);

    public abstract int size();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract boolean containsValue(char c);

    public abstract boolean containsKey(char c);

    public abstract TCharCharIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TCharCharProcedure tcharcharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TCharCharProcedure tcharcharprocedure);

    public abstract boolean increment(char c);

    public abstract boolean adjustValue(char c, char c1);

    public abstract char adjustOrPutValue(char c, char c1, char c2);
}
