// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrAggregatorFour.java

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

public class OrAggregatorFour extends DepthFirstAdapter
{

    public OrAggregatorFour()
    {
    }

    public OrAggregatorFour(boolean verbose)
    {
        super(verbose);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode)
    {
    }

    public void outASTForLoopNode(ASTForLoopNode node)
    {
        String label = node.get_Label().toString();
        if(label == null)
            return;
        List subBodies = node.get_SubBodies();
        List newBody = matchPattern(label, subBodies);
        if(newBody != null)
        {
            node.replaceBody(newBody);
            G.v().ASTTransformations_modified = true;
        }
        UselessLabelFinder.v().findAndKill(node);
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        String label = node.get_Label().toString();
        if(label == null)
            return;
        List subBodies = node.get_SubBodies();
        List newBody = matchPattern(label, subBodies);
        if(newBody != null)
        {
            node.replaceBody(newBody);
            G.v().ASTTransformations_modified = true;
        }
        UselessLabelFinder.v().findAndKill(node);
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        String label = node.get_Label().toString();
        if(label == null)
            return;
        List subBodies = node.get_SubBodies();
        List newBody = matchPattern(label, subBodies);
        if(newBody != null)
        {
            node.replaceBody(newBody);
            G.v().ASTTransformations_modified = true;
        }
        UselessLabelFinder.v().findAndKill(node);
    }

    public void outASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        String label = node.get_Label().toString();
        if(label == null)
            return;
        List subBodies = node.get_SubBodies();
        List newBody = matchPattern(label, subBodies);
        if(newBody != null)
        {
            node.replaceBody(newBody);
            G.v().ASTTransformations_modified = true;
        }
        UselessLabelFinder.v().findAndKill(node);
    }

    public List matchPattern(String whileLabel, List subBodies)
    {
        if(subBodies.size() != 1)
            return null;
        List subBody = (List)subBodies.get(0);
        Iterator it = subBody.iterator();
        int nodeNumber = 0;
        do
        {
            if(!it.hasNext())
                break;
            ASTNode temp = (ASTNode)it.next();
            if(temp instanceof ASTLabeledBlockNode)
            {
                ASTLabeledBlockNode labeledNode = (ASTLabeledBlockNode)temp;
                String innerLabel = labeledNode.get_Label().toString();
                if(innerLabel == null)
                {
                    nodeNumber++;
                    continue;
                }
                List labeledBlocksSubBodies = labeledNode.get_SubBodies();
                if(labeledBlocksSubBodies.size() != 1)
                {
                    nodeNumber++;
                    continue;
                }
                List labeledBlocksSubBody = (List)labeledBlocksSubBodies.get(0);
                boolean allIfs = checkAllAreIfsWithProperBreaks(labeledBlocksSubBody.iterator(), whileLabel, innerLabel);
                if(!allIfs)
                {
                    nodeNumber++;
                    continue;
                }
                List whileBody = createWhileBody(subBody, labeledBlocksSubBody, nodeNumber);
                if(whileBody != null)
                    return whileBody;
            }
            nodeNumber++;
        } while(true);
        return null;
    }

    private List createWhileBody(List subBody, List labeledBlocksSubBody, int nodeNumber)
    {
        List bodyA = new ArrayList();
        Iterator it = subBody.iterator();
        for(int index = 0; index != nodeNumber; index++)
        {
            if(!it.hasNext())
                return null;
            bodyA.add(it.next());
        }

        List conditions = getConditions(labeledBlocksSubBody.iterator());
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
        it.next();
        List bodyB = new ArrayList();
        for(; it.hasNext(); bodyB.add(it.next()));
        ASTIfNode newNode = new ASTIfNode(new SETNodeLabel(), newCond, bodyB);
        bodyA.add(newNode);
        return bodyA;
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

    private boolean checkAllAreIfsWithProperBreaks(Iterator it, String outerLabel, String innerLabel)
    {
        while(it.hasNext()) 
        {
            ASTNode secondLabelsBody = (ASTNode)it.next();
            Stmt stmt = isIfNodeWithOneStatement(secondLabelsBody);
            if(stmt == null)
                return false;
            boolean abrupt = abruptLabel(stmt, outerLabel, innerLabel, it.hasNext());
            if(!abrupt)
                return false;
        }
        return true;
    }

    private boolean abruptLabel(Stmt stmt, String outerLabel, String innerLabel, boolean hasNext)
    {
        if(!(stmt instanceof DAbruptStmt))
            return false;
        DAbruptStmt abStmt = (DAbruptStmt)stmt;
        SETNodeLabel label = abStmt.getLabel();
        String abruptLabel = label.toString();
        if(abruptLabel == null)
            return false;
        if(abStmt.is_Break() && abruptLabel.compareTo(innerLabel) == 0 && hasNext)
            return true;
        return abStmt.is_Continue() && abruptLabel.compareTo(outerLabel) == 0 && !hasNext;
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
}
