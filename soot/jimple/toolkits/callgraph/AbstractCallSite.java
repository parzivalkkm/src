// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCallSite.java

package soot.jimple.toolkits.callgraph;

import soot.SootMethod;
import soot.jimple.Stmt;

public class AbstractCallSite
{

    public AbstractCallSite(Stmt stmt, SootMethod container)
    {
        this.stmt = stmt;
        this.container = container;
    }

    public Stmt getStmt()
    {
        return stmt;
    }

    public SootMethod getContainer()
    {
        return container;
    }

    public String toString()
    {
        return stmt != null ? stmt.toString() : "<null>";
    }

    protected Stmt stmt;
    protected SootMethod container;
}
