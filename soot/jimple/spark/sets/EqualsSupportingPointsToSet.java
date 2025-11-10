// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EqualsSupportingPointsToSet.java

package soot.jimple.spark.sets;

import soot.PointsToSet;

public interface EqualsSupportingPointsToSet
    extends PointsToSet
{

    public abstract int pointsToSetHashCode();

    public abstract boolean pointsToSetEquals(Object obj);
}
