// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTUsesAndDefs.java

package soot.dava.toolkits.base.AST.traversals;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.structuredAnalysis.ReachingDefs;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;

public class ASTUsesAndDefs extends DepthFirstAdapter
{

    public ASTUsesAndDefs(ASTNode AST)
    {
        uD = new HashMap();
        dU = new HashMap();
        reaching = new ReachingDefs(AST);
    }

    public ASTUsesAndDefs(boolean verbose, ASTNode AST)
    {
        super(verbose);
        uD = new HashMap();
        dU = new HashMap();
        reaching = new ReachingDefs(AST);
    }

    private List getUsesFromBoxes(List useBoxes)
    {
        ArrayList toReturn = new ArrayList();
        Iterator it = useBoxes.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Value val = ((ValueBox)it.next()).getValue();
            if(val instanceof Local)
                toReturn.add(val);
        } while(true);
        return toReturn;
    }

    public void checkStatementUses(Stmt s, Object useNodeOrStatement)
    {
        List useBoxes = s.getUseBoxes();
        List uses = getUsesFromBoxes(useBoxes);
        Local local;
        for(Iterator it = uses.iterator(); it.hasNext(); createUDDUChain(local, useNodeOrStatement))
            local = (Local)it.next();

        if((s instanceof DefinitionStmt) && dU.get(s) == null)
            dU.put(s, new ArrayList());
    }

    public void createUDDUChain(Local local, Object useNodeOrStatement)
    {
        List reachingDefs = reaching.getReachingDefs(local, useNodeOrStatement);
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Reaching def for:").append(local).append(" are:").append(reachingDefs).toString());
        Object tempObj = uD.get(useNodeOrStatement);
        if(tempObj != null)
        {
            List tempList = (List)tempObj;
            tempList.addAll(reachingDefs);
            uD.put(useNodeOrStatement, tempList);
        } else
        {
            uD.put(useNodeOrStatement, reachingDefs);
        }
        Object defStmt;
        List uses;
        for(Iterator defIt = reachingDefs.iterator(); defIt.hasNext(); dU.put(defStmt, uses))
        {
            defStmt = defIt.next();
            Object useObj = dU.get(defStmt);
            uses = null;
            if(useObj == null)
                uses = new ArrayList();
            else
                uses = (List)useObj;
            uses.add(useNodeOrStatement);
        }

    }

    public List getUseList(ASTCondition cond)
    {
        ArrayList useList = new ArrayList();
        if(cond instanceof ASTAggregatedCondition)
        {
            useList.addAll(getUseList(((ASTAggregatedCondition)cond).getLeftOp()));
            useList.addAll(getUseList(((ASTAggregatedCondition)cond).getRightOp()));
            return useList;
        }
        if(cond instanceof ASTUnaryCondition)
        {
            List uses = new ArrayList();
            Value val = ((ASTUnaryCondition)cond).getValue();
            if(val instanceof Local)
            {
                if(DEBUG)
                    System.out.println((new StringBuilder()).append("adding local from unary condition as a use").append(val).toString());
                uses.add(val);
            } else
            {
                List useBoxes = val.getUseBoxes();
                uses = getUsesFromBoxes(useBoxes);
            }
            return uses;
        }
        if(cond instanceof ASTBinaryCondition)
        {
            Value val = ((ASTBinaryCondition)cond).getConditionExpr();
            List useBoxes = val.getUseBoxes();
            return getUsesFromBoxes(useBoxes);
        } else
        {
            throw new RuntimeException("Method getUseList in ASTUsesAndDefs encountered unknown condition type");
        }
    }

    public void checkConditionalUses(ASTCondition cond, ASTNode node)
    {
        List useList = getUseList(cond);
        Local local;
        for(Iterator it = useList.iterator(); it.hasNext(); createUDDUChain(local, node))
            local = (Local)it.next();

    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        Value val = node.get_Key();
        List uses = new ArrayList();
        if(val instanceof Local)
        {
            uses.add(val);
        } else
        {
            List useBoxes = val.getUseBoxes();
            uses = getUsesFromBoxes(useBoxes);
        }
        Local local;
        for(Iterator it = uses.iterator(); it.hasNext(); createUDDUChain(local, node))
            local = (Local)it.next();

    }

    public void inASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        Local local = node.getLocal();
        createUDDUChain(local, node);
    }

    public void inASTIfNode(ASTIfNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        Stmt s;
        for(Iterator iterator = node.getInit().iterator(); iterator.hasNext(); checkStatementUses(s, node))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            s = as.get_Stmt();
        }

        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
        Stmt s;
        for(Iterator iterator1 = node.getUpdate().iterator(); iterator1.hasNext(); checkStatementUses(s, node))
        {
            AugmentedStmt as = (AugmentedStmt)iterator1.next();
            s = as.get_Stmt();
        }

    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Stmt s;
        for(Iterator iterator = node.getStatements().iterator(); iterator.hasNext(); checkStatementUses(s, s))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            s = as.get_Stmt();
        }

    }

    public List getUDChain(Object node)
    {
        return (List)uD.get(node);
    }

    public List getDUChain(Object node)
    {
        return (List)dU.get(node);
    }

    public HashMap getDUHashMap()
    {
        return dU;
    }

    public void outASTMethodNode(ASTMethodNode astmethodnode)
    {
    }

    public void print()
    {
        System.out.println("\n\n\nPRINTING uD dU CHAINS ______________________________");
        Iterator it = dU.keySet().iterator();
        do
        {
            if(!it.hasNext())
                break;
            DefinitionStmt s = (DefinitionStmt)it.next();
            System.out.println((new StringBuilder()).append("*****The def  ").append(s).append(" has following uses:").toString());
            Object obj = dU.get(s);
            if(obj != null)
            {
                ArrayList list = (ArrayList)obj;
                Iterator tempIt = list.iterator();
                while(tempIt.hasNext()) 
                {
                    Object tempUse = tempIt.next();
                    System.out.println((new StringBuilder()).append("-----------Use  ").append(tempUse).toString());
                    System.out.println((new StringBuilder()).append("----------------Defs of this use:   ").append(uD.get(tempUse)).toString());
                }
            }
        } while(true);
        System.out.println("END --------PRINTING uD dU CHAINS ______________________________");
    }

    public static boolean DEBUG = false;
    HashMap uD;
    HashMap dU;
    ReachingDefs reaching;

}
