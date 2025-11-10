// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefinitionStmt.java

package soot.jimple;

import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.jimple:
//            Stmt

public interface DefinitionStmt
    extends Stmt
{

    public abstract Value getLeftOp();

    public abstract Value getRightOp();

    public abstract ValueBox getLeftOpBox();

    public abstract ValueBox getRightOpBox();
}
