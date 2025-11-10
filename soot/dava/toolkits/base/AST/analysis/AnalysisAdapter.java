// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnalysisAdapter.java

package soot.dava.toolkits.base.AST.analysis;

import soot.Type;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.internal.javaRep.DVariableDeclarationStmt;
import soot.jimple.*;

// Referenced classes of package soot.dava.toolkits.base.AST.analysis:
//            Analysis

public class AnalysisAdapter
    implements Analysis
{

    public AnalysisAdapter()
    {
    }

    public void defaultCase(Object obj)
    {
    }

    public void caseASTMethodNode(ASTMethodNode node)
    {
        defaultCase(node);
    }

    public void caseASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        defaultCase(node);
    }

    public void caseASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        defaultCase(node);
    }

    public void caseASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        defaultCase(node);
    }

    public void caseASTSwitchNode(ASTSwitchNode node)
    {
        defaultCase(node);
    }

    public void caseASTIfNode(ASTIfNode node)
    {
        defaultCase(node);
    }

    public void caseASTIfElseNode(ASTIfElseNode node)
    {
        defaultCase(node);
    }

    public void caseASTWhileNode(ASTWhileNode node)
    {
        defaultCase(node);
    }

    public void caseASTForLoopNode(ASTForLoopNode node)
    {
        defaultCase(node);
    }

    public void caseASTDoWhileNode(ASTDoWhileNode node)
    {
        defaultCase(node);
    }

    public void caseASTTryNode(ASTTryNode node)
    {
        defaultCase(node);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        defaultCase(node);
    }

    public void caseASTUnaryCondition(ASTUnaryCondition uc)
    {
        defaultCase(uc);
    }

    public void caseASTBinaryCondition(ASTBinaryCondition bc)
    {
        defaultCase(bc);
    }

    public void caseASTAndCondition(ASTAndCondition ac)
    {
        defaultCase(ac);
    }

    public void caseASTOrCondition(ASTOrCondition oc)
    {
        defaultCase(oc);
    }

    public void caseType(Type t)
    {
        defaultCase(t);
    }

    public void caseDefinitionStmt(DefinitionStmt s)
    {
        defaultCase(s);
    }

    public void caseReturnStmt(ReturnStmt s)
    {
        defaultCase(s);
    }

    public void caseInvokeStmt(InvokeStmt s)
    {
        defaultCase(s);
    }

    public void caseThrowStmt(ThrowStmt s)
    {
        defaultCase(s);
    }

    public void caseDVariableDeclarationStmt(DVariableDeclarationStmt s)
    {
        defaultCase(s);
    }

    public void caseStmt(Stmt s)
    {
        defaultCase(s);
    }

    public void caseValue(Value v)
    {
        defaultCase(v);
    }

    public void caseExpr(Expr e)
    {
        defaultCase(e);
    }

    public void caseRef(Ref r)
    {
        defaultCase(r);
    }

    public void caseBinopExpr(BinopExpr be)
    {
        defaultCase(be);
    }

    public void caseUnopExpr(UnopExpr ue)
    {
        defaultCase(ue);
    }

    public void caseNewArrayExpr(NewArrayExpr nae)
    {
        defaultCase(nae);
    }

    public void caseNewMultiArrayExpr(NewMultiArrayExpr nmae)
    {
        defaultCase(nmae);
    }

    public void caseInstanceOfExpr(InstanceOfExpr ioe)
    {
        defaultCase(ioe);
    }

    public void caseInvokeExpr(InvokeExpr ie)
    {
        defaultCase(ie);
    }

    public void caseInstanceInvokeExpr(InstanceInvokeExpr iie)
    {
        defaultCase(iie);
    }

    public void caseCastExpr(CastExpr ce)
    {
        defaultCase(ce);
    }

    public void caseArrayRef(ArrayRef ar)
    {
        defaultCase(ar);
    }

    public void caseInstanceFieldRef(InstanceFieldRef ifr)
    {
        defaultCase(ifr);
    }

    public void caseStaticFieldRef(StaticFieldRef sfr)
    {
        defaultCase(sfr);
    }
}
