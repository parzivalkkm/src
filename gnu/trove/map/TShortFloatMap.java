// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortFloatMap.java

package gnu.trove.map;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TShortFloatIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.util.Map;

public interface TShortFloatMap
{

    public abstract short getNoEntryKey();

    public abstract float getNoEntryValue();

    public abstract float put(short word0, float f);

    public abstract float putIfAbsent(short word0, float f);

    public abstract void putAll(Map map);

    public abstract void putAll(TShortFloatMap tshortfloatmap);

    public abstract float get(short word0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract float remove(short word0);

    public abstract int size();

    public abstract TShortSet keySet();

    public abstract short[] keys();

    public abstract short[] keys(short aword0[]);

    public abstract TFloatCollection valueCollection();

    public abstract float[] values();

    public abstract float[] values(float af[]);

    public abstract boolean containsValue(float f);

    public abstract boolean containsKey(short word0);

    public abstract TShortFloatIterator iterator();

    public abstract boolean forEachKey(TShortProcedure tshortprocedure);

    public abstract boolean forEachValue(TFloatProcedure tfloatprocedure);

    public abstract boolean forEachEntry(TShortFloatProcedure tshortfloatprocedure);

    public abstract void transformValues(TFloatFunction tfloatfunction);

    public abstract boolean retainEntries(TShortFloatProcedure tshortfloatprocedure);

    public abstract boolean increment(short word0);

    public abstract boolean adjustValue(short word0, float f);

    public abstract float adjustOrPutValue(short word0, float f, float f1);
}
