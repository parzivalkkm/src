// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteCharMap.java

package gnu.trove.map;

import gnu.trove.TCharCollection;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TByteCharIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.util.Map;

public interface TByteCharMap
{

    public abstract byte getNoEntryKey();

    public abstract char getNoEntryValue();

    public abstract char put(byte byte0, char c);

    public abstract char putIfAbsent(byte byte0, char c);

    public abstract void putAll(Map map);

    public abstract void putAll(TByteCharMap tbytecharmap);

    public abstract char get(byte byte0);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract char remove(byte byte0);

    public abstract int size();

    public abstract TByteSet keySet();

    public abstract byte[] keys();

    public abstract byte[] keys(byte abyte0[]);

    public abstract TCharCollection valueCollection();

    public abstract char[] values();

    public abstract char[] values(char ac[]);

    public abstract boolean containsValue(char c);

    public abstract boolean containsKey(byte byte0);

    public abstract TByteCharIterator iterator();

    public abstract boolean forEachKey(TByteProcedure tbyteprocedure);

    public abstract boolean forEachValue(TCharProcedure tcharprocedure);

    public abstract boolean forEachEntry(TByteCharProcedure tbytecharprocedure);

    public abstract void transformValues(TCharFunction tcharfunction);

    public abstract boolean retainEntries(TByteCharProcedure tbytecharprocedure);

    public abstract boolean increment(byte byte0);

    public abstract boolean adjustValue(byte byte0, char c);

    public abstract char adjustOrPutValue(byte byte0, char c, char c1);
}
