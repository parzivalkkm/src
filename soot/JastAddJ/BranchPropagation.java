// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BranchPropagation.java

package soot.JastAddJ;

import java.util.ArrayList;
import java.util.Collection;

// Referenced classes of package soot.JastAddJ:
//            Stmt, ContinueStmt, BreakStmt

public interface BranchPropagation
{

    public abstract void collectBranches(Collection collection);

    public abstract Stmt branchTarget(Stmt stmt);

    public abstract void collectFinally(Stmt stmt, ArrayList arraylist);

    public abstract Collection targetContinues();

    public abstract Collection targetBreaks();

    public abstract Collection targetBranches();

    public abstract Collection escapedBranches();

    public abstract Collection branches();

    public abstract boolean targetOf(ContinueStmt continuestmt);

    public abstract boolean targetOf(BreakStmt breakstmt);
}
