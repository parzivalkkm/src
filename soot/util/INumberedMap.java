// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   INumberedMap.java

package soot.util;

import java.util.Iterator;

// Referenced classes of package soot.util:
//            Numberable

public interface INumberedMap
{

    public abstract boolean put(Numberable numberable, Object obj);

    public abstract Object get(Numberable numberable);

    public abstract Iterator keyIterator();

    public abstract void remove(Numberable numberable);
}
