// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchInst.java

package soot.baf;

import java.util.List;
import soot.Unit;
import soot.UnitBox;

// Referenced classes of package soot.baf:
//            Inst

public interface SwitchInst
    extends Inst
{

    public abstract Unit getDefaultTarget();

    public abstract void setDefaultTarget(Unit unit);

    public abstract UnitBox getDefaultTargetBox();

    public abstract int getTargetCount();

    public abstract List getTargets();

    public abstract Unit getTarget(int i);

    public abstract void setTarget(int i, Unit unit);

    public abstract void setTargets(List list);

    public abstract UnitBox getTargetBox(int i);
}
