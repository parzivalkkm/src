// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointsToSet.java

package soot;

import java.util.Set;

public interface PointsToSet
{

    public abstract boolean isEmpty();

    public abstract boolean hasNonEmptyIntersection(PointsToSet pointstoset);

    public abstract Set possibleTypes();

    public abstract Set possibleStringConstants();

    public abstract Set possibleClassConstants();
}
