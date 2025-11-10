// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteIntMap.java

package gnu.trove.map;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TByteIntIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.util.Map;

public interface TByteIntMap
{

    public abstract byte getNoEntryKey();

    public abstract int getNoEntryValue();

    public abstract int put(byte byte0, int i);

    public abstract int putIfAbsent(byte byte0, int i);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteIntMap tbyteintmap);

    public abstract int get(byte byte0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int remove(byte byte0);

    public abstract int size();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract TIntCollection valueCollection();

    public abstract int[] values();

    public abstract int[] values(int ai[]);

    public abstract boolean containsValue(int i);

    public abstract boolean containsKey(byte byte0);

    public abstract TByteIntIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TIntProcedure tintprocedure);

    public abstract boolean forEachEntry(TByteIntProcedure tbyteintprocedure);

    public abstract void transformValues(TIntFunction tintfunction);

    public abstract boolean retainEntries(TByteIntProcedure tbyteintprocedure);

    public abstract boolean increment(byte byte0);

    public abstract boolean adjustValue(byte byte0, int i);

    public abstract int adjustOrPutValue(byte byte0, int i, int j);
}
