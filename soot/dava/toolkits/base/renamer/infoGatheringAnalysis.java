// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   infoGatheringAnalysis.java

package soot.dava.toolkits.base.renamer;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.DecompilationException;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DIntConstant;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.grimp.NewInvokeExpr;
import soot.grimp.internal.GAssignStmt;
import soot.jimple.*;
import soot.jimple.internal.AbstractInstanceFieldRef;
import soot.util.Chain;

// Referenced classes of package soot.dava.toolkits.base.renamer:
//            heuristicSet

public class infoGatheringAnalysis extends DepthFirstAdapter
{

    public infoGatheringAnalysis(DavaBody davaBody)
    {
        DEBUG = false;
        inDefinitionStmt = false;
        definedLocal = null;
        inIf = false;
        inWhile = false;
        inFor = false;
        info = new heuristicSet();
        List localList = new ArrayList();
        HashSet params = new HashSet();
        HashSet thisLocals = davaBody.get_ThisLocals();
        Iterator localIt = davaBody.getLocals().iterator();
        do
        {
            if(!localIt.hasNext())
                break;
            Local local = (Local)localIt.next();
            if(!params.contains(local) && !thisLocals.contains(local))
                localList.add(local);
        } while(true);
        Local local;
        for(Iterator it = localList.iterator(); it.hasNext(); debug("infoGatheringAnalysis", (new StringBuilder()).append("added ").append(local.getName()).append(" to the heuristicset").toString()))
        {
            local = (Local)it.next();
            info.add(local, 11);
        }

        SootMethod method = davaBody.getMethod();
        if(method.getSubSignature().compareTo("void main(java.lang.String[])") == 0)
        {
            Iterator it = davaBody.get_ParamMap().values().iterator();
            int num = 0;
            Local param;
            for(param = null; it.hasNext(); param = (Local)it.next())
                num++;

            if(num > 1)
                throw new DecompilationException("main method has greater than 1 args!!");
            info.setHeuristic(param, 7);
        }
    }

    public void inDefinitionStmt(DefinitionStmt s)
    {
        inDefinitionStmt = true;
        Value v = s.getLeftOp();
        if(v instanceof Local)
            if(info.contains((Local)v))
                definedLocal = (Local)v;
            else
                definedLocal = null;
    }

    public void outDefinitionStmt(DefinitionStmt s)
    {
        if(definedLocal != null && (s.getRightOp() instanceof CastExpr))
        {
            Type castType = ((CastExpr)s.getRightOp()).getCastType();
            info.addCastString(definedLocal, castType.toString());
        }
        inDefinitionStmt = false;
        definedLocal = null;
    }

    public void inStaticFieldRef(StaticFieldRef sfr)
    {
        if(inDefinitionStmt && definedLocal != null)
        {
            SootField field = sfr.getField();
            info.setFieldName(definedLocal, field.getName());
        }
    }

    public void inInstanceFieldRef(InstanceFieldRef ifr)
    {
        if((ifr instanceof AbstractInstanceFieldRef) && inDefinitionStmt && definedLocal != null)
        {
            SootField field = ((AbstractInstanceFieldRef)ifr).getField();
            info.setFieldName(definedLocal, field.getName());
        }
    }

    public void outInvokeExpr(InvokeExpr ie)
    {
        if(inDefinitionStmt && definedLocal != null)
            if(ie instanceof NewInvokeExpr)
            {
                RefType ref = ((NewInvokeExpr)ie).getBaseType();
                String className = ref.getClassName();
                debug("outInvokeExpr", (new StringBuilder()).append("defined local is").append(definedLocal).toString());
                info.setObjectClassName(definedLocal, className);
            } else
            {
                SootMethodRef methodRef = ie.getMethodRef();
                String name = methodRef.name();
                info.setMethodName(definedLocal, name);
            }
    }

    public void inASTUnaryCondition(ASTUnaryCondition uc)
    {
        Value val = uc.getValue();
        if(val instanceof Local)
        {
            if(inIf)
                info.setHeuristic((Local)val, 3);
            if(inWhile)
                info.setHeuristic((Local)val, 4);
        }
    }

    public void inASTBinaryCondition(ASTBinaryCondition bc)
    {
        ConditionExpr condition = bc.getConditionExpr();
        Local local = checkBooleanUse(condition);
        if(local != null)
        {
            if(inIf)
                info.setHeuristic(local, 3);
            if(inWhile)
                info.setHeuristic(local, 4);
        }
    }

    public void inASTIfNode(ASTIfNode node)
    {
        inIf = true;
    }

    public void outASTIfNode(ASTIfNode node)
    {
        inIf = false;
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        inIf = true;
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        inIf = false;
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        inWhile = true;
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        inWhile = false;
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        inWhile = true;
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        inWhile = false;
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        Value key = node.get_Key();
        if(key instanceof Local)
            info.setHeuristic((Local)key, 5);
    }

    public void inArrayRef(ArrayRef ar)
    {
        Value index = ar.getIndex();
        if(index instanceof Local)
            info.setHeuristic((Local)index, 6);
    }

    public void inASTTryNode(ASTTryNode asttrynode)
    {
    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        inFor = true;
        Iterator iterator = node.getUpdate().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            soot.jimple.Stmt s = as.get_Stmt();
            if(s instanceof GAssignStmt)
            {
                Value leftOp = ((GAssignStmt)s).getLeftOp();
                if(leftOp instanceof Local)
                    info.setHeuristic((Local)leftOp, 9);
            }
        } while(true);
    }

    public void outASTForLoopNode(ASTForLoopNode node)
    {
        inFor = false;
    }

    public void outASTMethodNode(ASTMethodNode node)
    {
        if(DEBUG)
        {
            System.out.println("SET START");
            info.print();
            System.out.println("SET END");
        }
    }

    private Local checkBooleanUse(ConditionExpr condition)
    {
        boolean booleanUse = false;
        if((condition instanceof NeExpr) || (condition instanceof EqExpr))
        {
            Value op1 = condition.getOp1();
            Value op2 = condition.getOp2();
            if(op1 instanceof DIntConstant)
            {
                Type op1Type = ((DIntConstant)op1).type;
                if(op1Type instanceof BooleanType)
                    booleanUse = true;
            } else
            if(op2 instanceof DIntConstant)
            {
                Type op2Type = ((DIntConstant)op2).type;
                if(op2Type instanceof BooleanType)
                    booleanUse = true;
            }
            if(booleanUse)
            {
                if(op1 instanceof Local)
                    return (Local)op1;
                if(op2 instanceof Local)
                    return (Local)op2;
            } else
            {
                return null;
            }
        }
        return null;
    }

    public heuristicSet getHeuristicSet()
    {
        return info;
    }

    public void debug(String methodName, String debug)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append(methodName).append("    DEBUG: ").append(debug).toString());
    }

    public boolean DEBUG;
    public static final int CLASSNAME = 0;
    public static final int METHODNAME = 1;
    public static final int GETSET = 2;
    public static final int IF = 3;
    public static final int WHILE = 4;
    public static final int SWITCH = 5;
    public static final int ARRAYINDEX = 6;
    public static final int MAINARG = 7;
    public static final int FIELDASSIGN = 8;
    public static final int FORLOOPUPDATE = 9;
    public static final int CAST = 10;
    public static final int NUMBITS = 11;
    heuristicSet info;
    boolean inDefinitionStmt;
    Local definedLocal;
    boolean inIf;
    boolean inWhile;
    boolean inFor;
}
