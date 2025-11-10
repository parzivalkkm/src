// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrAggregatorOne.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.G;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.Stmt;

// Referenced classes of package soot.dava.toolkits.base.AST.transformations:
//            UselessLabelFinder

public class OrAggregatorOne extends DepthFirstAdapter
{

    public OrAggregatorOne()
    {
    }

    public OrAggregatorOne(boolean verbose)
    {
        super(verbose);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode)
    {
    }

    public void outASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        String outerLabel = node.get_Label().toString();
        if(outerLabel == null)
            return;
        String innerLabel = null;
        ASTLabeledBlockNode secondLabeledBlockNode = isLabelWithinLabel(node);
        if(secondLabeledBlockNode == null)
            return;
        innerLabel = secondLabeledBlockNode.get_Label().toString();
        if(innerLabel == null)
            return;
        List secondLabelsBodies = getSecondLabeledBlockBodies(secondLabeledBlockNode);
        boolean allIfs = checkAllAreIfsWithProperBreaks(secondLabelsBodies.iterator(), outerLabel, innerLabel);
        if(!allIfs)
            return;
        List conditions = getConditions(secondLabelsBodies.iterator());
        Iterator condIt = conditions.iterator();
        ASTCondition newCond = null;
        while(condIt.hasNext()) 
        {
            ASTCondition next = (ASTCondition)condIt.next();
            if(newCond == null)
                newCond = next;
            else
                newCond = new ASTOrCondition(newCond, next);
        }
        List newIfBody = new ArrayList();
        List subBodies = node.get_SubBodies();
        List labeledBlockBody = (List)subBodies.get(0);
        Iterator subBodiesIt = labeledBlockBody.iterator();
        subBodiesIt.next();
        ASTNode temp;
        for(; subBodiesIt.hasNext(); newIfBody.add(temp))
            temp = (ASTNode)subBodiesIt.next();

        ASTIfNode newNode = new ASTIfNode(new SETNodeLabel(), newCond, newIfBody);
        List newLabeledBlockBody = new ArrayList();
        newLabeledBlockBody.add(newNode);
        G.v().ASTTransformations_modified = true;
        node.replaceBody(newLabeledBlockBody);
        UselessLabelFinder.v().findAndKill(node);
    }

    private ASTLabeledBlockNode isLabelWithinLabel(ASTLabeledBlockNode node)
    {
        List subBodies = node.get_SubBodies();
        if(subBodies.size() == 0)
        {
            node.set_Label(new SETNodeLabel());
            return null;
        }
        List bodies = (List)subBodies.get(0);
        if(bodies.size() == 0)
        {
            node.set_Label(new SETNodeLabel());
            return null;
        }
        ASTNode firstBody = (ASTNode)bodies.get(0);
        if(!(firstBody instanceof ASTLabeledBlockNode))
            return null;
        else
            return (ASTLabeledBlockNode)firstBody;
    }

    private List getSecondLabeledBlockBodies(ASTLabeledBlockNode secondLabeledBlockNode)
    {
        List secondLabelsSubBodies = secondLabeledBlockNode.get_SubBodies();
        if(secondLabelsSubBodies.size() == 0)
        {
            secondLabeledBlockNode.set_Label(new SETNodeLabel());
            return null;
        } else
        {
            List secondLabelsBodies = (List)secondLabelsSubBodies.get(0);
            return secondLabelsBodies;
        }
    }

    private boolean checkAllAreIfsWithProperBreaks(Iterator it, String outerLabel, String innerLabel)
    {
        while(it.hasNext()) 
        {
            ASTNode secondLabelsBody = (ASTNode)it.next();
            Stmt stmt = isIfNodeWithOneStatement(secondLabelsBody);
            if(stmt == null)
                return false;
            String labelBroken = breaksLabel(stmt);
            if(labelBroken == null)
                return false;
            if((labelBroken.compareTo(innerLabel) != 0 || !it.hasNext()) && (labelBroken.compareTo(outerLabel) != 0 || it.hasNext()))
                return false;
        }
        return true;
    }

    private String breaksLabel(Stmt stmt)
    {
        if(!(stmt instanceof DAbruptStmt))
            return null;
        DAbruptStmt abStmt = (DAbruptStmt)stmt;
        if(!abStmt.is_Break())
        {
            return null;
        } else
        {
            SETNodeLabel label = abStmt.getLabel();
            return label.toString();
        }
    }

    private Stmt isIfNodeWithOneStatement(ASTNode secondLabelsBody)
    {
        if(!(secondLabelsBody instanceof ASTIfNode))
            return null;
        ASTIfNode ifNode = (ASTIfNode)secondLabelsBody;
        List ifSubBodies = ifNode.get_SubBodies();
        if(ifSubBodies.size() != 1)
            return null;
        List ifBody = (List)ifSubBodies.get(0);
        if(ifBody.size() != 1)
            return null;
        ASTNode ifBodysBody = (ASTNode)ifBody.get(0);
        if(!(ifBodysBody instanceof ASTStatementSequenceNode))
            return null;
        List statements = ((ASTStatementSequenceNode)ifBodysBody).getStatements();
        if(statements.size() != 1)
        {
            return null;
        } else
        {
            AugmentedStmt as = (AugmentedStmt)statements.get(0);
            Stmt s = as.get_Stmt();
            return s;
        }
    }

    private List getConditions(Iterator it)
    {
        List toReturn = new ArrayList();
        while(it.hasNext()) 
        {
            ASTIfNode node = (ASTIfNode)it.next();
            ASTCondition cond = node.get_Condition();
            if(it.hasNext())
            {
                toReturn.add(cond);
            } else
            {
                cond.flip();
                toReturn.add(cond);
            }
        }
        return toReturn;
    }
}
