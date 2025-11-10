// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfStmt.java

package soot.jimple;

import soot.*;

// Referenced classes of package soot.jimple:
//            Stmt

public interface IfStmt
    extends Stmt
{

    public abstract Value getCondition();

    public abstract void setCondition(Value value);

    public abstract ValueBox getConditionBox();

    public abstract Stmt getTarget();

    public abstract void setTarget(Unit unit);

    public abstract UnitBox getTargetBox();
}
