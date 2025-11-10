// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unit.java

package soot;

import java.io.Serializable;
import java.util.List;
import soot.tagkit.Host;
import soot.util.Switchable;

// Referenced classes of package soot:
//            Context, UnitBox, UnitPrinter

public interface Unit
    extends Switchable, Host, Serializable, Context
{

    public abstract List getUseBoxes();

    public abstract List getDefBoxes();

    public abstract List getUnitBoxes();

    public abstract List getBoxesPointingToThis();

    public abstract void addBoxPointingToThis(UnitBox unitbox);

    public abstract void removeBoxPointingToThis(UnitBox unitbox);

    public abstract void clearUnitBoxes();

    public abstract List getUseAndDefBoxes();

    public abstract Object clone();

    public abstract boolean fallsThrough();

    public abstract boolean branches();

    public abstract void toString(UnitPrinter unitprinter);

    public abstract void redirectJumpsToThisTo(Unit unit);
}
