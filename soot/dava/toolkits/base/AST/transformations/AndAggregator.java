// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndAggregator.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.Iterator;
import java.util.List;
import soot.G;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.Stmt;

public class AndAggregator extends DepthFirstAdapter
{

    public AndAggregator()
    {
    }

    public AndAggregator(boolean verbose)
    {
        super(verbose);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode)
    {
    }

    public void outASTIfNode(ASTIfNode node)
    {
        List bodies = node.get_SubBodies();
        if(bodies.size() == 1)
        {
            List body = (List)bodies.get(0);
            if(body.size() == 1)
            {
                ASTNode bodyNode = (ASTNode)body.get(0);
                if(bodyNode instanceof ASTIfNode)
                {
                    ASTCondition outerCond = node.get_Condition();
                    ASTCondition innerCond = ((ASTIfNode)bodyNode).get_Condition();
                    SETNodeLabel outerLabel = node.get_Label();
                    SETNodeLabel innerLabel = ((ASTIfNode)bodyNode).get_Label();
                    SETNodeLabel newLabel = null;
                    if(outerLabel.toString() == null && innerLabel.toString() == null)
                        newLabel = outerLabel;
                    else
                    if(outerLabel.toString() != null && innerLabel.toString() == null)
                        newLabel = outerLabel;
                    else
                    if(outerLabel.toString() == null && innerLabel.toString() != null)
                        newLabel = innerLabel;
                    else
                    if(outerLabel.toString() != null && innerLabel.toString() != null)
                    {
                        newLabel = outerLabel;
                        changeUses(outerLabel.toString(), innerLabel.toString(), bodyNode);
                    }
                    ASTCondition newCond = new ASTAndCondition(outerCond, innerCond);
                    List newBodyList = ((ASTIfNode)bodyNode).get_SubBodies();
                    if(newBodyList.size() == 1)
                    {
                        List newBody = (List)newBodyList.get(0);
                        node.replace(newLabel, newCond, newBody);
                        G.v().ASTTransformations_modified = true;
                    }
                }
            }
        }
    }

    private void changeUses(String to, String from, ASTNode node)
    {
        List subBodies = node.get_SubBodies();
        Iterator it = subBodies.iterator();
label0:
        do
        {
            if(!it.hasNext())
                break;
            if(node instanceof ASTStatementSequenceNode)
            {
                ASTStatementSequenceNode stmtSeq = (ASTStatementSequenceNode)node;
                Iterator iterator = stmtSeq.getStatements().iterator();
                do
                {
                    SETNodeLabel label;
                    String labelBroken;
                    do
                    {
                        DAbruptStmt abStmt;
                        do
                        {
                            Stmt s;
                            do
                            {
                                if(!iterator.hasNext())
                                    continue label0;
                                AugmentedStmt as = (AugmentedStmt)iterator.next();
                                s = as.get_Stmt();
                            } while(!(s instanceof DAbruptStmt));
                            abStmt = (DAbruptStmt)s;
                        } while(!abStmt.is_Break() && !abStmt.is_Continue());
                        label = abStmt.getLabel();
                        labelBroken = label.toString();
                    } while(labelBroken == null || labelBroken.compareTo(from) != 0);
                    label.set_Name(to);
                } while(true);
            }
            List subBodyNodes = null;
            if(node instanceof ASTTryNode)
            {
                soot.dava.internal.AST.ASTTryNode.container subBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
                subBodyNodes = (List)subBody.o;
            } else
            {
                subBodyNodes = (List)it.next();
            }
            Iterator nodesIt = subBodyNodes.iterator();
            while(nodesIt.hasNext()) 
                changeUses(to, from, (ASTNode)nodesIt.next());
        } while(true);
    }
}
