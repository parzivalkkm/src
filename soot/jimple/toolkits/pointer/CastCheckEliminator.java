// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastCheckEliminator.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.ForwardBranchedFlowAnalysis;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            LocalTypeSet, CastCheckTag

public class CastCheckEliminator extends ForwardBranchedFlowAnalysis
{

    public CastCheckEliminator(BriefUnitGraph cfg)
    {
        super(cfg);
        makeInitialSet();
        doAnalysis();
        tagCasts();
    }

    protected void tagCasts()
    {
        Iterator iterator = ((UnitGraph)graph).getBody().getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                Value rhs = ((AssignStmt)u).getRightOp();
                if(rhs instanceof CastExpr)
                {
                    CastExpr cast = (CastExpr)rhs;
                    Type t = cast.getCastType();
                    if(t instanceof RefType)
                    {
                        Value op = cast.getOp();
                        if(op instanceof Local)
                        {
                            LocalTypeSet set = (LocalTypeSet)getFlowBefore(u);
                            u.addTag(new CastCheckTag(set.get(set.indexOf((Local)op, (RefType)t))));
                        } else
                        {
                            if(!$assertionsDisabled && !(op instanceof NullConstant))
                                throw new AssertionError();
                            u.addTag(new CastCheckTag(true));
                        }
                    }
                }
            }
        } while(true);
    }

    protected void makeInitialSet()
    {
        Body body = ((UnitGraph)graph).getBody();
        List refLocals = new ArrayList();
        List types = body.getLocals().iterator();
        do
        {
            if(!types.hasNext())
                break;
            Local l = (Local)types.next();
            if(l.getType() instanceof RefType)
                refLocals.add(l);
        } while(true);
        types = new ArrayList();
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                Value rhs = ((AssignStmt)u).getRightOp();
                if(rhs instanceof CastExpr)
                {
                    Type t = ((CastExpr)rhs).getCastType();
                    if((t instanceof RefType) && !types.contains(t))
                        types.add(t);
                }
            }
        } while(true);
        emptySet = new LocalTypeSet(refLocals, types);
    }

    protected LocalTypeSet newInitialFlow()
    {
        LocalTypeSet ret = (LocalTypeSet)emptySet.clone();
        ret.setAllBits();
        return ret;
    }

    protected void flowThrough(LocalTypeSet in, Unit unit, List outFallVals, List outBranchVals)
    {
        LocalTypeSet out = (LocalTypeSet)in.clone();
        LocalTypeSet outBranch = out;
        Iterator iterator = unit.getDefBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox b = (ValueBox)iterator.next();
            Value v = b.getValue();
            if((v instanceof Local) && (v.getType() instanceof RefType))
                out.killLocal((Local)v);
        } while(true);
        if(unit instanceof AssignStmt)
        {
            AssignStmt astmt = (AssignStmt)unit;
            Value rhs = astmt.getRightOp();
            Value lhs = astmt.getLeftOp();
            if((lhs instanceof Local) && (rhs.getType() instanceof RefType))
            {
                Local l = (Local)lhs;
                if(rhs instanceof NewExpr)
                    out.localMustBeSubtypeOf(l, (RefType)rhs.getType());
                else
                if(rhs instanceof CastExpr)
                {
                    CastExpr cast = (CastExpr)rhs;
                    Type castType = cast.getCastType();
                    if((castType instanceof RefType) && (cast.getOp() instanceof Local))
                    {
                        RefType refType = (RefType)castType;
                        Local opLocal = (Local)cast.getOp();
                        out.localCopy(l, opLocal);
                        out.localMustBeSubtypeOf(l, refType);
                        out.localMustBeSubtypeOf(opLocal, refType);
                    }
                } else
                if(rhs instanceof Local)
                    out.localCopy(l, (Local)rhs);
            }
        } else
        if(unit instanceof IfStmt)
        {
            IfStmt ifstmt = (IfStmt)unit;
            List unitPreds = graph.getPredsOf(unit);
            if(unitPreds.size() == 1)
            {
                Unit predecessor = (Unit)unitPreds.get(0);
                if(predecessor instanceof AssignStmt)
                {
                    AssignStmt pred = (AssignStmt)predecessor;
                    Value predRHS = pred.getRightOp();
                    if(predRHS instanceof InstanceOfExpr)
                    {
                        InstanceOfExpr iofexpr = (InstanceOfExpr)predRHS;
                        Type iofCheckType = iofexpr.getCheckType();
                        if(iofCheckType instanceof RefType)
                        {
                            Value iofOp = iofexpr.getOp();
                            if(iofOp instanceof Local)
                            {
                                ConditionExpr c = (ConditionExpr)ifstmt.getCondition();
                                if(c.getOp1().equals(pred.getLeftOp()))
                                {
                                    Value conditionOp2 = c.getOp2();
                                    if((conditionOp2 instanceof IntConstant) && ((IntConstant)conditionOp2).value == 0)
                                        if(c instanceof NeExpr)
                                        {
                                            outBranch = (LocalTypeSet)out.clone();
                                            outBranch.localMustBeSubtypeOf((Local)iofOp, (RefType)iofCheckType);
                                        } else
                                        if(c instanceof EqExpr)
                                        {
                                            outBranch = (LocalTypeSet)out.clone();
                                            out.localMustBeSubtypeOf((Local)iofOp, (RefType)iofCheckType);
                                        }
                                }
                            }
                        }
                    }
                }
            }
        }
        LocalTypeSet ts;
        for(Iterator iterator1 = outFallVals.iterator(); iterator1.hasNext(); copy(out, ts))
            ts = (LocalTypeSet)iterator1.next();

        LocalTypeSet ts;
        for(Iterator iterator2 = outBranchVals.iterator(); iterator2.hasNext(); copy(outBranch, ts))
            ts = (LocalTypeSet)iterator2.next();

    }

    protected void copy(LocalTypeSet s, LocalTypeSet d)
    {
        d.and(s);
        d.or(s);
    }

    protected void merge(LocalTypeSet in1, LocalTypeSet in2, LocalTypeSet o)
    {
        o.setAllBits();
        o.and(in1);
        o.and(in2);
    }

    protected LocalTypeSet entryInitialFlow()
    {
        return (LocalTypeSet)emptySet.clone();
    }

    protected volatile void flowThrough(Object obj, Unit unit, List list, List list1)
    {
        flowThrough((LocalTypeSet)obj, unit, list, list1);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((LocalTypeSet)obj, (LocalTypeSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((LocalTypeSet)obj, (LocalTypeSet)obj1, (LocalTypeSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    protected LocalTypeSet emptySet;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/pointer/CastCheckEliminator.desiredAssertionStatus();

}
