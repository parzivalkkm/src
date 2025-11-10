// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AvailableExpressions.java

package soot.jimple.toolkits.scalar;

import java.util.List;
import soot.Unit;
import soot.util.Chain;

public interface AvailableExpressions
{

    public abstract List getAvailablePairsBefore(Unit unit);

    public abstract List getAvailablePairsAfter(Unit unit);

    public abstract Chain getAvailableEquivsBefore(Unit unit);

    public abstract Chain getAvailableEquivsAfter(Unit unit);
}
