// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TargetArgInst.java

package soot.baf;

import soot.Unit;
import soot.UnitBox;

// Referenced classes of package soot.baf:
//            Inst

public interface TargetArgInst
    extends Inst
{

    public abstract Unit getTarget();

    public abstract UnitBox getTargetBox();

    public abstract void setTarget(Unit unit);
}
