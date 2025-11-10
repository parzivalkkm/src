// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImplicitFlowAliasStrategy.java

package soot.jimple.infoflow.aliasing;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.solver.IInfoflowSolver;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            AbstractBulkAliasStrategy

public class ImplicitFlowAliasStrategy extends AbstractBulkAliasStrategy
{

    public ImplicitFlowAliasStrategy(InfoflowManager manager)
    {
        super(manager);
        methodToAliases = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Map load(SootMethod method)
                throws Exception
            {
                return computeGlobalAliases(method);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final ImplicitFlowAliasStrategy this$0;

            
            {
                this.this$0 = ImplicitFlowAliasStrategy.this;
                super();
            }
        }
);
    }

    private Map computeGlobalAliases(SootMethod method)
    {
        Map res = new HashMap();
        Iterator iterator = method.getActiveBody().getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assign = (AssignStmt)u;
                if((assign.getLeftOp() instanceof FieldRef) && ((assign.getRightOp() instanceof FieldRef) || (assign.getRightOp() instanceof Local)) || (assign.getRightOp() instanceof FieldRef) && ((assign.getLeftOp() instanceof FieldRef) || (assign.getLeftOp() instanceof Local)))
                {
                    AccessPath apLeft = manager.getAccessPathFactory().createAccessPath(assign.getLeftOp(), true);
                    AccessPath apRight = manager.getAccessPathFactory().createAccessPath(assign.getRightOp(), true);
                    Set mapLeft = (Set)res.get(apLeft);
                    if(mapLeft == null)
                    {
                        mapLeft = new HashSet();
                        res.put(apLeft, mapLeft);
                    }
                    mapLeft.add(apRight);
                    Set mapRight = (Set)res.get(apRight);
                    if(mapRight == null)
                    {
                        mapRight = new HashSet();
                        res.put(apRight, mapRight);
                    }
                    mapRight.add(apLeft);
                }
            }
        } while(true);
        return res;
    }

    public void computeAliasTaints(Abstraction d1, Stmt src, Value targetValue, Set taintSet, SootMethod method, Abstraction newAbs)
    {
        Value baseValue = ((InstanceFieldRef)targetValue).getBase();
        Set aliases = (Set)((Map)methodToAliases.getUnchecked(method)).get(manager.getAccessPathFactory().createAccessPath(baseValue, true));
        if(aliases != null)
        {
            Iterator iterator = aliases.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPath ap = (AccessPath)iterator.next();
                AccessPath newAP = manager.getAccessPathFactory().merge(ap, newAbs.getAccessPath());
                Abstraction aliasAbs = newAbs.deriveNewAbstraction(newAP, null);
                if(taintSet.add(aliasAbs) && ap.isInstanceFieldRef())
                {
                    InstanceFieldRef aliasBaseVal = Jimple.v().newInstanceFieldRef(ap.getPlainValue(), ap.getFirstField().makeRef());
                    computeAliasTaints(d1, src, ((Value) (aliasBaseVal)), taintSet, method, aliasAbs);
                }
            } while(true);
        }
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

    public boolean hasProcessedMethod(SootMethod method)
    {
        return methodToAliases.getIfPresent(method) != null;
    }

    public IInfoflowSolver getSolver()
    {
        return null;
    }

    public void cleanup()
    {
        methodToAliases.invalidateAll();
        methodToAliases.cleanUp();
    }

    protected final LoadingCache methodToAliases;

}
