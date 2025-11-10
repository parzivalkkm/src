// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionalUnitGraph.java

package soot.toolkits.graph;

import java.util.*;
import soot.*;
import soot.baf.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.exceptions.ThrowableSet;
import soot.util.*;

// Referenced classes of package soot.toolkits.graph:
//            UnitGraph, ExceptionalGraph

public class ExceptionalUnitGraph extends UnitGraph
    implements ExceptionalGraph
{
    public static class ExceptionDest
        implements ExceptionalGraph.ExceptionDest
    {

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (throwables != null ? throwables.hashCode() : 0);
            result = 31 * result + (trap != null ? trap.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null || getClass() != obj.getClass())
                return false;
            ExceptionDest other = (ExceptionDest)obj;
            if(throwables == null)
            {
                if(other.throwables != null)
                    return false;
            } else
            if(!throwables.equals(other.throwables))
                return false;
            if(trap == null)
            {
                if(other.trap != null)
                    return false;
            } else
            if(!trap.equals(other.trap))
                return false;
            return true;
        }

        public Trap getTrap()
        {
            return trap;
        }

        public ThrowableSet getThrowables()
        {
            return throwables;
        }

        public Unit getHandlerNode()
        {
            if(trap == null)
                return null;
            else
                return trap.getHandlerUnit();
        }

        public String toString()
        {
            StringBuffer buf = new StringBuffer();
            buf.append(getThrowables());
            buf.append(" -> ");
            if(trap == null)
                buf.append("(escapes)");
            else
                buf.append(trap.toString());
            return buf.toString();
        }

        public volatile Object getHandlerNode()
        {
            return getHandlerNode();
        }

        private Trap trap;
        private ThrowableSet throwables;

        protected ExceptionDest(Trap trap, ThrowableSet throwables)
        {
            this.trap = trap;
            this.throwables = throwables;
        }
    }


    public ExceptionalUnitGraph(Body body, ThrowAnalysis throwAnalysis, boolean omitExceptingUnitEdges)
    {
        super(body);
        initialize(throwAnalysis, omitExceptingUnitEdges);
    }

    public ExceptionalUnitGraph(Body body, ThrowAnalysis throwAnalysis)
    {
        this(body, throwAnalysis, Options.v().omit_excepting_unit_edges());
    }

    public ExceptionalUnitGraph(Body body)
    {
        this(body, Scene.v().getDefaultThrowAnalysis(), Options.v().omit_excepting_unit_edges());
    }

    protected ExceptionalUnitGraph(Body body, boolean ignoredBogusParameter)
    {
        super(body);
    }

    protected void initialize(ThrowAnalysis throwAnalysis, boolean omitExceptingUnitEdges)
    {
        int size = unitChain.size();
        if(Options.v().time())
            Timers.v().graphTimer.start();
        unitToUnexceptionalSuccs = new LinkedHashMap(size * 2 + 1, 0.7F);
        unitToUnexceptionalPreds = new LinkedHashMap(size * 2 + 1, 0.7F);
        buildUnexceptionalEdges(unitToUnexceptionalSuccs, unitToUnexceptionalPreds);
        this.throwAnalysis = throwAnalysis;
        Set trapUnitsThatAreHeads;
        if(body.getTraps().isEmpty())
        {
            unitToExceptionDests = Collections.emptyMap();
            unitToExceptionalSuccs = Collections.emptyMap();
            unitToExceptionalPreds = Collections.emptyMap();
            trapUnitsThatAreHeads = Collections.emptySet();
            unitToSuccs = unitToUnexceptionalSuccs;
            unitToPreds = unitToUnexceptionalPreds;
        } else
        {
            unitToExceptionDests = buildExceptionDests(throwAnalysis);
            unitToExceptionalSuccs = new LinkedHashMap(unitToExceptionDests.size() * 2 + 1, 0.7F);
            unitToExceptionalPreds = new LinkedHashMap(body.getTraps().size() * 2 + 1, 0.7F);
            trapUnitsThatAreHeads = buildExceptionalEdges(throwAnalysis, unitToExceptionDests, unitToExceptionalSuccs, unitToExceptionalPreds, omitExceptingUnitEdges);
            unitToSuccs = combineMapValues(unitToUnexceptionalSuccs, unitToExceptionalSuccs);
            unitToPreds = combineMapValues(unitToUnexceptionalPreds, unitToExceptionalPreds);
        }
        buildHeadsAndTails(trapUnitsThatAreHeads);
        if(Options.v().time())
            Timers.v().graphTimer.end();
        PhaseDumper.v().dumpGraph(this);
    }

    protected Map buildExceptionDests(ThrowAnalysis throwAnalysis)
    {
        Chain units;
        Map unitToUncaughtThrowables;
        Map result;
        Iterator iterator;
        units = body.getUnits();
        unitToUncaughtThrowables = new LinkedHashMap(units.size());
        result = null;
        iterator = body.getTraps().iterator();
_L2:
        Trap trap;
        RefType catcher;
        Iterator unitIt;
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_338;
        trap = (Trap)iterator.next();
        catcher = trap.getException().getType();
        unitIt = units.iterator(trap.getBeginUnit(), units.getPredOf(trap.getEndUnit()));
_L4:
        Unit unit;
        ThrowableSet thrownSet;
        soot.toolkits.exceptions.ThrowableSet.Pair catchableAs;
        while(unitIt.hasNext()) 
        {
            unit = (Unit)unitIt.next();
            thrownSet = (ThrowableSet)unitToUncaughtThrowables.get(unit);
            if(thrownSet == null)
                thrownSet = throwAnalysis.mightThrow(unit);
            catchableAs = thrownSet.whichCatchableAs(catcher);
            if(catchableAs.getCaught().equals(soot.toolkits.exceptions.ThrowableSet.Manager.v().EMPTY))
                continue; /* Loop/switch isn't completed */
            result = addDestToMap(result, unit, trap, catchableAs.getCaught());
            unitToUncaughtThrowables.put(unit, catchableAs.getUncaught());
        }
        if(true) goto _L2; else goto _L1
_L1:
        if($assertionsDisabled || thrownSet.equals(catchableAs.getUncaught())) goto _L4; else goto _L3
_L3:
        throw new AssertionError((new StringBuilder()).append("ExceptionalUnitGraph.buildExceptionDests(): catchableAs.caught == EMPTY, but catchableAs.uncaught != thrownSet").append(System.getProperty("line.separator")).append(body.getMethod().getSubSignature()).append(" Unit: ").append(unit.toString()).append(System.getProperty("line.separator")).append(" catchableAs.getUncaught() == ").append(catchableAs.getUncaught().toString()).append(System.getProperty("line.separator")).append(" thrownSet == ").append(thrownSet.toString()).toString());
        Iterator iterator1 = unitToUncaughtThrowables.entrySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            Unit unit = (Unit)entry.getKey();
            ThrowableSet escaping = (ThrowableSet)entry.getValue();
            if(escaping != soot.toolkits.exceptions.ThrowableSet.Manager.v().EMPTY)
                result = addDestToMap(result, unit, null, escaping);
        } while(true);
        return result != null ? result : Collections.emptyMap();
    }

    private Map addDestToMap(Map map, Unit u, Trap t, ThrowableSet caught)
    {
        Collection dests = map != null ? (Collection)map.get(u) : null;
        if(dests == null)
        {
            if(t == null)
                return map;
            if(map == null)
                map = new LinkedHashMap(unitChain.size() * 2 + 1);
            dests = new ArrayList(3);
            map.put(u, dests);
        }
        dests.add(new ExceptionDest(t, caught));
        return map;
    }

    protected Set buildExceptionalEdges(ThrowAnalysis throwAnalysis, Map unitToExceptionDests, Map unitToSuccs, Map unitToPreds, boolean omitExceptingUnitEdges)
    {
        Set trapsThatAreHeads = new ArraySet();
        Unit entryPoint = (Unit)unitChain.getFirst();
        for(Iterator iterator = unitToExceptionDests.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Unit thrower = (Unit)entry.getKey();
            List throwersPreds = getUnexceptionalPredsOf(thrower);
            Collection dests = (Collection)entry.getValue();
            boolean alwaysAddSelfEdges = !omitExceptingUnitEdges || mightHaveSideEffects(thrower);
            ThrowableSet predThrowables = null;
            ThrowableSet selfThrowables = null;
            if(thrower instanceof ThrowInst)
            {
                ThrowInst throwInst = (ThrowInst)thrower;
                predThrowables = throwAnalysis.mightThrowImplicitly(throwInst);
                selfThrowables = throwAnalysis.mightThrowExplicitly(throwInst);
            } else
            if(thrower instanceof ThrowStmt)
            {
                ThrowStmt throwStmt = (ThrowStmt)thrower;
                predThrowables = throwAnalysis.mightThrowImplicitly(throwStmt);
                selfThrowables = throwAnalysis.mightThrowExplicitly(throwStmt);
            }
            Iterator iterator5 = dests.iterator();
            while(iterator5.hasNext()) 
            {
                ExceptionDest dest = (ExceptionDest)iterator5.next();
                if(dest.getTrap() != null)
                {
                    Unit catcher = dest.getTrap().getHandlerUnit();
                    RefType trapsType = dest.getTrap().getException().getType();
                    if(predThrowables == null || predThrowables.catchableAs(trapsType))
                    {
                        if(thrower == entryPoint)
                            trapsThatAreHeads.add(catcher);
                        Unit pred;
                        for(Iterator iterator6 = throwersPreds.iterator(); iterator6.hasNext(); addEdge(unitToSuccs, unitToPreds, pred, catcher))
                            pred = (Unit)iterator6.next();

                    }
                    if(alwaysAddSelfEdges || selfThrowables != null && selfThrowables.catchableAs(trapsType))
                        addEdge(unitToSuccs, unitToPreds, thrower, catcher);
                }
            }
        }

        LinkedList workList = new LinkedList();
        Iterator iterator1 = body.getTraps().iterator();
        class _cls1CFGEdge
        {

            public boolean equals(Object rhs)
            {
                if(rhs == this)
                    return true;
                if(!(rhs instanceof _cls1CFGEdge))
                {
                    return false;
                } else
                {
                    _cls1CFGEdge rhsEdge = (_cls1CFGEdge)rhs;
                    return head == rhsEdge.head && tail == rhsEdge.tail;
                }
            }

            public int hashCode()
            {
                int result = 17;
                result = 37 * result + head.hashCode();
                result = 37 * result + tail.hashCode();
                return result;
            }

            Unit head;
            Unit tail;
            final ExceptionalUnitGraph this$0;

            _cls1CFGEdge(Unit head, Unit tail)
            {
                this.this$0 = ExceptionalUnitGraph.this;
                super();
                if(tail == null)
                {
                    throw new RuntimeException((new StringBuilder()).append("invalid CFGEdge(").append(head != null ? head.toString() : "null").append(',').append("null").append(')').toString());
                } else
                {
                    this.head = head;
                    this.tail = tail;
                    return;
                }
            }
        }

        do
        {
            if(!iterator1.hasNext())
                break;
            Trap trap = (Trap)iterator1.next();
            Unit handlerStart = trap.getHandlerUnit();
            if(mightThrowToIntraproceduralCatcher(handlerStart))
            {
                List handlerPreds = getUnexceptionalPredsOf(handlerStart);
                Unit pred;
                for(Iterator iterator2 = handlerPreds.iterator(); iterator2.hasNext(); workList.addLast(new _cls1CFGEdge(pred, handlerStart)))
                    pred = (Unit)iterator2.next();

                handlerPreds = getExceptionalPredsOf(handlerStart);
                Unit pred;
                for(Iterator iterator3 = handlerPreds.iterator(); iterator3.hasNext(); workList.addLast(new _cls1CFGEdge(pred, handlerStart)))
                    pred = (Unit)iterator3.next();

                if(trapsThatAreHeads.contains(handlerStart))
                    workList.addLast(new _cls1CFGEdge(null, handlerStart));
            }
        } while(true);
        while(workList.size() > 0) 
        {
            _cls1CFGEdge edgeToThrower = (_cls1CFGEdge)workList.removeFirst();
            Unit pred = edgeToThrower.head;
            Unit thrower = edgeToThrower.tail;
            Collection throwerDests = getExceptionDests(thrower);
            Iterator iterator4 = throwerDests.iterator();
            while(iterator4.hasNext()) 
            {
                ExceptionDest dest = (ExceptionDest)iterator4.next();
                if(dest.getTrap() != null)
                {
                    Unit handlerStart = dest.getTrap().getHandlerUnit();
                    boolean edgeAdded = false;
                    if(pred == null)
                    {
                        if(!trapsThatAreHeads.contains(handlerStart))
                        {
                            trapsThatAreHeads.add(handlerStart);
                            edgeAdded = true;
                        }
                    } else
                    if(!getExceptionalSuccsOf(pred).contains(handlerStart))
                    {
                        addEdge(unitToSuccs, unitToPreds, pred, handlerStart);
                        edgeAdded = true;
                    }
                    if(edgeAdded && mightThrowToIntraproceduralCatcher(handlerStart))
                        workList.addLast(new _cls1CFGEdge(pred, handlerStart));
                }
            }
        }
        return trapsThatAreHeads;
    }

    static boolean mightHaveSideEffects(Unit u)
    {
label0:
        {
            if(u instanceof Inst)
            {
                Inst i = (Inst)u;
                return i.containsInvokeExpr() || (i instanceof StaticPutInst) || (i instanceof StaticGetInst) || (i instanceof NewInst);
            }
            if(!(u instanceof Stmt))
                break label0;
            Iterator iterator = u.getUseBoxes().iterator();
            Value v;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                ValueBox vb = (ValueBox)iterator.next();
                v = vb.getValue();
            } while(!(v instanceof StaticFieldRef) && !(v instanceof InvokeExpr) && !(v instanceof NewExpr));
            return true;
        }
        return false;
    }

    private boolean mightThrowToIntraproceduralCatcher(Unit u)
    {
        for(Iterator iterator = getExceptionDests(u).iterator(); iterator.hasNext();)
        {
            ExceptionDest dest = (ExceptionDest)iterator.next();
            if(dest.getTrap() != null)
                return true;
        }

        return false;
    }

    protected void buildHeadsAndTails()
        throws IllegalStateException
    {
        throw new IllegalStateException("ExceptionalUnitGraph uses buildHeadsAndTails(List) instead of buildHeadsAndTails()");
    }

    private void buildHeadsAndTails(Set additionalHeads)
    {
        heads = new ArrayList(additionalHeads.size() + 1);
        heads.addAll(additionalHeads);
        if(unitChain.isEmpty())
            throw new IllegalStateException((new StringBuilder()).append("No body for method ").append(body.getMethod().getSignature()).toString());
        Unit entryPoint = (Unit)unitChain.getFirst();
        if(!heads.contains(entryPoint))
            heads.add(entryPoint);
        tails = new ArrayList();
        Iterator iterator = unitChain.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if((u instanceof ReturnStmt) || (u instanceof ReturnVoidStmt) || (u instanceof ReturnInst) || (u instanceof ReturnVoidInst))
                tails.add(u);
            else
            if((u instanceof ThrowStmt) || (u instanceof ThrowInst))
            {
                int escapeMethodCount = 0;
                Iterator iterator1 = getExceptionDests(u).iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    ExceptionDest dest = (ExceptionDest)iterator1.next();
                    if(dest.getTrap() == null)
                        escapeMethodCount++;
                } while(true);
                if(escapeMethodCount > 0)
                    tails.add(u);
            }
        } while(true);
    }

    public Collection getExceptionDests(Unit u)
    {
        Collection result = (Collection)unitToExceptionDests.get(u);
        if(result == null)
        {
            ExceptionDest e = new ExceptionDest(null, u) {

                public ThrowableSet getThrowables()
                {
                    if(null == throwables)
                        throwables = throwAnalysis.mightThrow(u);
                    return throwables;
                }

                private ThrowableSet throwables;
                final Unit val$u;
                final ExceptionalUnitGraph this$0;

            
            {
                this.this$0 = ExceptionalUnitGraph.this;
                u = unit;
                super(trap, throwables);
            }
            }
;
            return Collections.singletonList(e);
        } else
        {
            return result;
        }
    }

    public List getUnexceptionalPredsOf(Unit u)
    {
        List preds = (List)unitToUnexceptionalPreds.get(u);
        return preds != null ? preds : Collections.emptyList();
    }

    public List getUnexceptionalSuccsOf(Unit u)
    {
        List succs = (List)unitToUnexceptionalSuccs.get(u);
        return succs != null ? succs : Collections.emptyList();
    }

    public List getExceptionalPredsOf(Unit u)
    {
        List preds = (List)unitToExceptionalPreds.get(u);
        return preds != null ? preds : Collections.emptyList();
    }

    public List getExceptionalSuccsOf(Unit u)
    {
        List succs = (List)unitToExceptionalSuccs.get(u);
        return succs != null ? succs : Collections.emptyList();
    }

    public ThrowAnalysis getThrowAnalysis()
    {
        return throwAnalysis;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        Unit u;
        for(Iterator iterator = unitChain.iterator(); iterator.hasNext(); buf.append("  succs ").append(getSuccsOf(u)).append("\n\n"))
        {
            u = (Unit)iterator.next();
            buf.append("  preds: ").append(getPredsOf(u)).append('\n');
            buf.append("  unexceptional preds: ").append(getUnexceptionalPredsOf(u)).append('\n');
            buf.append("  exceptional preds: ").append(getExceptionalPredsOf(u)).append('\n');
            buf.append(u.toString()).append('\n');
            buf.append("  exception destinations: ").append(getExceptionDests(u)).append('\n');
            buf.append("  unexceptional succs: ").append(getUnexceptionalSuccsOf(u)).append('\n');
            buf.append("  exceptional succs: ").append(getExceptionalSuccsOf(u)).append('\n');
        }

        return buf.toString();
    }

    public volatile Collection getExceptionDests(Object obj)
    {
        return getExceptionDests((Unit)obj);
    }

    public volatile List getExceptionalSuccsOf(Object obj)
    {
        return getExceptionalSuccsOf((Unit)obj);
    }

    public volatile List getExceptionalPredsOf(Object obj)
    {
        return getExceptionalPredsOf((Unit)obj);
    }

    public volatile List getUnexceptionalSuccsOf(Object obj)
    {
        return getUnexceptionalSuccsOf((Unit)obj);
    }

    public volatile List getUnexceptionalPredsOf(Object obj)
    {
        return getUnexceptionalPredsOf((Unit)obj);
    }

    protected Map unitToUnexceptionalSuccs;
    protected Map unitToUnexceptionalPreds;
    protected Map unitToExceptionalSuccs;
    protected Map unitToExceptionalPreds;
    protected Map unitToExceptionDests;
    protected ThrowAnalysis throwAnalysis;
    static final boolean $assertionsDisabled = !soot/toolkits/graph/ExceptionalUnitGraph.desiredAssertionStatus();

}
