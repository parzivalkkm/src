// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForLoopCreationHelper.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.jimple.*;

public class ForLoopCreationHelper
{

    public ForLoopCreationHelper(ASTStatementSequenceNode stmtSeqNode, ASTWhileNode whileNode)
    {
        removeLast = false;
        this.stmtSeqNode = stmtSeqNode;
        this.whileNode = whileNode;
        varToStmtMap = new HashMap();
    }

    public List createNewBody(List oldSubBody, int nodeNumber)
    {
        List newSubBody = new ArrayList();
        if(oldSubBody.size() <= nodeNumber)
            return null;
        Iterator oldIt = oldSubBody.iterator();
        for(int index = 0; index != nodeNumber; index++)
            newSubBody.add(oldIt.next());

        ASTNode temp = (ASTNode)oldIt.next();
        if(!(temp instanceof ASTStatementSequenceNode))
            return null;
        temp = (ASTNode)oldIt.next();
        if(!(temp instanceof ASTWhileNode))
            return null;
        if(newStmtSeqNode != null)
            newSubBody.add(newStmtSeqNode);
        newSubBody.add(forNode);
        for(; oldIt.hasNext(); newSubBody.add(oldIt.next()));
        return newSubBody;
    }

    private List getDefs()
    {
        if(stmtSeqNode == null)
            return null;
        List toReturn = new ArrayList();
        int stmtNum = 0;
        for(Iterator iterator = stmtSeqNode.getStatements().iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DefinitionStmt)
            {
                Value left = ((DefinitionStmt)s).getLeftOp();
                toReturn.add(left.toString());
                varToStmtMap.put(left.toString(), new Integer(stmtNum));
            } else
            {
                toReturn = new ArrayList();
                varToStmtMap = new HashMap();
            }
            stmtNum++;
        }

