// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharByteMap.java

package gnu.trove.map;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TCharByteIterator;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.util.Map;

public interface TCharByteMap
{

    public abstract char getNoEntryKey();

    public abstract byte getNoEntryValue();

    public abstract byte put(char c, byte byte0);

    public abstract byte putIfAbsent(char c, byte byte0);

    public abstract void putAll(Map map);

    public abstract void putAll(TCharByteMap tcharbytemap);

    public abstract byte get(char c);

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract byte remove(char c);

    public abstract int size();

    public abstract TCharSet keySet();

    public abstract char[] keys();

    public abstract char[] keys(char ac[]);

    public abstract TByteCollection valueCollection();

    public abstract byte[] values();

    public abstract byte[] values(byte abyte0[]);

    public abstract boolean containsValue(byte byte0);

    public abstract boolean containsKey(char c);

    public abstract TCharByteIterator iterator();

    public abstract boolean forEachKey(TCharProcedure tcharprocedure);

    public abstract boolean forEachValue(TByteProcedure tbyteprocedure);

    public abstract boolean forEachEntry(TCharByteProcedure tcharbyteprocedure);

    public abstract void transformValues(TByteFunction tbytefunction);

    public abstract boolean retainEntries(TCharByteProcedure tcharbyteprocedure);

    public abstract boolean increment(char c);

    public abstract boolean adjustValue(char c, byte byte0);

    public abstract byte adjustOrPutValue(char c, byte byte0, byte byte1);
}
