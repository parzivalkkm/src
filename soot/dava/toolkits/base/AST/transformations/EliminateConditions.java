// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EliminateConditions.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.*;
import soot.BooleanType;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.javaRep.DIntConstant;
import soot.dava.internal.javaRep.DNotExpr;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.traversals.ASTParentNodeFinder;

public class EliminateConditions extends DepthFirstAdapter
{

    public EliminateConditions(ASTMethodNode AST)
    {
        modified = false;
        bodyContainingNode = null;
        finder = new ASTParentNodeFinder();
        this.AST = AST;
    }

    public EliminateConditions(boolean verbose, ASTMethodNode AST)
    {
        super(verbose);
        modified = false;
        bodyContainingNode = null;
        finder = new ASTParentNodeFinder();
        this.AST = AST;
    }

    public void normalRetrieving(ASTNode node)
    {
        modified = false;
        if(node instanceof ASTSwitchNode)
        {
            do
            {
                modified = false;
                dealWithSwitchNode((ASTSwitchNode)node);
            } while(modified);
            return;
        }
        Iterator sbit = node.get_SubBodies().iterator();
        do
        {
            if(!sbit.hasNext())
                break;
            List subBody = (List)sbit.next();
            Iterator it = subBody.iterator();
            ASTNode temp = null;
            Boolean returned = null;
            for(; it.hasNext(); temp.apply(this))
            {
                temp = (ASTNode)it.next();
                if(!(temp instanceof ASTControlFlowNode))
                    continue;
                bodyContainingNode = null;
                returned = eliminate(temp);
                if(returned != null && canChange(returned, temp))
                    break;
                if(DEBUG)
                    System.out.println((new StringBuilder()).append("returned is null").append(temp.getClass()).toString());
                bodyContainingNode = null;
            }

            boolean changed = change(returned, temp);
            if(changed)
                modified = true;
        } while(true);
        if(modified)
            normalRetrieving(node);
    }

    public Boolean eliminate(ASTNode node)
    {
        ASTCondition cond = null;
        if(node instanceof ASTControlFlowNode)
            cond = ((ASTControlFlowNode)node).get_Condition();
        else
            return null;
        if(cond == null || !(cond instanceof ASTUnaryCondition))
            return null;
        ASTUnaryCondition unary = (ASTUnaryCondition)cond;
        Value unaryValue = unary.getValue();
        boolean notted = false;
        if(unaryValue instanceof DNotExpr)
        {
            notted = true;
            unaryValue = ((DNotExpr)unaryValue).getOp();
        }
        Boolean isBoolean = isBooleanConstant(unaryValue);
        if(isBoolean == null)
            return null;
        boolean trueOrFalse = isBoolean.booleanValue();
        if(notted)
            trueOrFalse = !trueOrFalse;
        AST.apply(finder);
        Object temp = finder.getParentOf(node);
        if(temp == null)
            return null;
        ASTNode parent = (ASTNode)temp;
        List subBodies = parent.get_SubBodies();
        Iterator it = subBodies.iterator();
        int index = -1;
        while(it.hasNext()) 
        {
            bodyContainingNode = (List)it.next();
            index = bodyContainingNode.indexOf(node);
            if(index < 0)
                bodyContainingNode = null;
            else
                return new Boolean(trueOrFalse);
        }
        return null;
    }

    public Boolean isBooleanConstant(Value internal)
    {
        if(!(internal instanceof DIntConstant))
            return null;
        if(DEBUG)
            System.out.println("Found Constant");
        DIntConstant intConst = (DIntConstant)internal;
        if(!(intConst.type instanceof BooleanType))
            return null;
        if(DEBUG)
            System.out.println("Found Boolean Constant");
        if(intConst.value == 1)
            return new Boolean(true);
        if(intConst.value == 0)
            return new Boolean(false);
        else
            throw new RuntimeException("BooleanType found with value different than 0 or 1");
    }

    public Boolean eliminateForTry(ASTNode node)
    {
        ASTCondition cond = null;
        if(node instanceof ASTControlFlowNode)
            cond = ((ASTControlFlowNode)node).get_Condition();
        else
            return null;
        if(cond == null || !(cond instanceof ASTUnaryCondition))
            return null;
        ASTUnaryCondition unary = (ASTUnaryCondition)cond;
        Value unaryValue = unary.getValue();
        boolean notted = false;
        if(unaryValue instanceof DNotExpr)
        {
            notted = true;
            unaryValue = ((DNotExpr)unaryValue).getOp();
        }
        Boolean isBoolean = isBooleanConstant(unaryValue);
        if(isBoolean == null)
            return null;
        boolean trueOrFalse = isBoolean.booleanValue();
        if(notted)
            trueOrFalse = !trueOrFalse;
        AST.apply(finder);
        Object temp = finder.getParentOf(node);
        if(temp == null)
            return null;
        if(!(temp instanceof ASTTryNode))
            throw new RuntimeException("eliminateTry called when parent was not a try node");
        ASTTryNode parent = (ASTTryNode)temp;
        List tryBody = parent.get_TryBody();
        int index = tryBody.indexOf(node);
        if(index >= 0)
        {
            bodyContainingNode = tryBody;
            return new Boolean(trueOrFalse);
        }
        List catchList = parent.get_CatchList();
        for(Iterator it = catchList.iterator(); it.hasNext();)
        {
            soot.dava.internal.AST.ASTTryNode.container catchBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
            List body = (List)catchBody.o;
            index = body.indexOf(node);
            if(index >= 0)
            {
                bodyContainingNode = body;
                return new Boolean(trueOrFalse);
            }
        }

        return null;
    }

