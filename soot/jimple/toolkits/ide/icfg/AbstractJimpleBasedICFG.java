// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractJimpleBasedICFG.java

package soot.jimple.toolkits.ide.icfg;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.toolkits.graph.*;

// Referenced classes of package soot.jimple.toolkits.ide.icfg:
//            BiDiInterproceduralCFG

public abstract class AbstractJimpleBasedICFG
    implements BiDiInterproceduralCFG
{

    public AbstractJimpleBasedICFG()
    {
        this(true);
    }

    protected Map createUnitToOwnerMap()
    {
        return new LinkedHashMap();
    }

    public AbstractJimpleBasedICFG(boolean enableExceptions)
    {
        unitToOwner = createUnitToOwnerMap();
        bodyToUnitGraph = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public DirectedGraph load(Body body)
                throws Exception
            {
                return makeGraph(body);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((Body)obj);
            }

            final AbstractJimpleBasedICFG this$0;

            
            {
                this.this$0 = AbstractJimpleBasedICFG.this;
                super();
            }
        }
);
        methodToParameterRefs = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public List load(SootMethod m)
                throws Exception
            {
                return m.getActiveBody().getParameterRefs();
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final AbstractJimpleBasedICFG this$0;

            
            {
                this.this$0 = AbstractJimpleBasedICFG.this;
                super();
            }
        }
);
        methodToCallsFromWithin = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Set load(SootMethod m)
                throws Exception
            {
                return getCallsFromWithinMethod(m);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final AbstractJimpleBasedICFG this$0;

            
            {
                this.this$0 = AbstractJimpleBasedICFG.this;
                super();
            }
        }
);
        this.enableExceptions = enableExceptions;
    }

    public Body getBodyOf(Unit u)
    {
        if(!$assertionsDisabled && !unitToOwner.containsKey(u))
        {
            throw new AssertionError((new StringBuilder()).append("Statement ").append(u).append(" not in unit-to-owner mapping").toString());
        } else
        {
            Body b = (Body)unitToOwner.get(u);
            return b;
        }
    }

    public SootMethod getMethodOf(Unit u)
    {
        Body b = getBodyOf(u);
        return b != null ? b.getMethod() : null;
    }

    public List getSuccsOf(Unit u)
    {
        Body body = getBodyOf(u);
        if(body == null)
        {
            return Collections.emptyList();
        } else
        {
            DirectedGraph unitGraph = getOrCreateUnitGraph(body);
            return unitGraph.getSuccsOf(u);
        }
    }

    public DirectedGraph getOrCreateUnitGraph(SootMethod m)
    {
        return getOrCreateUnitGraph(m.getActiveBody());
    }

    public DirectedGraph getOrCreateUnitGraph(Body body)
    {
        return (DirectedGraph)bodyToUnitGraph.getUnchecked(body);
    }

    protected DirectedGraph makeGraph(Body body)
    {
        return ((DirectedGraph) (enableExceptions ? ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body) : new BriefUnitGraph(body)));
    }

    protected Set getCallsFromWithinMethod(SootMethod m)
    {
        Set res = null;
        Iterator iterator = m.getActiveBody().getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(isCallStmt(u))
            {
                if(res == null)
                    res = new LinkedHashSet();
                res.add(u);
            }
        } while(true);
        return res != null ? res : Collections.emptySet();
    }

    public boolean isExitStmt(Unit u)
    {
        Body body = getBodyOf(u);
        DirectedGraph unitGraph = getOrCreateUnitGraph(body);
        return unitGraph.getTails().contains(u);
    }

    public boolean isStartPoint(Unit u)
    {
        Body body = getBodyOf(u);
        DirectedGraph unitGraph = getOrCreateUnitGraph(body);
        return unitGraph.getHeads().contains(u);
    }

    public boolean isFallThroughSuccessor(Unit u, Unit succ)
    {
        if(!$assertionsDisabled && !getSuccsOf(u).contains(succ))
            throw new AssertionError();
        if(!u.fallsThrough())
        {
            return false;
        } else
        {
            Body body = getBodyOf(u);
            return body.getUnits().getSuccOf(u) == succ;
        }
    }

    public boolean isBranchTarget(Unit u, Unit succ)
    {
        if(!$assertionsDisabled && !getSuccsOf(u).contains(succ))
            throw new AssertionError();
        if(!u.branches())
            return false;
        for(Iterator iterator = u.getUnitBoxes().iterator(); iterator.hasNext();)
        {
            UnitBox ub = (UnitBox)iterator.next();
            if(ub.getUnit() == succ)
                return true;
        }

        return false;
    }

    public List getParameterRefs(SootMethod m)
    {
        return (List)methodToParameterRefs.getUnchecked(m);
    }

    public Collection getStartPointsOf(SootMethod m)
    {
        if(m.hasActiveBody())
        {
            Body body = m.getActiveBody();
            DirectedGraph unitGraph = getOrCreateUnitGraph(body);
            return unitGraph.getHeads();
        } else
        {
            return Collections.emptySet();
        }
    }

    public boolean setOwnerStatement(Unit u, Body b)
    {
        return unitToOwner.put(u, b) == null;
    }

    public boolean isCallStmt(Unit u)
    {
        return ((Stmt)u).containsInvokeExpr();
    }

    public Set allNonCallStartNodes()
    {
        Set res = new LinkedHashSet(unitToOwner.keySet());
        Iterator iter = res.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Unit u = (Unit)iter.next();
            if(isStartPoint(u) || isCallStmt(u))
                iter.remove();
        } while(true);
        return res;
    }

    public Set allNonCallEndNodes()
    {
        Set res = new LinkedHashSet(unitToOwner.keySet());
        Iterator iter = res.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Unit u = (Unit)iter.next();
            if(isExitStmt(u) || isCallStmt(u))
                iter.remove();
        } while(true);
        return res;
    }

    public Collection getReturnSitesOfCallAt(Unit u)
    {
        return getSuccsOf(u);
    }

    public Set getCallsFromWithin(SootMethod m)
    {
        return (Set)methodToCallsFromWithin.getUnchecked(m);
    }

    public void initializeUnitToOwner(SootMethod m)
    {
        if(m.hasActiveBody())
        {
            Body b = m.getActiveBody();
            PatchingChain units = b.getUnits();
            Unit unit;
            for(Iterator iterator = units.iterator(); iterator.hasNext(); unitToOwner.put(unit, b))
                unit = (Unit)iterator.next();

        }
    }

    public List getPredsOf(Unit u)
    {
        if(!$assertionsDisabled && u == null)
            throw new AssertionError();
        Body body = getBodyOf(u);
        if(body == null)
        {
            return Collections.emptyList();
        } else
        {
            DirectedGraph unitGraph = getOrCreateUnitGraph(body);
            return unitGraph.getPredsOf(u);
        }
    }

    public Collection getEndPointsOf(SootMethod m)
    {
        if(m.hasActiveBody())
        {
            Body body = m.getActiveBody();
            DirectedGraph unitGraph = getOrCreateUnitGraph(body);
            return unitGraph.getTails();
        } else
        {
            return Collections.emptySet();
        }
    }

    public List getPredsOfCallAt(Unit u)
    {
        return getPredsOf(u);
    }

    public boolean isReturnSite(Unit n)
    {
        for(Iterator iterator = getPredsOf(n).iterator(); iterator.hasNext();)
        {
            Unit pred = (Unit)iterator.next();
            if(isCallStmt(pred))
                return true;
        }

        return false;
    }

    public boolean isReachable(Unit u)
    {
        return unitToOwner.containsKey(u);
    }

    public volatile boolean isReachable(Object obj)
    {
        return isReachable((Unit)obj);
    }

    public volatile boolean isReturnSite(Object obj)
    {
        return isReturnSite((Unit)obj);
    }

    public volatile List getParameterRefs(Object obj)
    {
        return getParameterRefs((SootMethod)obj);
    }

    public volatile DirectedGraph getOrCreateUnitGraph(Object obj)
    {
        return getOrCreateUnitGraph((SootMethod)obj);
    }

    public volatile List getPredsOfCallAt(Object obj)
    {
        return getPredsOfCallAt((Unit)obj);
    }

    public volatile Collection getEndPointsOf(Object obj)
    {
        return getEndPointsOf((SootMethod)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((Unit)obj);
    }

    public volatile boolean isBranchTarget(Object obj, Object obj1)
    {
        return isBranchTarget((Unit)obj, (Unit)obj1);
    }

    public volatile boolean isFallThroughSuccessor(Object obj, Object obj1)
    {
        return isFallThroughSuccessor((Unit)obj, (Unit)obj1);
    }

    public volatile boolean isStartPoint(Object obj)
    {
        return isStartPoint((Unit)obj);
    }

    public volatile boolean isExitStmt(Object obj)
    {
        return isExitStmt((Unit)obj);
    }

    public volatile boolean isCallStmt(Object obj)
    {
        return isCallStmt((Unit)obj);
    }

    public volatile Collection getReturnSitesOfCallAt(Object obj)
    {
        return getReturnSitesOfCallAt((Unit)obj);
    }

    public volatile Collection getStartPointsOf(Object obj)
    {
        return getStartPointsOf((SootMethod)obj);
    }

    public volatile Set getCallsFromWithin(Object obj)
    {
        return getCallsFromWithin((SootMethod)obj);
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((Unit)obj);
    }

    public volatile Object getMethodOf(Object obj)
    {
        return getMethodOf((Unit)obj);
    }

    protected final boolean enableExceptions;
    private final Map unitToOwner;
    protected LoadingCache bodyToUnitGraph;
    protected LoadingCache methodToParameterRefs;
    protected LoadingCache methodToCallsFromWithin;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/ide/icfg/AbstractJimpleBasedICFG.desiredAssertionStatus();

}
