// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TCharFloatIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.util.Map;

public interface TCharFloatMap
{

    public abstract char getNoEntryKey();

    public abstract float getNoEntryValue();

    public abstract float put(char c, float f);

    public abstract float putIfAbsent(char c, float f);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharFloatMap tcharfloatmap);

    public abstract float get(char c);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract float remove(char c);

    public abstract int size();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract boolean containsValue(float f);

    public abstract boolean containsKey(char c);

    public abstract TCharFloatIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TCharFloatProcedure tcharfloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TCharFloatProcedure tcharfloatprocedure);

    public abstract boolean increment(char c);

    public abstract boolean adjustValue(char c, float f);

    public abstract float adjustOrPutValue(char c, float f, float f1);
}
