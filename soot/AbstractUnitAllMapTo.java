// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnitAllMapTo.java

package soot;

import java.util.*;

public class AbstractUnitAllMapTo extends AbstractMap
{

    public AbstractUnitAllMapTo(Object dest)
    {
        this.dest = dest;
    }

    public Object get(Object key)
    {
        return dest;
    }

    public Set entrySet()
    {
        throw new UnsupportedOperationException();
    }

    protected Object dest;
}
