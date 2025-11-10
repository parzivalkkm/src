// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FinalFieldDefinition.java

package soot.dava.toolkits.base.AST.transformations;

import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.grimp.internal.GAssignStmt;
import soot.jimple.DefinitionStmt;
import soot.jimple.InvokeExpr;

class MethodCallFinder extends DepthFirstAdapter
{

    public MethodCallFinder(GAssignStmt def)
    {
        foundIt = false;
        anyMethodCalls = false;
        this.def = def;
    }

    public MethodCallFinder(boolean verbose, GAssignStmt def)
    {
        super(verbose);
        foundIt = false;
        anyMethodCalls = false;
        this.def = def;
    }

    public void outDefinitionStmt(DefinitionStmt s)
    {
        if((s instanceof GAssignStmt) && ((GAssignStmt)s).equals(def))
            foundIt = true;
    }

    public void inInvokeExpr(InvokeExpr ie)
    {
        if(foundIt)
            anyMethodCalls = true;
    }

    public boolean anyMethodCalls()
    {
        return anyMethodCalls;
    }

    GAssignStmt def;
    boolean foundIt;
    boolean anyMethodCalls;
}
