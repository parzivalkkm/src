// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SValueUnitPair.java

package soot.shimple.internal;

import soot.Unit;
import soot.Value;
import soot.toolkits.scalar.ValueUnitPair;

// Referenced classes of package soot.shimple.internal:
//            SUnitBox

public class SValueUnitPair extends ValueUnitPair
    implements SUnitBox
{

    public SValueUnitPair(Value value, Unit unit)
    {
        super(value, unit);
        setUnitChanged(true);
    }

    public boolean isBranchTarget()
    {
        return false;
    }

    public void setUnit(Unit u)
    {
        super.setUnit(u);
        setUnitChanged(true);
    }

    public boolean isUnitChanged()
    {
        return unitChanged;
    }

    public void setUnitChanged(boolean unitChanged)
    {
        this.unitChanged = unitChanged;
    }

    protected boolean unitChanged;
}
