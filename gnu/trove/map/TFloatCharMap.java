// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TFloatCharIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.util.Map;

public interface TFloatCharMap
{

    public abstract float getNoEntryKey();

    public abstract char getNoEntryValue();

    public abstract char put(float f, char c);

    public abstract char putIfAbsent(float f, char c);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatCharMap tfloatcharmap);

    public abstract char get(float f);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract char remove(float f);

    public abstract int size();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract boolean containsValue(char c);

    public abstract boolean containsKey(float f);

    public abstract TFloatCharIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TFloatCharProcedure tfloatcharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TFloatCharProcedure tfloatcharprocedure);

    public abstract boolean increment(float f);

    public abstract boolean adjustValue(float f, char c);

    public abstract char adjustOrPutValue(float f, char c, char c1);
}
