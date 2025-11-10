// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UselessAbruptStmtRemover.java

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
import soot.dava.toolkits.base.AST.traversals.LabelToNodeMapper;
import soot.jimple.Stmt;

// Referenced classes of package soot.dava.toolkits.base.AST.transformations:
//            UselessLabelFinder

public class UselessAbruptStmtRemover extends DepthFirstAdapter
{

    public UselessAbruptStmtRemover()
    {
        finder = null;
    }

    public UselessAbruptStmtRemover(boolean verbose)
    {
        super(verbose);
        finder = null;
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        methodNode = node;
        mapper = new LabelToNodeMapper();
        methodNode.apply(mapper);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Iterator it = node.getStatements().iterator();
        AugmentedStmt remove = null;
        ASTLabeledNode target = null;
        do
        {
            if(!it.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)it.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DAbruptStmt)
            {
                DAbruptStmt abrupt = (DAbruptStmt)s;
                String label = abrupt.getLabel().toString();
                if(label != null)
                {
                    if(it.hasNext())
                        throw new DecompilationException("Dead code detected. Report to developer");
                    Object temp = mapper.getTarget(label);
                    if(temp != null)
                    {
                        target = (ASTLabeledNode)temp;
                        if(finder == null)
                        {
                            finder = new ASTParentNodeFinder();
                            methodNode.apply(finder);
                        }
                        if(DEBUG)
                            System.out.println((new StringBuilder()).append("Starting useless check for abrupt stmt: ").append(abrupt).toString());
                        ASTNode ancestorsParent;
                        for(ASTNode ancestor = node; ancestor != target; ancestor = ancestorsParent)
                        {
                            Object tempParent = finder.getParentOf(ancestor);
                            if(tempParent == null)
                                throw new DecompilationException("Parent found was null!!. Report to Developer");
                            ancestorsParent = (ASTNode)tempParent;
                            if(DEBUG)
                                System.out.println((new StringBuilder()).append("\tCurrent ancestorsParent has type").append(ancestorsParent.getClass()).toString());
                            if(!checkChildLastInParent(ancestor, ancestorsParent))
                            {
                                if(DEBUG)
                                    System.out.println("\t\tCurrent ancestorParent has more children after this ancestor");
                                return;
                            }
                            if((ancestorsParent instanceof ASTWhileNode) || (ancestorsParent instanceof ASTDoWhileNode) || (ancestorsParent instanceof ASTUnconditionalLoopNode) || (ancestorsParent instanceof ASTForLoopNode) || (ancestorsParent instanceof ASTSwitchNode))
                            {
                                if(DEBUG)
                                    System.out.println("\t\tAncestorsParent is a loop shouldnt remove abrupt stmt");
                                return;
                            }
                        }

                        if(DEBUG)
                            System.out.println("\tGot to target without returning means we can remove stmt");
                        remove = as;
                    }
                }
            }
        } while(true);
        if(remove != null)
        {
            List stmts = node.getStatements();
            stmts.remove(remove);
            if(DEBUG)
                System.out.println("\tRemoved abrupt stmt");
            if(target != null)
            {
                if(DEBUG)
                    System.out.println("Invoking findAndKill on the target");
                UselessLabelFinder.v().findAndKill(target);
            }
            G.v().ASTTransformations_modified = true;
            finder = null;
        }
    }

    public boolean checkChildLastInParent(ASTNode child, ASTNode parent)
    {
        List subBodies = parent.get_SubBodies();
        for(Iterator it = subBodies.iterator(); it.hasNext();)
        {
            List subBody = null;
            if(parent instanceof ASTTryNode)
                subBody = (List)((soot.dava.internal.AST.ASTTryNode.container)it.next()).o;
            else
                subBody = (List)it.next();
            if(subBody.contains(child))
                return subBody.indexOf(child) == subBody.size() - 1;
        }

        return false;
    }

    public static boolean DEBUG = false;
    ASTParentNodeFinder finder;
    ASTMethodNode methodNode;
    LabelToNodeMapper mapper;

}
