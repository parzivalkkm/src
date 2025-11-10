// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteObjectMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TByteObjectIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.util.Collection;
import java.util.Map;

public interface TByteObjectMap
{

    public abstract byte getNoEntryKey();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(byte byte0);

    public abstract boolean containsValue(Object obj);

    public abstract Object get(byte byte0);

    public abstract Object put(byte byte0, Object obj);

    public abstract Object putIfAbsent(byte byte0, Object obj);

    public abstract Object remove(byte byte0);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteObjectMap tbyteobjectmap);

    public abstract void clear();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract Collection valueCollection();

    public abstract Object[] values();

    public abstract Object[] values(Object aobj[]);

    public abstract TByteObjectIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TByteObjectProcedure tbyteobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);

    public abstract boolean retainEntries(TByteObjectProcedure tbyteobjectprocedure);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
