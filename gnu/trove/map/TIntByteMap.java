// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TIntByteIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.util.Map;

public interface TIntByteMap
{

    public abstract int getNoEntryKey();

    public abstract byte getNoEntryValue();

    public abstract byte put(int i, byte byte0);

    public abstract byte putIfAbsent(int i, byte byte0);

    public abstract void putAll(Map map);

    public abstract void putAll(TIntByteMap tintbytemap);

    public abstract byte get(int i);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract byte remove(int i);

    public abstract int size();

    public abstract TIntSet keySet();

    public abstract int[] keys();

    public abstract int[] keys(int ai[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract boolean containsValue(byte byte0);

    public abstract boolean containsKey(int i);

    public abstract TIntByteIterator iterator();

    public abstract boolean forEachKey(TIntProcedure tintprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TIntByteProcedure tintbyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TIntByteProcedure tintbyteprocedure);

    public abstract boolean increment(int i);

    public abstract boolean adjustValue(int i, byte byte0);

    public abstract byte adjustOrPutValue(int i, byte byte0, byte byte1);
}
