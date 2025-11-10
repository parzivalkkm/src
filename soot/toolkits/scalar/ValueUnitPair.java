// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueUnitPair.java

package soot.toolkits.scalar;

import soot.*;
import soot.jimple.Jimple;

public class ValueUnitPair extends AbstractValueBox
    implements UnitBox, EquivTo
{

    public ValueUnitPair(Value value, Unit unit)
    {
        setValue(value);
        setUnit(unit);
    }

    public boolean canContainValue(Value value)
    {
        return true;
    }

    public void setUnit(Unit unit)
    {
        if(!canContainUnit(unit))
            throw new RuntimeException((new StringBuilder()).append("Cannot put ").append(unit).append(" in this box").toString());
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

    public boolean canContainUnit(Unit u)
    {
        return true;
    }

    public boolean isBranchTarget()
    {
        return true;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Value = ").append(getValue()).append(", Unit = ").append(getUnit()).toString();
    }

    public void toString(UnitPrinter up)
    {
        super.toString(up);
        up.literal(isBranchTarget() ? ", " : " #");
        up.startUnitBox(this);
        up.unitRef(unit, isBranchTarget());
        up.endUnitBox(this);
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    public boolean equals(Object other)
    {
        return super.equals(other);
    }

    public boolean equivTo(Object other)
    {
        return (other instanceof ValueUnitPair) && ((ValueUnitPair)other).getValue().equivTo(getValue()) && ((ValueUnitPair)other).getUnit().equals(getUnit());
    }

    public int equivHashCode()
    {
        return getUnit().hashCode() * 17 + getValue().equivHashCode() * 101;
    }

    public Object clone()
    {
        Value cv = Jimple.cloneIfNecessary(getValue());
        Unit cu = getUnit();
        return new ValueUnitPair(cv, cu);
    }

    protected Unit unit;
}
