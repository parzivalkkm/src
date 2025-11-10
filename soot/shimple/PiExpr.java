// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PiExpr.java

package soot.shimple;

import soot.Unit;
import soot.Value;
import soot.toolkits.scalar.ValueUnitPair;

// Referenced classes of package soot.shimple:
//            ShimpleExpr

public interface PiExpr
    extends ShimpleExpr
{

    public abstract ValueUnitPair getArgBox();

    public abstract Value getValue();

    public abstract Unit getCondStmt();

    public abstract Object getTargetKey();

    public abstract void setValue(Value value);

    public abstract void setCondStmt(Unit unit);

    public abstract void setTargetKey(Object obj);
}
