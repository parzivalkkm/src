// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitBox.java

package soot;

import java.io.Serializable;

// Referenced classes of package soot:
//            Unit, UnitPrinter

public interface UnitBox
    extends Serializable
{

    public abstract void setUnit(Unit unit);

    public abstract Unit getUnit();

    public abstract boolean canContainUnit(Unit unit);

    public abstract boolean isBranchTarget();

    public abstract void toString(UnitPrinter unitprinter);
}
