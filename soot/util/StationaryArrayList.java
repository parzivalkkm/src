// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StationaryArrayList.java

package soot.util;

import java.util.ArrayList;

public class StationaryArrayList extends ArrayList
{

    public StationaryArrayList()
    {
    }

    public int hashCode()
    {
        return System.identityHashCode(this);
    }

    public boolean equals(Object other)
    {
        return this == other;
    }
}
