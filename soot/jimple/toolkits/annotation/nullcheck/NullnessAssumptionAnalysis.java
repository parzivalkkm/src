// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullnessAssumptionAnalysis.java

package soot.jimple.toolkits.annotation.nullcheck;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JCastExpr;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.BackwardFlowAnalysis;

public class NullnessAssumptionAnalysis extends BackwardFlowAnalysis
{
    protected static class AnalysisInfo extends HashMap
    {

        public Object get(Object key)
        {
            Object object = super.get(key);
            if(object == null)
                return NullnessAssumptionAnalysis.BOTTOM;
            else
                return object;
        }

        public AnalysisInfo()
        {
        }

        public AnalysisInfo(Map m)
        {
            super(m);
        }
    }


    public NullnessAssumptionAnalysis(UnitGraph graph)
    {
        super(graph);
        doAnalysis();
    }

    protected void flowThrough(AnalysisInfo in, Unit unit, AnalysisInfo outValue)
    {
        AnalysisInfo out = new AnalysisInfo(in);
        Stmt s = (Stmt)unit;
        if(s instanceof MonitorStmt)
            out.put(((MonitorStmt)s).getOp(), NON_NULL);
        if(s.containsArrayRef())
            handleArrayRef(s.getArrayRef(), out);
        if(s.containsFieldRef())
            handleFieldRef(s.getFieldRef(), out);
        if(s.containsInvokeExpr())
            handleInvokeExpr(s.getInvokeExpr(), out);
        DefinitionStmt defStmt = out.entrySet().iterator();
        do
        {
            if(!defStmt.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)defStmt.next();
            if(isAlwaysNonNull((Value)entry.getKey()))
                entry.setValue(NON_NULL);
        } while(true);
        if(s instanceof DefinitionStmt)
        {
            defStmt = (DefinitionStmt)s;
            if(defStmt.getLeftOp().getType() instanceof RefLikeType)
                handleRefTypeAssignment(defStmt, new AnalysisInfo(out), out);
        }
        Iterator outIter = out.keySet().iterator();
        do
        {
            if(!outIter.hasNext())
                break;
            Value v = (Value)outIter.next();
            if(!(v instanceof Local))
                outIter.remove();
        } while(true);
        copy(out, outValue);
    }

    protected boolean isAlwaysNonNull(Value v)
    {
        return false;
    }

    private void handleArrayRef(ArrayRef arrayRef, AnalysisInfo out)
    {
        out.put(arrayRef.getBase(), NON_NULL);
    }

    private void handleFieldRef(FieldRef fieldRef, AnalysisInfo out)
    {
        if(fieldRef instanceof InstanceFieldRef)
        {
            InstanceFieldRef instanceFieldRef = (InstanceFieldRef)fieldRef;
            out.put(instanceFieldRef.getBase(), NON_NULL);
        }
    }

    private void handleInvokeExpr(InvokeExpr invokeExpr, AnalysisInfo out)
    {
        if(invokeExpr instanceof InstanceInvokeExpr)
        {
            InstanceInvokeExpr instanceInvokeExpr = (InstanceInvokeExpr)invokeExpr;
            out.put(instanceInvokeExpr.getBase(), NON_NULL);
        }
    }

    private void handleRefTypeAssignment(DefinitionStmt assignStmt, AnalysisInfo rhsInfo, AnalysisInfo out)
    {
        Value right = assignStmt.getRightOp();
        if(right instanceof JCastExpr)
            right = ((JCastExpr)right).getOp();
        rhsInfo.put(right, BOTTOM);
        out.put(assignStmt.getLeftOp(), rhsInfo.get(right));
    }

    protected void copy(AnalysisInfo source, AnalysisInfo dest)
    {
        dest.clear();
        dest.putAll(source);
    }

    protected AnalysisInfo entryInitialFlow()
    {
        return new AnalysisInfo();
    }

    protected void merge(AnalysisInfo in1, AnalysisInfo in2, AnalysisInfo out)
    {
        HashSet values = new HashSet();
        values.addAll(in1.keySet());
        values.addAll(in2.keySet());
        out.clear();
        Value v;
        Object result;
        for(Iterator iterator = values.iterator(); iterator.hasNext(); out.put(v, result))
        {
            v = (Value)iterator.next();
            HashSet leftAndRight = new HashSet();
            leftAndRight.add(in1.get(v));
            leftAndRight.add(in2.get(v));
            if(leftAndRight.contains(BOTTOM))
            {
                result = BOTTOM;
                continue;
            }
            if(leftAndRight.contains(NON_NULL))
            {
                if(leftAndRight.contains(NULL))
                    result = BOTTOM;
                else
                    result = NON_NULL;
                continue;
            }
            if(leftAndRight.contains(NULL))
                result = NULL;
            else
                result = BOTTOM;
        }

    }

    protected AnalysisInfo newInitialFlow()
    {
        return new AnalysisInfo();
    }

    public boolean isAssumedNullBefore(Unit s, Immediate i)
    {
        return ((AnalysisInfo)getFlowBefore(s)).get(i) == NULL;
    }

    public boolean isAssumedNonNullBefore(Unit s, Immediate i)
    {
        return ((AnalysisInfo)getFlowBefore(s)).get(i) == NON_NULL;
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((AnalysisInfo)obj, (Unit)obj1, (AnalysisInfo)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((AnalysisInfo)obj, (AnalysisInfo)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((AnalysisInfo)obj, (AnalysisInfo)obj1, (AnalysisInfo)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    protected static final Object BOTTOM = new Object() {

        public String toString()
        {
            return "bottom";
        }

    }
;
    protected static final Object NULL = new Object() {

        public String toString()
        {
            return "null";
        }

    }
;
    protected static final Object NON_NULL = new Object() {

        public String toString()
        {
            return "non-null";
        }

    }
;
    protected static final Object TOP = new Object() {

        public String toString()
        {
            return "top";
        }

    }
;

}
