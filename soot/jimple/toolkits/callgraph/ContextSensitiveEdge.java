// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextSensitiveEdge.java

package soot.jimple.toolkits.callgraph;

import soot.*;
import soot.jimple.Stmt;

public interface ContextSensitiveEdge
{

    public abstract Context srcCtxt();

    public abstract SootMethod src();

    public abstract Unit srcUnit();

    public abstract Stmt srcStmt();

    public abstract Context tgtCtxt();

    public abstract SootMethod tgt();

    public abstract Kind kind();
}
