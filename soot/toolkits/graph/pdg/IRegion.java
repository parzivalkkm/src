// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IRegion.java

package soot.toolkits.graph.pdg;

import java.util.List;
import soot.*;
import soot.toolkits.graph.UnitGraph;

public interface IRegion
{

    public abstract SootMethod getSootMethod();

    public abstract SootClass getSootClass();

    public abstract UnitGraph getUnitGraph();

    public abstract List getUnits();

    public abstract List getUnits(Unit unit, Unit unit1);

    public abstract List getBlocks();

    public abstract Unit getLast();

    public abstract Unit getFirst();

    public abstract int getID();

    public abstract boolean occursBefore(Unit unit, Unit unit1);

    public abstract void setParent(IRegion iregion);

    public abstract IRegion getParent();

    public abstract void addChildRegion(IRegion iregion);

    public abstract List getChildRegions();
}
