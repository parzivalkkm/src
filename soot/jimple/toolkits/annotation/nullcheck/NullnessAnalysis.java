// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullnessAnalysis.java

package soot.jimple.toolkits.annotation.nullcheck;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.*;
import soot.shimple.PhiExpr;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ForwardBranchedFlowAnalysis;

public class NullnessAnalysis extends ForwardBranchedFlowAnalysis
{
    protected class AnalysisInfo extends BitSet
    {

        public int get(Value key)
        {
            if(!valueToIndex.containsKey(key))
            {
                return 0;
            } else
            {
                int index = ((Integer)valueToIndex.get(key)).intValue();
                return (get(index) ? 2 : 0) + (get(index + 1) ? 1 : 0);
            }
        }

        public void put(Value key, int val)
        {
            int index;
            if(!valueToIndex.containsKey(key))
            {
                index = used;
                used += 2;
                valueToIndex.put(key, Integer.valueOf(index));
            } else
            {
                index = ((Integer)valueToIndex.get(key)).intValue();
            }
            set(index, (val & 2) == 2);
            set(index + 1, (val & 1) == 1);
        }

        private static final long serialVersionUID = 0x8052e184ebb8a0ecL;
        final NullnessAnalysis this$0;

        public AnalysisInfo()
        {
            this.this$0 = NullnessAnalysis.this;
            super(used);
        }

        public AnalysisInfo(AnalysisInfo other)
        {
            this.this$0 = NullnessAnalysis.this;
            super(used);
            or(other);
        }
    }


    public NullnessAnalysis(UnitGraph graph)
    {
        super(graph);
        used = 0;
        doAnalysis();
    }

    protected void flowThrough(AnalysisInfo in, Unit u, List fallOut, List branchOuts)
    {
        AnalysisInfo out = new AnalysisInfo(in);
        AnalysisInfo outBranch = new AnalysisInfo(in);
        Stmt s = (Stmt)u;
        if(s instanceof JIfStmt)
            handleIfStmt((JIfStmt)s, in, out, outBranch);
        else
        if(s instanceof MonitorStmt)
            out.put(((MonitorStmt)s).getOp(), 2);
        if(s.containsArrayRef())
            handleArrayRef(s.getArrayRef(), out);
        if(s.containsFieldRef())
            handleFieldRef(s.getFieldRef(), out);
        if(s.containsInvokeExpr())
            handleInvokeExpr(s.getInvokeExpr(), out);
        if(s instanceof DefinitionStmt)
        {
            DefinitionStmt defStmt = (DefinitionStmt)s;
            if(defStmt.getLeftOp().getType() instanceof RefLikeType)
                handleRefTypeAssignment(defStmt, out);
        }
        AnalysisInfo next;
        for(Iterator iterator = fallOut.iterator(); iterator.hasNext(); copy(out, next))
            next = (AnalysisInfo)iterator.next();

        AnalysisInfo next;
        for(Iterator iterator1 = branchOuts.iterator(); iterator1.hasNext(); copy(outBranch, next))
            next = (AnalysisInfo)iterator1.next();

    }

    protected boolean isAlwaysNonNull(Value v)
    {
        return false;
    }

    private void handleIfStmt(JIfStmt ifStmt, AnalysisInfo in, AnalysisInfo out, AnalysisInfo outBranch)
    {
        Value condition = ifStmt.getCondition();
        if(condition instanceof JInstanceOfExpr)
            handleInstanceOfExpression((JInstanceOfExpr)condition, in, out, outBranch);
        else
        if((condition instanceof JEqExpr) || (condition instanceof JNeExpr))
            handleEqualityOrNonEqualityCheck((AbstractBinopExpr)condition, in, out, outBranch);
    }

    private void handleEqualityOrNonEqualityCheck(AbstractBinopExpr eqExpr, AnalysisInfo in, AnalysisInfo out, AnalysisInfo outBranch)
    {
        Value left = eqExpr.getOp1();
        Value right = eqExpr.getOp2();
        Value val = null;
        if(left == NullConstant.v())
        {
            if(right != NullConstant.v())
                val = right;
        } else
        if(right == NullConstant.v() && left != NullConstant.v())
            val = left;
        if(val instanceof Local)
            if(eqExpr instanceof JEqExpr)
                handleEquality(val, out, outBranch);
            else
            if(eqExpr instanceof JNeExpr)
                handleNonEquality(val, out, outBranch);
            else
                throw new IllegalStateException((new StringBuilder()).append("unexpected condition: ").append(eqExpr.getClass()).toString());
    }

