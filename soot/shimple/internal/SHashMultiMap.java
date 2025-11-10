// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SHashMultiMap.java

package soot.shimple.internal;

import java.util.LinkedHashSet;
import java.util.Set;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

public class SHashMultiMap extends HashMultiMap
{

    public SHashMultiMap()
    {
    }

    public SHashMultiMap(MultiMap m)
    {
        super(m);
    }

    protected Set newSet()
    {
        return new LinkedHashSet(4);
    }

    private static final long serialVersionUID = 0xf40e4960d2d57af5L;
}