        return toReturn;
    }

    private List getCondUses()
    {
        if(whileNode == null)
        {
            return null;
        } else
        {
            ASTCondition cond = whileNode.get_Condition();
            return getCond(cond);
        }
    }

    private List getCond(ASTCondition cond)
    {
        List toReturn = new ArrayList();
        if(cond instanceof ASTUnaryCondition)
            toReturn.add(((ASTUnaryCondition)cond).toString());
        else
        if(cond instanceof ASTBinaryCondition)
        {
            ConditionExpr condExpr = ((ASTBinaryCondition)cond).getConditionExpr();
            toReturn.add(condExpr.getOp1().toString());
            toReturn.add(condExpr.getOp2().toString());
        } else
        if(cond instanceof ASTAggregatedCondition)
        {
            toReturn.addAll(getCond(((ASTAggregatedCondition)cond).getLeftOp()));
            toReturn.addAll(getCond(((ASTAggregatedCondition)cond).getRightOp()));
        }
        return toReturn;
    }

    private List getCommonVars(List defs, List condUses)
    {
        List toReturn = new ArrayList();
        Iterator defIt = defs.iterator();
label0:
        do
        {
            if(!defIt.hasNext())
                break;
            String defString = (String)defIt.next();
            Iterator condIt = condUses.iterator();
            String condString;
            do
            {
                if(!condIt.hasNext())
                    continue label0;
                condString = (String)condIt.next();
            } while(condString.compareTo(defString) != 0);
            toReturn.add(defString);
        } while(true);
        return toReturn;
    }

    public boolean checkPattern()
    {
        List defs = getDefs();
        if(defs == null || defs.size() == 0)
            return false;
        List condUses = getCondUses();
        if(condUses == null || condUses.size() == 0)
            return false;
        List commonVars = getCommonVars(defs, condUses);
        List update = getUpdate(defs, condUses, commonVars);
        if(update == null || update.size() == 0)
            return false;
        if(commonVars == null || commonVars.size() == 0)
            return false;
        List init = createNewStmtSeqNodeAndGetInit(commonVars);
        if(init.size() == 0)
            return false;
        ASTCondition condition = whileNode.get_Condition();
        List body = (List)whileNode.get_SubBodies().get(0);
        SETNodeLabel label = whileNode.get_Label();
        if(removeLast)
        {
            myStmts.remove(myStmts.size() - 1);
            removeLast = false;
        }
        forNode = new ASTForLoopNode(label, init, condition, update, body);
        return true;
    }

    private List getUpdate(List defs, List condUses, List commonUses)
    {
        List toReturn = new ArrayList();
        List subBodies = whileNode.get_SubBodies();
        if(subBodies.size() != 1)
            return toReturn;
        List subBody = (List)subBodies.get(0);
        Iterator it = subBody.iterator();
        List stmts;
        AugmentedStmt last;
        String condString;
        Iterator coIt;
        boolean matched;
label0:
        do
            if(it.hasNext())
            {
                ASTNode temp = (ASTNode)it.next();
                if(it.hasNext())
                    continue;
                if(!(temp instanceof ASTStatementSequenceNode))
                    return null;
                stmts = ((ASTStatementSequenceNode)temp).getStatements();
                last = (AugmentedStmt)stmts.get(stmts.size() - 1);
                Stmt lastStmt = last.get_Stmt();
                if(!(lastStmt instanceof DefinitionStmt))
                    return null;
                Value left = ((DefinitionStmt)lastStmt).getLeftOp();
                for(Iterator defIt = defs.iterator(); defIt.hasNext();)
                {
                    String defString = (String)defIt.next();
                    if(left.toString().compareTo(defString) == 0)
                    {
                        toReturn.add(last);
                        myStmts = stmts;
                        removeLast = true;
                        Iterator coIt = commonUses.iterator();
                        boolean matched = false;
                        do
                        {
                            if(!coIt.hasNext())
                                break;
                            if(defString.compareTo((String)coIt.next()) == 0)
                                matched = true;
                        } while(true);
                        if(!matched)
                            commonUses.add(defString);
                        return toReturn;
                    }
                }

                Iterator condIt = condUses.iterator();
                do
                {
                    if(!condIt.hasNext())
                        continue label0;
                    condString = (String)condIt.next();
                } while(left.toString().compareTo(condString) != 0);
                break;
            } else
            {
                return toReturn;
            }
        while(true);
        toReturn.add(last);
        myStmts = stmts;
        removeLast = true;
        coIt = commonUses.iterator();
        matched = false;
        do
        {
            if(!coIt.hasNext())
                break;
            if(condString.compareTo((String)coIt.next()) == 0)
                matched = true;
        } while(true);
        if(!matched)
            commonUses.add(condString);
        return toReturn;
    }

    private List createNewStmtSeqNodeAndGetInit(List commonVars)
    {
        int currentLowestPosition = 999;
        List stmts = commonVars.iterator();
        do
        {
            if(!stmts.hasNext())
                break;
            String temp = (String)stmts.next();
            Integer tempInt = (Integer)varToStmtMap.get(temp);
            if(tempInt != null && tempInt.intValue() < currentLowestPosition)
                currentLowestPosition = tempInt.intValue();
        } while(true);
        stmts = new ArrayList();
        List statements = stmtSeqNode.getStatements();
        Iterator stmtIt = statements.iterator();
        for(int stmtNum = 0; stmtNum < currentLowestPosition && stmtIt.hasNext(); stmtNum++)
            stmts.add(stmtIt.next());

        if(stmts.size() > 0)
            newStmtSeqNode = new ASTStatementSequenceNode(stmts);
        else
            newStmtSeqNode = null;
        List init = new ArrayList();
        for(; stmtIt.hasNext(); init.add(stmtIt.next()));
        return init;
    }

    ASTStatementSequenceNode stmtSeqNode;
    ASTWhileNode whileNode;
    ASTStatementSequenceNode newStmtSeqNode;
    ASTForLoopNode forNode;
    Map varToStmtMap;
    List myStmts;
    boolean removeLast;
}
