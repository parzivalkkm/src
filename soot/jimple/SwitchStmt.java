// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchStmt.java

package soot.jimple;

import java.util.List;
import soot.*;

// Referenced classes of package soot.jimple:
//            Stmt

public interface SwitchStmt
    extends Stmt
{

    public abstract Unit getDefaultTarget();

    public abstract void setDefaultTarget(Unit unit);

    public abstract UnitBox getDefaultTargetBox();

    public abstract Value getKey();

    public abstract void setKey(Value value);

    public abstract ValueBox getKeyBox();

    public abstract List getTargets();

    public abstract Unit getTarget(int i);

    public abstract void setTarget(int i, Unit unit);

    public abstract UnitBox getTargetBox(int i);
}
