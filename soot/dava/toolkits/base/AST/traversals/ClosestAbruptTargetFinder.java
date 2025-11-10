// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClosestAbruptTargetFinder.java

package soot.dava.toolkits.base.AST.traversals;

import java.util.ArrayList;
import java.util.HashMap;
import soot.G;
import soot.Singletons;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.Stmt;

public class ClosestAbruptTargetFinder extends DepthFirstAdapter
{

    public ClosestAbruptTargetFinder(soot.Singletons.Global g)
    {
        closestNode = new HashMap();
        nodeStack = new ArrayList();
    }

    public static ClosestAbruptTargetFinder v()
    {
        return G.v().soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder();
    }

    public ASTNode getTarget(DAbruptStmt ab)
    {
        Object node = closestNode.get(ab);
        if(node != null)
            return (ASTNode)node;
        else
            throw new RuntimeException("Unable to find target for AbruptStmt");
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        nodeStack.add(node);
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        nodeStack.add(node);
    }

    public void inASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        nodeStack.add(node);
    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        nodeStack.add(node);
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        nodeStack.add(node);
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        if(nodeStack.isEmpty())
        {
            throw new RuntimeException("trying to remove node from empty stack: ClosestBreakTargetFinder");
        } else
        {
            nodeStack.remove(nodeStack.size() - 1);
            return;
        }
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        if(nodeStack.isEmpty())
        {
            throw new RuntimeException("trying to remove node from empty stack: ClosestBreakTargetFinder");
        } else
        {
            nodeStack.remove(nodeStack.size() - 1);
            return;
        }
    }

    public void outASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        if(nodeStack.isEmpty())
        {
            throw new RuntimeException("trying to remove node from empty stack: ClosestBreakTargetFinder");
        } else
        {
            nodeStack.remove(nodeStack.size() - 1);
            return;
        }
    }

    public void outASTForLoopNode(ASTForLoopNode node)
    {
        if(nodeStack.isEmpty())
        {
            throw new RuntimeException("trying to remove node from empty stack: ClosestBreakTargetFinder");
        } else
        {
            nodeStack.remove(nodeStack.size() - 1);
            return;
        }
    }

    public void outASTSwitchNode(ASTSwitchNode node)
    {
        if(nodeStack.isEmpty())
        {
            throw new RuntimeException("trying to remove node from empty stack: ClosestBreakTargetFinder");
        } else
        {
            nodeStack.remove(nodeStack.size() - 1);
            return;
        }
    }

    public void inStmt(Stmt s)
    {
        if(s instanceof DAbruptStmt)
        {
            DAbruptStmt ab = (DAbruptStmt)s;
            SETNodeLabel label = ab.getLabel();
            if(label != null && label.toString() != null)
                return;
            if(ab.is_Break())
            {
                int index = nodeStack.size() - 1;
                if(index < 0)
                    throw new RuntimeException((new StringBuilder()).append("nodeStack empty??").append(nodeStack.toString()).toString());
                ASTNode currentNode = (ASTNode)nodeStack.get(nodeStack.size() - 1);
                closestNode.put(ab, currentNode);
            } else
            if(ab.is_Continue())
            {
                int index = nodeStack.size() - 1;
                if(index < 0)
                    throw new RuntimeException((new StringBuilder()).append("nodeStack empty??").append(nodeStack.toString()).toString());
                ASTNode currentNode;
                for(currentNode = (ASTNode)nodeStack.get(index); currentNode instanceof ASTSwitchNode;)
                    if(index > 0)
                    {
                        index--;
                        currentNode = (ASTNode)nodeStack.get(index);
                    } else
                    {
                        throw new RuntimeException("Unable to find closest break Target");
                    }

                closestNode.put(ab, currentNode);
            }
        }
    }

    HashMap closestNode;
    ArrayList nodeStack;
}
