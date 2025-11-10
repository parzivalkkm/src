// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Analysis.java

package soot.dava.toolkits.base.AST.analysis;

import soot.Type;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.internal.javaRep.DVariableDeclarationStmt;
import soot.jimple.*;

public interface Analysis
{

    public abstract void caseASTMethodNode(ASTMethodNode astmethodnode);

    public abstract void caseASTSynchronizedBlockNode(ASTSynchronizedBlockNode astsynchronizedblocknode);

    public abstract void caseASTLabeledBlockNode(ASTLabeledBlockNode astlabeledblocknode);

    public abstract void caseASTUnconditionalLoopNode(ASTUnconditionalLoopNode astunconditionalloopnode);

    public abstract void caseASTSwitchNode(ASTSwitchNode astswitchnode);

    public abstract void caseASTIfNode(ASTIfNode astifnode);

    public abstract void caseASTIfElseNode(ASTIfElseNode astifelsenode);

    public abstract void caseASTWhileNode(ASTWhileNode astwhilenode);

    public abstract void caseASTForLoopNode(ASTForLoopNode astforloopnode);

    public abstract void caseASTDoWhileNode(ASTDoWhileNode astdowhilenode);

    public abstract void caseASTTryNode(ASTTryNode asttrynode);

    public abstract void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode);

    public abstract void caseASTUnaryCondition(ASTUnaryCondition astunarycondition);

    public abstract void caseASTBinaryCondition(ASTBinaryCondition astbinarycondition);

    public abstract void caseASTAndCondition(ASTAndCondition astandcondition);

    public abstract void caseASTOrCondition(ASTOrCondition astorcondition);

    public abstract void caseType(Type type);

    public abstract void caseDefinitionStmt(DefinitionStmt definitionstmt);

    public abstract void caseReturnStmt(ReturnStmt returnstmt);

    public abstract void caseInvokeStmt(InvokeStmt invokestmt);

    public abstract void caseThrowStmt(ThrowStmt throwstmt);

    public abstract void caseDVariableDeclarationStmt(DVariableDeclarationStmt dvariabledeclarationstmt);

    public abstract void caseStmt(Stmt stmt);

    public abstract void caseValue(Value value);

    public abstract void caseExpr(Expr expr);

    public abstract void caseRef(Ref ref);

    public abstract void caseBinopExpr(BinopExpr binopexpr);

    public abstract void caseUnopExpr(UnopExpr unopexpr);

    public abstract void caseNewArrayExpr(NewArrayExpr newarrayexpr);

    public abstract void caseNewMultiArrayExpr(NewMultiArrayExpr newmultiarrayexpr);

    public abstract void caseInstanceOfExpr(InstanceOfExpr instanceofexpr);

    public abstract void caseInvokeExpr(InvokeExpr invokeexpr);

    public abstract void caseInstanceInvokeExpr(InstanceInvokeExpr instanceinvokeexpr);

    public abstract void caseCastExpr(CastExpr castexpr);

    public abstract void caseArrayRef(ArrayRef arrayref);

    public abstract void caseInstanceFieldRef(InstanceFieldRef instancefieldref);

    public abstract void caseStaticFieldRef(StaticFieldRef staticfieldref);
}
