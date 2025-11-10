// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TObjectByteIterator;
import gnu.trove.procedure.*;
import java.util.Map;
import java.util.Set;

public interface TObjectByteMap
{

    public abstract byte getNoEntryValue();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(byte byte0);

    public abstract byte get(Object obj);

    public abstract byte put(Object obj, byte byte0);

    public abstract byte putIfAbsent(Object obj, byte byte0);

    public abstract byte remove(Object obj);

    public abstract void putAll(Map map);

    public abstract void putAll(TObjectByteMap tobjectbytemap);

    public abstract void clear();

    public abstract Set keySet();

    public abstract Object[] keys();

    public abstract Object[] keys(Object aobj[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract TObjectByteIterator iterator();

    public abstract boolean increment(Object obj);

    public abstract boolean adjustValue(Object obj, byte byte0);

    public abstract byte adjustOrPutValue(Object obj, byte byte0, byte byte1);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TObjectByteProcedure tobjectbyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TObjectByteProcedure tobjectbyteprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
