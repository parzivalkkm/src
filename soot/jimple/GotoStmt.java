// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GotoStmt.java

package soot.jimple;

import soot.Unit;
import soot.UnitBox;

// Referenced classes of package soot.jimple:
//            Stmt

public interface GotoStmt
    extends Stmt
{

    public abstract Unit getTarget();

    public abstract void setTarget(Unit unit);

    public abstract UnitBox getTargetBox();
}
