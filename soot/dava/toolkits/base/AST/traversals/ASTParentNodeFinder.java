// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTParentNodeFinder.java

package soot.dava.toolkits.base.AST.traversals;

import java.util.HashMap;
import java.util.Stack;
import soot.dava.internal.AST.*;
import soot.dava.internal.javaRep.DVariableDeclarationStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.*;

public class ASTParentNodeFinder extends DepthFirstAdapter
{

    public ASTParentNodeFinder()
    {
        parentOf = new HashMap();
        parentStack = new Stack();
    }

    public ASTParentNodeFinder(boolean verbose)
    {
        super(verbose);
        parentOf = new HashMap();
        parentStack = new Stack();
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        parentOf.put(node, null);
        parentStack.push(node);
    }

    public void outASTMethodNode(ASTMethodNode node)
    {
        parentStack.pop();
    }

    public void inASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        parentStack.pop();
    }

    public void inASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        parentStack.pop();
    }

    public void inASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        parentStack.pop();
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTSwitchNode(ASTSwitchNode node)
    {
        parentStack.pop();
    }

    public void inASTIfNode(ASTIfNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTIfNode(ASTIfNode node)
    {
        parentStack.pop();
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        parentStack.pop();
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        parentStack.pop();
    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTForLoopNode(ASTForLoopNode node)
    {
        parentStack.pop();
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        parentStack.pop();
    }

    public void inASTTryNode(ASTTryNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTTryNode(ASTTryNode node)
    {
        parentStack.pop();
    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        parentOf.put(node, parentStack.peek());
        parentStack.push(node);
    }

    public void outASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        parentStack.pop();
    }

    public void inDefinitionStmt(DefinitionStmt s)
    {
        parentOf.put(s, parentStack.peek());
    }

    public void inReturnStmt(ReturnStmt s)
    {
        parentOf.put(s, parentStack.peek());
    }

    public void inInvokeStmt(InvokeStmt s)
    {
        parentOf.put(s, parentStack.peek());
    }

    public void inThrowStmt(ThrowStmt s)
    {
        parentOf.put(s, parentStack.peek());
    }

    public void inDVariableDeclarationStmt(DVariableDeclarationStmt s)
    {
        parentOf.put(s, parentStack.peek());
    }

    public void inStmt(Stmt s)
    {
        parentOf.put(s, parentStack.peek());
    }

    public Object getParentOf(Object statementOrNode)
    {
        return parentOf.get(statementOrNode);
    }

    HashMap parentOf;
    Stack parentStack;
}
