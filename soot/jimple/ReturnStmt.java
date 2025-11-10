// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReturnStmt.java

package soot.jimple;

import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.jimple:
//            Stmt

public interface ReturnStmt
    extends Stmt
{

    public abstract ValueBox getOpBox();

    public abstract void setOp(Value value);

    public abstract Value getOp();
}
