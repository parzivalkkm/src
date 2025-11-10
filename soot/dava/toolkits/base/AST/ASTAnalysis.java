// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTAnalysis.java

package soot.dava.toolkits.base.AST;

import soot.Value;
import soot.dava.internal.AST.ASTNode;
import soot.jimple.*;

public abstract class ASTAnalysis
{

    public ASTAnalysis()
    {
    }

    public abstract int getAnalysisDepth();

    public void analyseASTNode(ASTNode astnode)
    {
    }

    public void analyseDefinitionStmt(DefinitionStmt definitionstmt)
    {
    }

    public void analyseReturnStmt(ReturnStmt returnstmt)
    {
    }

    public void analyseInvokeStmt(InvokeStmt invokestmt)
    {
    }

    public void analyseThrowStmt(ThrowStmt throwstmt)
    {
    }

    public void analyseStmt(Stmt stmt)
    {
    }

    public void analyseBinopExpr(BinopExpr binopexpr)
    {
    }

    public void analyseUnopExpr(UnopExpr unopexpr)
    {
    }

    public void analyseNewArrayExpr(NewArrayExpr newarrayexpr)
    {
    }

    public void analyseNewMultiArrayExpr(NewMultiArrayExpr newmultiarrayexpr)
    {
    }

    public void analyseInstanceOfExpr(InstanceOfExpr instanceofexpr)
    {
    }

    public void analyseInstanceInvokeExpr(InstanceInvokeExpr instanceinvokeexpr)
    {
    }

    public void analyseInvokeExpr(InvokeExpr invokeexpr)
    {
    }

    public void analyseExpr(Expr expr)
    {
    }

    public void analyseArrayRef(ArrayRef arrayref)
    {
    }

    public void analyseInstanceFieldRef(InstanceFieldRef instancefieldref)
    {
    }

    public void analyseRef(Ref ref)
    {
    }

    public void analyseValue(Value value)
    {
    }

    public static final int ANALYSE_AST = 0;
    public static final int ANALYSE_STMTS = 1;
    public static final int ANALYSE_VALUES = 2;
}