    private void handleNonEquality(Value val, AnalysisInfo out, AnalysisInfo outBranch)
    {
        out.put(val, 1);
        outBranch.put(val, 2);
    }

    private void handleEquality(Value val, AnalysisInfo out, AnalysisInfo outBranch)
    {
        out.put(val, 2);
        outBranch.put(val, 1);
    }

    private void handleInstanceOfExpression(JInstanceOfExpr expr, AnalysisInfo in, AnalysisInfo out, AnalysisInfo outBranch)
    {
        Value op = expr.getOp();
        outBranch.put(op, 2);
    }

    private void handleArrayRef(ArrayRef arrayRef, AnalysisInfo out)
    {
        Value array = arrayRef.getBase();
        out.put(array, 2);
    }

    private void handleFieldRef(FieldRef fieldRef, AnalysisInfo out)
    {
        if(fieldRef instanceof InstanceFieldRef)
        {
            InstanceFieldRef instanceFieldRef = (InstanceFieldRef)fieldRef;
            out.put(instanceFieldRef.getBase(), 2);
        }
    }

    private void handleInvokeExpr(InvokeExpr invokeExpr, AnalysisInfo out)
    {
        if(invokeExpr instanceof InstanceInvokeExpr)
        {
            InstanceInvokeExpr instanceInvokeExpr = (InstanceInvokeExpr)invokeExpr;
            out.put(instanceInvokeExpr.getBase(), 2);
        }
    }

    private void handleRefTypeAssignment(DefinitionStmt assignStmt, AnalysisInfo out)
    {
        Value right = assignStmt.getRightOp();
        if(right instanceof JCastExpr)
            right = ((JCastExpr)right).getOp();
        Value left = assignStmt.getLeftOp();
        if(isAlwaysNonNull(right) || (right instanceof NewExpr) || (right instanceof NewArrayExpr) || (right instanceof NewMultiArrayExpr) || (right instanceof ThisRef) || (right instanceof StringConstant) || (right instanceof ClassConstant) || (right instanceof CaughtExceptionRef))
            out.put(left, 2);
        else
        if(right == NullConstant.v())
            out.put(left, 1);
        else
        if((left instanceof Local) && (right instanceof Local))
            out.put(left, out.get(right));
        else
        if((left instanceof Local) && (right instanceof PhiExpr))
            handlePhiExpr(out, left, (PhiExpr)right);
        else
            out.put(left, 3);
    }

    private void handlePhiExpr(AnalysisInfo out, Value left, PhiExpr right)
    {
        int curr = 0;
        Iterator iterator = right.getValues().iterator();
label0:
        do
        {
            do
            {
                if(iterator.hasNext())
                {
                    Value v = (Value)iterator.next();
                    switch(out.get(v))
                    {
                    case 3: // '\003'
                        out.put(left, 3);
                        return;

                    case 1: // '\001'
                        if(curr == 0)
                            curr = 1;
                        else
                        if(curr != 1)
                        {
                            out.put(left, 3);
                            return;
                        }
                        break;

                    case 2: // '\002'
                        if(curr != 0)
                            continue;
                        curr = 2;
                        break;
                    }
                } else
                {
                    out.put(left, curr);
                    return;
                }
                continue label0;
            } while(curr == 2);
            out.put(left, 3);
            return;
        } while(true);
    }

    protected void copy(AnalysisInfo s, AnalysisInfo d)
    {
        d.clear();
        d.or(s);
    }

    protected void merge(AnalysisInfo in1, AnalysisInfo in2, AnalysisInfo out)
    {
        out.clear();
        out.or(in1);
        out.or(in2);
    }

    protected AnalysisInfo newInitialFlow()
    {
        return new AnalysisInfo();
    }

    public boolean isAlwaysNullBefore(Unit s, Immediate i)
    {
        return ((AnalysisInfo)getFlowBefore(s)).get(i) == 1;
    }

    public boolean isAlwaysNonNullBefore(Unit s, Immediate i)
    {
        return ((AnalysisInfo)getFlowBefore(s)).get(i) == 2;
    }

    protected volatile void flowThrough(Object obj, Unit unit, List list, List list1)
    {
        flowThrough((AnalysisInfo)obj, unit, list, list1);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((AnalysisInfo)obj, (AnalysisInfo)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((AnalysisInfo)obj, (AnalysisInfo)obj1, (AnalysisInfo)obj2);
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    protected static final int BOTTOM = 0;
    protected static final int NULL = 1;
    protected static final int NON_NULL = 2;
    protected static final int TOP = 3;
    protected final HashMap valueToIndex = new HashMap();
    protected int used;
}
