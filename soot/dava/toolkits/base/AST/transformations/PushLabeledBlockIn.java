// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PushLabeledBlockIn.java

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

public class PushLabeledBlockIn extends DepthFirstAdapter
{

    public PushLabeledBlockIn()
    {
    }

    public PushLabeledBlockIn(boolean verbose)
    {
        super(verbose);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode)
    {
    }

    public void outASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        String label = node.get_Label().toString();
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 1)
            return;
        List subBody = (List)subBodies.get(0);
        int nodeNumber = checkForBreak(subBody, label);
        if(nodeNumber > -1)
        {
            if(subBody.size() < nodeNumber)
                throw new RuntimeException("Please submit this benchmark as a bug");
            if(nodeNumber + 1 != subBody.size())
                return;
            ASTNode temp = (ASTNode)subBody.get(nodeNumber);
            if(!(temp instanceof ASTLabeledNode))
                return;
            ASTLabeledNode tempNode = (ASTLabeledNode)temp;
            String innerLabel = tempNode.get_Label().toString();
            if(innerLabel != null)
            {
                if(subBody.size() == 1)
                {
                    boolean done = replaceBreakLabels(temp, label, innerLabel);
                    if(done)
                    {
                        node.set_Label(new SETNodeLabel());
                        G.v().ASTTransformations_modified = true;
                    }
                }
                return;
            }
            SETNodeLabel newLabel = new SETNodeLabel();
            newLabel.set_Name(label);
            tempNode.set_Label(newLabel);
            node.set_Label(new SETNodeLabel());
            G.v().ASTTransformations_modified = true;
        }
    }

    private boolean replaceBreakLabels(ASTNode node, String toReplace, String replaceWith)
    {
        boolean toReturn = false;
        List subBodies = node.get_SubBodies();
        for(Iterator subIt = subBodies.iterator(); subIt.hasNext();)
        {
            List subBody = null;
            if(node instanceof ASTTryNode)
            {
                soot.dava.internal.AST.ASTTryNode.container subBodyContainer = (soot.dava.internal.AST.ASTTryNode.container)subIt.next();
                subBody = (List)subBodyContainer.o;
            } else
            {
                subBody = (List)subIt.next();
            }
            Iterator it = subBody.iterator();
            while(it.hasNext()) 
            {
                ASTNode temp = (ASTNode)it.next();
                if(temp instanceof ASTStatementSequenceNode)
                {
                    ASTStatementSequenceNode stmtSeq = (ASTStatementSequenceNode)temp;
                    Iterator iterator = stmtSeq.getStatements().iterator();
                    while(iterator.hasNext()) 
                    {
                        AugmentedStmt as = (AugmentedStmt)iterator.next();
                        Stmt s = as.get_Stmt();
                        String labelBroken = isAbrupt(s);
                        if(labelBroken != null && labelBroken.compareTo(toReplace) == 0)
                        {
                            replaceLabel(s, replaceWith);
                            toReturn = true;
                        }
                    }
                } else
                {
                    boolean returnVal = replaceBreakLabels(temp, toReplace, replaceWith);
                    if(returnVal)
                        toReturn = true;
                }
            }
        }

        return toReturn;
    }

    private int checkForBreak(List ASTNodeBody, String outerLabel)
    {
        Iterator it = ASTNodeBody.iterator();
label0:
        for(int nodeNumber = 0; it.hasNext(); nodeNumber++)
        {
            ASTNode temp = (ASTNode)it.next();
            if(temp instanceof ASTStatementSequenceNode)
            {
                ASTStatementSequenceNode stmtSeq = (ASTStatementSequenceNode)temp;
                Iterator iterator = stmtSeq.getStatements().iterator();
                String labelBroken;
                do
                {
                    if(!iterator.hasNext())
                        continue label0;
                    AugmentedStmt as = (AugmentedStmt)iterator.next();
                    Stmt s = as.get_Stmt();
                    labelBroken = breaksLabel(s);
                } while(labelBroken == null || outerLabel == null || labelBroken.compareTo(outerLabel) != 0);
                return nodeNumber;
            }
            List subBodies = temp.get_SubBodies();
            Iterator subIt = subBodies.iterator();
label1:
            do
            {
                soot.dava.internal.AST.ASTTryNode.container subBody;
                do
                {
                    if(!subIt.hasNext())
                        continue label0;
                    if(!(temp instanceof ASTTryNode))
                        continue label1;
                    subBody = (soot.dava.internal.AST.ASTTryNode.container)subIt.next();
                } while(checkForBreak((List)subBody.o, outerLabel) <= -1);
                return nodeNumber;
            } while(checkForBreak((List)subIt.next(), outerLabel) <= -1);
            return nodeNumber;
        }

        return -1;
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

    private String isAbrupt(Stmt stmt)
    {
        if(!(stmt instanceof DAbruptStmt))
            return null;
        DAbruptStmt abStmt = (DAbruptStmt)stmt;
        if(abStmt.is_Break() || abStmt.is_Continue())
        {
            SETNodeLabel label = abStmt.getLabel();
            return label.toString();
        } else
        {
            return null;
        }
    }

    private void replaceLabel(Stmt s, String replaceWith)
    {
        DAbruptStmt abStmt = (DAbruptStmt)s;
        SETNodeLabel label = abStmt.getLabel();
        label.set_Name(replaceWith);
    }
}
