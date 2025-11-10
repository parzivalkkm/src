// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PtsBasedAliasStrategy.java

package soot.jimple.infoflow.aliasing;

import com.google.common.collect.*;
import heros.solver.PathEdge;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.solver.IInfoflowSolver;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            AbstractBulkAliasStrategy

public class PtsBasedAliasStrategy extends AbstractBulkAliasStrategy
{

    public PtsBasedAliasStrategy(InfoflowManager manager)
    {
        super(manager);
    }

    public void computeAliasTaints(Abstraction d1, Stmt src, Value targetValue, Set taintSet, SootMethod method, Abstraction newAbs)
    {
        computeAliasTaintsInternal(d1, method, newAbs, Collections.emptyList(), Collections.emptyList(), newAbs.getAccessPath().getTaintSubFields(), src);
    }

    public void computeAliasTaintsInternal(Abstraction d1, SootMethod method, Abstraction newAbs, List appendFields, List appendTypes, boolean taintSubFields, Stmt actStmt)
    {
        Set d1s;
label0:
        {
            synchronized(aliases)
            {
                if(!aliases.contains(method, newAbs))
                    break MISSING_BLOCK_LABEL_65;
                d1s = (Set)aliases.get(method, newAbs);
                if(!d1s.contains(d1))
                    break label0;
            }
            return;
        }
        d1s.add(d1);
        break MISSING_BLOCK_LABEL_93;
        d1s = Sets.newIdentityHashSet();
        d1s.add(d1);
        aliases.put(method, newAbs, d1s);
        table;
        JVM INSTR monitorexit ;
          goto _L1
        exception;
        throw exception;
_L1:
        AccessPath ap = newAbs.getAccessPath();
        if(ap.isInstanceFieldRef() && ap.getFirstField() != null || ap.isStaticFieldRef() && ap.getFieldCount() > 1)
        {
            List appendList = new LinkedList(appendFields);
            appendList.add(0, newAbs.getAccessPath().getLastField());
            List typesList = new LinkedList(appendTypes);
            typesList.add(0, newAbs.getAccessPath().getLastFieldType());
            computeAliasTaintsInternal(d1, method, newAbs.deriveNewAbstraction(newAbs.getAccessPath().dropLastField(), null), appendList, typesList, taintSubFields, actStmt);
        }
        if(ap.getFieldCount() > 1)
            return;
        PointsToSet ptsTaint = getPointsToSet(newAbs.getAccessPath());
        SootField appendFieldsA[] = (SootField[])appendFields.toArray(new SootField[appendFields.size()]);
        Type appendTypesA[] = (Type[])appendTypes.toArray(new Type[appendTypes.size()]);
        boolean beforeActUnit = method.getActiveBody().getUnits().contains(actStmt);
        Iterator iterator = method.getActiveBody().getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            Stmt stmt = (Stmt)u;
            if(stmt == actStmt)
                beforeActUnit = false;
            if(stmt.containsInvokeExpr())
            {
                InvokeExpr invExpr = stmt.getInvokeExpr();
                boolean baseAliases = false;
                if((invExpr instanceof InstanceInvokeExpr) && !newAbs.getAccessPath().isStaticFieldRef())
                {
                    InstanceInvokeExpr iinvExpr = (InstanceInvokeExpr)invExpr;
                    PointsToSet ptsBase = getPointsToSet((Local)iinvExpr.getBase());
                    PointsToSet ptsBaseOrg = getPointsToSet(newAbs.getAccessPath().getPlainValue());
                    baseAliases = ptsBase.hasNonEmptyIntersection(ptsBaseOrg);
                }
                boolean parameterAliases = false;
                Iterator iterator1 = invExpr.getArgs().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Value arg = (Value)iterator1.next();
                    if(!(arg instanceof Local) || !getPointsToSet(arg).hasNonEmptyIntersection(ptsTaint))
                        continue;
                    parameterAliases = true;
                    break;
                } while(true);
                if(baseAliases || parameterAliases)
                {
                    AccessPath newAP = manager.getAccessPathFactory().appendFields(newAbs.getAccessPath(), appendFieldsA, appendTypesA, taintSubFields);
                    Abstraction absCallee = newAbs.deriveNewAbstraction(newAP, stmt);
                    if(beforeActUnit)
                        absCallee = absCallee.deriveInactiveAbstraction(actStmt);
                    manager.getForwardSolver().processEdge(new PathEdge(d1, u, absCallee));
                }
                continue;
            }
            if(u instanceof DefinitionStmt)
            {
                DefinitionStmt assign = (DefinitionStmt)u;
                if(((assign.getRightOp() instanceof FieldRef) || (assign.getRightOp() instanceof Local) || (assign.getRightOp() instanceof ArrayRef)) && isAliasedAtStmt(ptsTaint, assign.getRightOp()) && appendFields != null && appendFields.size() > 0)
                {
                    Abstraction aliasAbsLeft = newAbs.deriveNewAbstraction(manager.getAccessPathFactory().createAccessPath(assign.getLeftOp(), appendFieldsA, taintSubFields), stmt);
                    if(beforeActUnit)
                        aliasAbsLeft = aliasAbsLeft.deriveInactiveAbstraction(actStmt);
                    computeAliasTaints(d1, stmt, assign.getLeftOp(), Collections.emptySet(), method, aliasAbsLeft);
                }
                if(((assign.getLeftOp() instanceof FieldRef) || (assign.getLeftOp() instanceof Local) || (assign.getLeftOp() instanceof ArrayRef)) && ((assign.getRightOp() instanceof FieldRef) || (assign.getRightOp() instanceof Local) || (assign.getRightOp() instanceof ArrayRef)) && isAliasedAtStmt(ptsTaint, assign.getLeftOp()))
                {
                    Abstraction aliasAbsRight = newAbs.deriveNewAbstraction(manager.getAccessPathFactory().createAccessPath(assign.getRightOp(), appendFieldsA, taintSubFields), stmt);
                    if(beforeActUnit)
                        aliasAbsRight = aliasAbsRight.deriveInactiveAbstraction(actStmt);
                    manager.getForwardSolver().processEdge(new PathEdge(d1, u, aliasAbsRight));
                }
            }
        } while(true);
        return;
    }

    private boolean isAliasedAtStmt(PointsToSet ptsTaint, Value val)
    {
        PointsToSet ptsRight = getPointsToSet(val);
        return ptsTaint.hasNonEmptyIntersection(ptsRight);
    }

    private PointsToSet getPointsToSet(Value targetValue)
    {
        PointsToAnalysis pta = Scene.v().getPointsToAnalysis();
        PointsToAnalysis pointstoanalysis = pta;
        JVM INSTR monitorenter ;
        if(targetValue instanceof Local)
            return pta.reachingObjects((Local)targetValue);
        if(!(targetValue instanceof InstanceFieldRef)) goto _L2; else goto _L1
_L1:
        InstanceFieldRef iref = (InstanceFieldRef)targetValue;
        pta.reachingObjects((Local)iref.getBase(), iref.getField());
        pointstoanalysis;
        JVM INSTR monitorexit ;
        return;
_L2:
        if(!(targetValue instanceof StaticFieldRef)) goto _L4; else goto _L3
_L3:
        StaticFieldRef sref = (StaticFieldRef)targetValue;
        pta.reachingObjects(sref.getField());
        pointstoanalysis;
        JVM INSTR monitorexit ;
        return;
_L4:
        if(!(targetValue instanceof ArrayRef)) goto _L6; else goto _L5
_L5:
        ArrayRef aref = (ArrayRef)targetValue;
        pta.reachingObjects((Local)aref.getBase());
        pointstoanalysis;
        JVM INSTR monitorexit ;
        return;
_L6:
        throw new RuntimeException((new StringBuilder()).append("Unexpected value type for aliasing: ").append(targetValue.getClass()).toString());
        Exception exception;
        exception;
        throw exception;
    }

    private PointsToSet getPointsToSet(AccessPath accessPath)
    {
        if(accessPath.isLocal())
            return Scene.v().getPointsToAnalysis().reachingObjects(accessPath.getPlainValue());
        if(accessPath.isInstanceFieldRef())
            return Scene.v().getPointsToAnalysis().reachingObjects(accessPath.getPlainValue(), accessPath.getFirstField());
        if(accessPath.isStaticFieldRef())
            return Scene.v().getPointsToAnalysis().reachingObjects(accessPath.getFirstField());
        else
            throw new RuntimeException("Unexepected access path type");
    }

    public void injectCallingContext(Abstraction abstraction, IInfoflowSolver iinfoflowsolver, SootMethod sootmethod, Unit unit, Abstraction abstraction1, Abstraction abstraction2)
    {
    }

    public boolean isFlowSensitive()
    {
        return false;
    }

    public boolean requiresAnalysisOnReturn()
    {
        return true;
    }

    public IInfoflowSolver getSolver()
    {
        return null;
    }

    public void cleanup()
    {
        aliases.clear();
    }

    private final Table aliases = HashBasedTable.create();
}
