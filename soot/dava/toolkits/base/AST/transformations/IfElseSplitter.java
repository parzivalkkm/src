// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfElseSplitter.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import soot.G;
import soot.dava.DecompilationException;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.traversals.ASTParentNodeFinder;
import soot.jimple.*;

public class IfElseSplitter extends DepthFirstAdapter
{

    public IfElseSplitter()
    {
        targeted = false;
        transform = false;
    }

    public IfElseSplitter(boolean verbose)
    {
        super(verbose);
        targeted = false;
        transform = false;
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        methodNode = node;
    }

    public void outASTMethodNode(ASTMethodNode a)
    {
        if(!transform)
            return;
        List parentBodies = parent.get_SubBodies();
        Iterator it = parentBodies.iterator();
        do
        {
            if(!it.hasNext())
                break;
            List subBody = null;
            if(parent instanceof ASTTryNode)
                subBody = (List)((soot.dava.internal.AST.ASTTryNode.container)it.next()).o;
            else
                subBody = (List)it.next();
            if(subBody.indexOf(toReplace) > -1)
            {
                subBody.add(subBody.indexOf(toReplace), toInsert);
                subBody.addAll(subBody.indexOf(toReplace), bodyAfterInsert);
                subBody.remove(toReplace);
                G.v().ASTTransformations_modified = true;
            }
        } while(true);
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        if(transform)
            return;
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 2)
            throw new DecompilationException("IfelseNode without two subBodies. report to developer");
        List ifBody = (List)subBodies.get(0);
        List elseBody = (List)subBodies.get(1);
        boolean patternMatched = tryBodyPattern(ifBody, node.get_Label(), elseBody);
        List newIfBody = null;
        List outerScopeBody = null;
        boolean negateIfCondition = false;
        if(patternMatched)
        {
            if(DEBUG)
                System.out.println("First pattern matched");
            newIfBody = ifBody;
            outerScopeBody = elseBody;
            negateIfCondition = false;
        } else
        {
            patternMatched = tryBodyPattern(elseBody, node.get_Label(), ifBody);
            if(patternMatched)
            {
                if(DEBUG)
                    System.out.println("Second pattern matched");
                newIfBody = elseBody;
                outerScopeBody = ifBody;
                negateIfCondition = true;
            }
        }
        if(newIfBody != null && outerScopeBody != null)
        {
            ASTCondition cond = node.get_Condition();
            if(negateIfCondition)
                cond.flip();
            ASTIfNode newNode = new ASTIfNode(node.get_Label(), cond, newIfBody);
            if(DEBUG)
            {
                System.out.println((new StringBuilder()).append("New IF Node is: ").append(newNode.toString()).toString());
                System.out.println("Outer scope body list is:\n");
                for(int i = 0; i < outerScopeBody.size(); i++)
                    System.out.println((new StringBuilder()).append("\n\n ").append(outerScopeBody.get(i).toString()).toString());

            }
            ASTParentNodeFinder finder = new ASTParentNodeFinder();
            methodNode.apply(finder);
            Object returned = finder.getParentOf(node);
            if(returned == null)
                return;
            parent = (ASTNode)returned;
            toReplace = node;
            toInsert = newNode;
            bodyAfterInsert = outerScopeBody;
            transform = true;
        }
    }

    public boolean tryBodyPattern(List body, SETNodeLabel label, List otherBody)
    {
        Stmt lastStmt = getLastStmt(body);
        return lastStmt != null && ((lastStmt instanceof ReturnStmt) || (lastStmt instanceof ReturnVoidStmt) || (lastStmt instanceof DAbruptStmt)) && !bodyTargetsLabel(label, body) && !bodyTargetsLabel(label, otherBody);
    }

    public boolean bodyTargetsLabel(SETNodeLabel label, List body)
    {
        if(label == null || label.toString() == null)
            return false;
        final String strLabel = label.toString();
        Iterator it = body.iterator();
        targeted = false;
        do
        {
            if(!it.hasNext())
                break;
            ASTNode temp = (ASTNode)it.next();
            temp.apply(new DepthFirstAdapter() {

                public void inStmt(Stmt s)
                {
                    if(!(s instanceof DAbruptStmt))
                        return;
                    DAbruptStmt abrupt = (DAbruptStmt)s;
                    SETNodeLabel label = abrupt.getLabel();
                    if(label != null && label.toString() != null && label.toString().equals(strLabel))
                        targeted = true;
                }

                final String val$strLabel;
                final IfElseSplitter this$0;

            
            {
                this.this$0 = IfElseSplitter.this;
                strLabel = s;
                super();
            }
            }
);
        } while(!targeted);
        return targeted;
    }

    public Stmt getLastStmt(List body)
    {
        if(body.size() == 0)
            return null;
        ASTNode lastNode = (ASTNode)body.get(body.size() - 1);
        if(!(lastNode instanceof ASTStatementSequenceNode))
            return null;
        ASTStatementSequenceNode stmtNode = (ASTStatementSequenceNode)lastNode;
        List stmts = stmtNode.getStatements();
        if(stmts.size() == 0)
        {
            return null;
        } else
        {
            AugmentedStmt lastStmt = (AugmentedStmt)stmts.get(stmts.size() - 1);
            return lastStmt.get_Stmt();
        }
    }

    public static boolean DEBUG = false;
    boolean targeted;
    ASTMethodNode methodNode;
    ASTNode parent;
    ASTIfElseNode toReplace;
    ASTIfNode toInsert;
    List bodyAfterInsert;
    boolean transform;

}
