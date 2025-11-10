// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapDifference.java

package com.google.common.collect;

import java.util.Map;

public interface MapDifference
{
    public static interface ValueDifference
    {

        public abstract Object leftValue();

        public abstract Object rightValue();

        public abstract boolean equals(Object obj);

        public abstract int hashCode();
    }


    public abstract boolean areEqual();

    public abstract Map entriesOnlyOnLeft();

    public abstract Map entriesOnlyOnRight();

    public abstract Map entriesInCommon();

    public abstract Map entriesDiffering();

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
