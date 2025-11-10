// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Union.java

package soot.jimple.toolkits.pointer;

import java.util.Set;
import soot.PointsToSet;

public abstract class Union
    implements PointsToSet
{

    public Union()
    {
    }

    public abstract boolean addAll(PointsToSet pointstoset);

    public static boolean hasNonEmptyIntersection(PointsToSet s1, PointsToSet s2)
    {
        if(s1 == null)
            return false;
        if(s1 instanceof Union)
            return s1.hasNonEmptyIntersection(s2);
        if(s2 == null)
            return false;
        else
            return s2.hasNonEmptyIntersection(s1);
    }

    public Set possibleStringConstants()
    {
        return null;
    }

    public Set possibleClassConstants()
    {
        return null;
    }
}
