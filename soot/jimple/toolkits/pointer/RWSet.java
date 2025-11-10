// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RWSet.java

package soot.jimple.toolkits.pointer;

import java.util.Set;
import soot.PointsToSet;
import soot.SootField;

public abstract class RWSet
{

    public RWSet()
    {
    }

    public abstract boolean getCallsNative();

    public abstract boolean setCallsNative();

    public abstract int size();

    public abstract Set getGlobals();

    public abstract Set getFields();

    public abstract PointsToSet getBaseForField(Object obj);

    public abstract boolean hasNonEmptyIntersection(RWSet rwset);

    public abstract boolean union(RWSet rwset);

    public abstract boolean addGlobal(SootField sootfield);

    public abstract boolean addFieldRef(PointsToSet pointstoset, Object obj);

    public abstract boolean isEquivTo(RWSet rwset);
}
