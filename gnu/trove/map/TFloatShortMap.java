// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatShortMap.java

package gnu.trove.map;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TFloatShortIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.util.Map;

public interface TFloatShortMap
{

    public abstract float getNoEntryKey();

    public abstract short getNoEntryValue();

    public abstract short put(float f, short word0);

    public abstract short putIfAbsent(float f, short word0);

    public abstract void putAll(Map map);

    public abstract void putAll(TFloatShortMap tfloatshortmap);

    public abstract short get(float f);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract short remove(float f);

    public abstract int size();

    public abstract TFloatSet keySet();

    public abstract float[] keys();

    public abstract float[] keys(float af[]);

    public abstract TShortCollection valueCollection();

    public abstract short[] values();

    public abstract short[] values(short aword0[]);

    public abstract boolean containsValue(short word0);

    public abstract boolean containsKey(float f);

    public abstract TFloatShortIterator iterator();

    public abstract boolean forEachKey(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachValue(TShortProcedure tshortprocedure);

    public abstract boolean forEachEntry(TFloatShortProcedure tfloatshortprocedure);

    public abstract void transformValues(TShortFunction tshortfunction);

    public abstract boolean retainEntries(TFloatShortProcedure tfloatshortprocedure);

    public abstract boolean increment(float f);

    public abstract boolean adjustValue(float f, short word0);

    public abstract short adjustOrPutValue(float f, short word0, short word1);
}
