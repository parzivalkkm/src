// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnitBox.java

package soot;


// Referenced classes of package soot:
//            UnitBox, Unit, UnitPrinter

public abstract class AbstractUnitBox
    implements UnitBox
{

    public AbstractUnitBox()
    {
    }

    public boolean isBranchTarget()
    {
        return true;
    }

    public void setUnit(Unit unit)
    {
        if(!canContainUnit(unit))
            throw new RuntimeException("attempting to put invalid unit in UnitBox");
        if(this.unit != null)
            this.unit.removeBoxPointingToThis(this);
        this.unit = unit;
        if(this.unit != null)
            this.unit.addBoxPointingToThis(this);
    }

    public Unit getUnit()
    {
        return unit;
    }

    public void toString(UnitPrinter up)
    {
        up.startUnitBox(this);
        up.unitRef(unit, isBranchTarget());
        up.endUnitBox(this);
    }

    protected Unit unit;
}
