// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Trap.java

package soot;

import java.util.List;

// Referenced classes of package soot:
//            UnitBoxOwner, Unit, UnitBox, SootClass

public interface Trap
    extends UnitBoxOwner
{

    public abstract Unit getBeginUnit();

    public abstract Unit getEndUnit();

    public abstract Unit getHandlerUnit();

    public abstract UnitBox getBeginUnitBox();

    public abstract UnitBox getEndUnitBox();

    public abstract UnitBox getHandlerUnitBox();

    public abstract List getUnitBoxes();

    public abstract SootClass getException();

    public abstract void setBeginUnit(Unit unit);

    public abstract void setEndUnit(Unit unit);

    public abstract void setHandlerUnit(Unit unit);

    public abstract void setException(SootClass sootclass);

    public abstract Object clone();
}