    public void caseASTTryNode(ASTTryNode node)
    {
        modified = false;
        inASTTryNode(node);
        Iterator it = node.get_TryBody().iterator();
        Boolean returned = null;
        ASTNode temp = null;
        for(; it.hasNext(); temp.apply(this))
        {
            temp = (ASTNode)it.next();
            if(!(temp instanceof ASTControlFlowNode))
                continue;
            bodyContainingNode = null;
            returned = eliminateForTry(temp);
            if(returned != null && canChange(returned, temp))
                break;
            bodyContainingNode = null;
        }

        boolean changed = change(returned, temp);
        if(changed)
            modified = true;
        List catchList = node.get_CatchList();
        Iterator itBody = null;
        it = catchList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            soot.dava.internal.AST.ASTTryNode.container catchBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
            List body = (List)catchBody.o;
            itBody = body.iterator();
            returned = null;
            temp = null;
            for(; itBody.hasNext(); temp.apply(this))
            {
                temp = (ASTNode)itBody.next();
                if(!(temp instanceof ASTControlFlowNode))
                    continue;
                bodyContainingNode = null;
                returned = eliminateForTry(temp);
                if(returned != null && canChange(returned, temp))
                    break;
                bodyContainingNode = null;
            }

            changed = change(returned, temp);
            if(changed)
                modified = true;
        } while(true);
        outASTTryNode(node);
        if(modified)
            caseASTTryNode(node);
    }

    public boolean canChange(Boolean returned, ASTNode temp)
    {
        return true;
    }

    public boolean change(Boolean returned, ASTNode temp)
    {
        if(bodyContainingNode != null && returned != null && temp != null)
        {
            int index = bodyContainingNode.indexOf(temp);
            if(DEBUG)
                System.out.println("in change");
            if(temp instanceof ASTIfNode)
            {
                bodyContainingNode.remove(temp);
                if(returned.booleanValue())
                {
                    String label = ((ASTLabeledNode)temp).get_Label().toString();
                    if(label != null)
                    {
                        ASTLabeledBlockNode labeledNode = new ASTLabeledBlockNode(((ASTLabeledNode)temp).get_Label(), (List)temp.get_SubBodies().get(0));
                        bodyContainingNode.add(index, labeledNode);
                    } else
                    {
                        bodyContainingNode.addAll(index, (List)temp.get_SubBodies().get(0));
                    }
                }
                if(DEBUG)
                    System.out.println((new StringBuilder()).append("Removed if").append(temp).toString());
                return true;
            }
            if(temp instanceof ASTIfElseNode)
            {
                bodyContainingNode.remove(temp);
                if(returned.booleanValue())
                {
                    String label = ((ASTLabeledNode)temp).get_Label().toString();
                    if(label != null)
                    {
                        ASTLabeledBlockNode labeledNode = new ASTLabeledBlockNode(((ASTLabeledNode)temp).get_Label(), (List)temp.get_SubBodies().get(0));
                        bodyContainingNode.add(index, labeledNode);
                    } else
                    {
                        bodyContainingNode.addAll(index, (List)temp.get_SubBodies().get(0));
                    }
                } else
                {
                    String label = ((ASTLabeledNode)temp).get_Label().toString();
                    if(label != null)
                    {
                        ASTLabeledBlockNode labeledNode = new ASTLabeledBlockNode(((ASTLabeledNode)temp).get_Label(), (List)temp.get_SubBodies().get(1));
                        bodyContainingNode.add(index, labeledNode);
                    } else
                    {
                        bodyContainingNode.addAll(index, (List)temp.get_SubBodies().get(1));
                    }
                }
                return true;
            }
            if((temp instanceof ASTWhileNode) && !returned.booleanValue())
            {
                bodyContainingNode.remove(temp);
                return true;
            }
            if((temp instanceof ASTDoWhileNode) && !returned.booleanValue())
            {
                bodyContainingNode.remove(temp);
                bodyContainingNode.addAll(index, (List)temp.get_SubBodies().get(0));
                return true;
            }
            if((temp instanceof ASTForLoopNode) && !returned.booleanValue())
            {
                bodyContainingNode.remove(temp);
                ASTStatementSequenceNode newNode = new ASTStatementSequenceNode(((ASTForLoopNode)temp).getInit());
                bodyContainingNode.add(index, newNode);
                return true;
            }
        }
        return false;
    }

    public void dealWithSwitchNode(ASTSwitchNode node)
    {
        List indexList = node.getIndexList();
        Map index2BodyList = node.getIndex2BodyList();
        Iterator it = indexList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object currentIndex = it.next();
            List body = (List)index2BodyList.get(currentIndex);
            if(body != null)
            {
                Iterator itBody = body.iterator();
                Boolean returned = null;
                ASTNode temp = null;
                for(; itBody.hasNext(); temp.apply(this))
                {
                    temp = (ASTNode)itBody.next();
                    if(!(temp instanceof ASTControlFlowNode))
                        continue;
                    bodyContainingNode = null;
                    returned = eliminate(temp);
                    if(returned != null && canChange(returned, temp))
                        break;
                    bodyContainingNode = null;
                }

                boolean changed = change(returned, temp);
                if(changed)
                    modified = true;
            }
        } while(true);
    }

    public static boolean DEBUG = false;
    public boolean modified;
    ASTParentNodeFinder finder;
    ASTMethodNode AST;
    List bodyContainingNode;

}
