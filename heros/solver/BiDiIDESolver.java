// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BiDiIDESolver.java

package heros.solver;

import com.google.common.collect.Maps;
import heros.*;
import java.util.*;
import java.util.concurrent.*;
import org.slf4j.Logger;

// Referenced classes of package heros.solver:
//            CountingThreadPoolExecutor, IDESolver

public class BiDiIDESolver
{
    private class AugmentedTabulationProblem
        implements IDETabulationProblem
    {

        public FlowFunctions flowFunctions()
        {
            return new FlowFunctions() {

                public FlowFunction getNormalFlowFunction(final Object curr, final Object succ)
                {
                    return new FlowFunction() {

                        public Set computeTargets(AbstractionWithSourceStmt source)
                        {
                            return copyOverSourceStmts(source, originalFunctions.getNormalFlowFunction(curr, succ));
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((AbstractionWithSourceStmt)obj);
                        }

                        final Object val$curr;
                        final Object val$succ;
                        final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            curr = obj;
                            succ = obj1;
                            super();
                        }
                    }
;
                }

                public FlowFunction getCallFlowFunction(final Object callStmt, final Object destinationMethod)
                {
                    return new FlowFunction() {

                        public Set computeTargets(AbstractionWithSourceStmt source)
                        {
                            Set origTargets = originalFunctions.getCallFlowFunction(callStmt, destinationMethod).computeTargets(source.getAbstraction());
                            Set res = new HashSet();
                            Object d;
                            for(Iterator iterator = origTargets.iterator(); iterator.hasNext(); res.add(new AbstractionWithSourceStmt(d, null)))
                                d = iterator.next();

                            return res;
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((AbstractionWithSourceStmt)obj);
                        }

                        final Object val$callStmt;
                        final Object val$destinationMethod;
                        final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            callStmt = obj;
                            destinationMethod = obj1;
                            super();
                        }
                    }
;
                }

                public FlowFunction getReturnFlowFunction(final Object callSite, final Object calleeMethod, final Object exitStmt, final Object returnSite)
                {
                    return new FlowFunction() {

                        public Set computeTargets(AbstractionWithSourceStmt source)
                        {
                            return copyOverSourceStmts(source, originalFunctions.getReturnFlowFunction(callSite, calleeMethod, exitStmt, returnSite));
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((AbstractionWithSourceStmt)obj);
                        }

                        final Object val$callSite;
                        final Object val$calleeMethod;
                        final Object val$exitStmt;
                        final Object val$returnSite;
                        final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            callSite = obj;
                            calleeMethod = obj1;
                            exitStmt = obj2;
                            returnSite = obj3;
                            super();
                        }
                    }
;
                }

                public FlowFunction getCallToReturnFlowFunction(final Object callSite, final Object returnSite)
                {
                    return new FlowFunction() {

                        public Set computeTargets(AbstractionWithSourceStmt source)
                        {
                            return copyOverSourceStmts(source, originalFunctions.getCallToReturnFlowFunction(callSite, returnSite));
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((AbstractionWithSourceStmt)obj);
                        }

                        final Object val$callSite;
                        final Object val$returnSite;
                        final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            callSite = obj;
                            returnSite = obj1;
                            super();
                        }
                    }
;
                }

                private Set copyOverSourceStmts(AbstractionWithSourceStmt source, FlowFunction originalFunction)
                {
                    Object originalAbstraction = source.getAbstraction();
                    Set origTargets = originalFunction.computeTargets(originalAbstraction);
                    Set res = new HashSet();
                    Object d;
                    for(Iterator iterator = origTargets.iterator(); iterator.hasNext(); res.add(new AbstractionWithSourceStmt(d, source.getSourceStmt())))
                        d = iterator.next();

                    return res;
                }

                final AugmentedTabulationProblem this$1;


                
                {
                    this.this$1 = AugmentedTabulationProblem.this;
                    super();
                }
            }
;
        }

        public boolean followReturnsPastSeeds()
        {
            return _flddelegate.followReturnsPastSeeds();
        }

        public boolean autoAddZero()
        {
            return _flddelegate.autoAddZero();
        }

        public int numThreads()
        {
            return _flddelegate.numThreads();
        }

        public boolean computeValues()
        {
            return _flddelegate.computeValues();
        }

        public InterproceduralCFG interproceduralCFG()
        {
            return _flddelegate.interproceduralCFG();
        }

        public Map initialSeeds()
        {
            Map originalSeeds = _flddelegate.initialSeeds();
            Map res = new HashMap();
            Object stmt;
            Set resSet;
            for(Iterator iterator = originalSeeds.entrySet().iterator(); iterator.hasNext(); res.put(stmt, resSet))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                stmt = entry.getKey();
                Set seeds = (Set)entry.getValue();
                resSet = new HashSet();
                Object d;
                for(Iterator iterator1 = seeds.iterator(); iterator1.hasNext(); resSet.add(new AbstractionWithSourceStmt(d, stmt)))
                    d = iterator1.next();

            }

            return res;
        }

        public AbstractionWithSourceStmt zeroValue()
        {
            return ZERO;
        }

        public EdgeFunctions edgeFunctions()
        {
            return new EdgeFunctions() {

                public EdgeFunction getNormalEdgeFunction(Object curr, AbstractionWithSourceStmt currNode, Object succ, AbstractionWithSourceStmt succNode)
                {
                    return _flddelegate.edgeFunctions().getNormalEdgeFunction(curr, currNode.getAbstraction(), succ, succNode.getAbstraction());
                }

                public EdgeFunction getCallEdgeFunction(Object callStmt, AbstractionWithSourceStmt srcNode, Object destinationMethod, AbstractionWithSourceStmt destNode)
                {
                    return _flddelegate.edgeFunctions().getCallEdgeFunction(callStmt, srcNode.getAbstraction(), destinationMethod, destNode.getAbstraction());
                }

                public EdgeFunction getReturnEdgeFunction(Object callSite, Object calleeMethod, Object exitStmt, AbstractionWithSourceStmt exitNode, Object returnSite, AbstractionWithSourceStmt retNode)
                {
                    return _flddelegate.edgeFunctions().getReturnEdgeFunction(callSite, calleeMethod, exitStmt, exitNode.getAbstraction(), returnSite, retNode.getAbstraction());
                }

                public EdgeFunction getCallToReturnEdgeFunction(Object callSite, AbstractionWithSourceStmt callNode, Object returnSite, AbstractionWithSourceStmt returnSideNode)
                {
                    return _flddelegate.edgeFunctions().getCallToReturnEdgeFunction(callSite, callNode.getAbstraction(), returnSite, returnSideNode.getAbstraction());
                }

                public volatile EdgeFunction getCallToReturnEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3)
                {
                    return getCallToReturnEdgeFunction(obj, (AbstractionWithSourceStmt)obj1, obj2, (AbstractionWithSourceStmt)obj3);
                }

                public volatile EdgeFunction getReturnEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5)
                {
                    return getReturnEdgeFunction(obj, obj1, obj2, (AbstractionWithSourceStmt)obj3, obj4, (AbstractionWithSourceStmt)obj5);
                }

                public volatile EdgeFunction getCallEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3)
                {
                    return getCallEdgeFunction(obj, (AbstractionWithSourceStmt)obj1, obj2, (AbstractionWithSourceStmt)obj3);
                }

                public volatile EdgeFunction getNormalEdgeFunction(Object obj, Object obj1, Object obj2, Object obj3)
                {
                    return getNormalEdgeFunction(obj, (AbstractionWithSourceStmt)obj1, obj2, (AbstractionWithSourceStmt)obj3);
                }

                final AugmentedTabulationProblem this$1;

                
                {
                    this.this$1 = AugmentedTabulationProblem.this;
                    super();
                }
            }
;
        }

        public MeetLattice meetLattice()
        {
            return _flddelegate.meetLattice();
        }

        public EdgeFunction allTopFunction()
        {
            return _flddelegate.allTopFunction();
        }

        public boolean recordEdges()
        {
            return _flddelegate.recordEdges();
        }

        public volatile Object zeroValue()
        {
            return zeroValue();
        }

        private final IDETabulationProblem _flddelegate;
        private final AbstractionWithSourceStmt ZERO;
        private final FlowFunctions originalFunctions;
        final BiDiIDESolver this$0;



        public AugmentedTabulationProblem(IDETabulationProblem delegate)
        {
            this$0 = BiDiIDESolver.this;
            super();
            _flddelegate = delegate;
            originalFunctions = _flddelegate.flowFunctions();
            ZERO = new AbstractionWithSourceStmt(delegate.zeroValue(), null);
        }
    }

    public class AbstractionWithSourceStmt
    {

        public Object getAbstraction()
        {
            return abstraction;
        }

        public Object getSourceStmt()
        {
            return source;
        }

        public String toString()
        {
            if(source != null)
                return (new StringBuilder()).append("").append(abstraction).append("-@-").append(source).append("").toString();
            else
                return abstraction.toString();
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (abstraction != null ? abstraction.hashCode() : 0);
            result = 31 * result + (source != null ? source.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            AbstractionWithSourceStmt other = (AbstractionWithSourceStmt)obj;
            if(abstraction == null)
            {
                if(other.abstraction != null)
                    return false;
            } else
            if(!abstraction.equals(other.abstraction))
                return false;
            if(source == null)
            {
                if(other.source != null)
                    return false;
            } else
            if(!source.equals(other.source))
                return false;
            return true;
        }

        protected final Object abstraction;
        protected final Object source;
        final BiDiIDESolver this$0;

        private AbstractionWithSourceStmt(Object abstraction, Object source)
        {
            this.this$0 = BiDiIDESolver.this;
            super();
            this.abstraction = abstraction;
            this.source = source;
        }

    }

    protected class SingleDirectionSolver extends IDESolver
    {

        protected void propagateUnbalancedReturnFlow(Object retSiteC, AbstractionWithSourceStmt targetVal, EdgeFunction edgeFunction, Object relatedCallSite)
        {
            Object sourceStmt = targetVal.getSourceStmt();
            LeakKey leakKey = new LeakKey(sourceStmt, relatedCallSite);
            leakedSources.add(leakKey);
            if(otherSolver.hasLeaked(leakKey))
            {
                otherSolver.unpausePathEdgesForSource(leakKey);
                super.propagateUnbalancedReturnFlow(retSiteC, targetVal, edgeFunction, relatedCallSite);
            } else
            {
                Set newPausedEdges = Collections.newSetFromMap(Maps.newConcurrentMap());
                Set existingPausedEdges = (Set)pausedPathEdges.putIfAbsent(leakKey, newPausedEdges);
                if(existingPausedEdges == null)
                    existingPausedEdges = newPausedEdges;
                PausedEdge edge = new PausedEdge(retSiteC, targetVal, edgeFunction, relatedCallSite);
                existingPausedEdges.add(edge);
                if(otherSolver.hasLeaked(leakKey) && existingPausedEdges.remove(edge))
                    super.propagateUnbalancedReturnFlow(retSiteC, targetVal, edgeFunction, relatedCallSite);
                logger.debug(" ++ PAUSE {}: {}", debugName, edge);
            }
        }

        protected void propagate(AbstractionWithSourceStmt sourceVal, Object target, AbstractionWithSourceStmt targetVal, EdgeFunction f, Object relatedCallSite, boolean isUnbalancedReturn)
        {
            if(isUnbalancedReturn)
            {
                if(!$assertionsDisabled && sourceVal.getSourceStmt() != null)
                    throw new AssertionError("source value should have no statement attached");
                targetVal = new AbstractionWithSourceStmt(targetVal.getAbstraction(), relatedCallSite);
                super.propagate(sourceVal, target, targetVal, f, relatedCallSite, isUnbalancedReturn);
            } else
            {
                super.propagate(sourceVal, target, targetVal, f, relatedCallSite, isUnbalancedReturn);
            }
        }

        protected AbstractionWithSourceStmt restoreContextOnReturnedFact(Object callSite, AbstractionWithSourceStmt d4, AbstractionWithSourceStmt d5)
        {
            return new AbstractionWithSourceStmt(d5.getAbstraction(), d4.getSourceStmt());
        }

        private boolean hasLeaked(LeakKey leakKey)
        {
            return leakedSources.contains(leakKey);
        }

        private void unpausePathEdgesForSource(LeakKey leakKey)
        {
            Set pausedEdges = (Set)pausedPathEdges.get(leakKey);
            if(pausedEdges != null)
            {
                Iterator iterator = pausedEdges.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    PausedEdge edge = (PausedEdge)iterator.next();
                    if(pausedEdges.remove(edge))
                    {
                        if(DEBUG)
                            logger.debug("-- UNPAUSE {}: {}", debugName, edge);
                        super.propagateUnbalancedReturnFlow(edge.retSiteC, edge.targetVal, edge.edgeFunction, edge.relatedCallSite);
                    }
                } while(true);
            }
        }

        protected CountingThreadPoolExecutor getExecutor()
        {
            return sharedExecutor;
        }

        protected String getDebugName()
        {
            return debugName;
        }

        protected volatile void propagate(Object obj, Object obj1, Object obj2, EdgeFunction edgefunction, Object obj3, boolean flag)
        {
            propagate((AbstractionWithSourceStmt)obj, obj1, (AbstractionWithSourceStmt)obj2, edgefunction, obj3, flag);
        }

        protected volatile Object restoreContextOnReturnedFact(Object obj, Object obj1, Object obj2)
        {
            return restoreContextOnReturnedFact(obj, (AbstractionWithSourceStmt)obj1, (AbstractionWithSourceStmt)obj2);
        }

        protected volatile void propagateUnbalancedReturnFlow(Object obj, Object obj1, EdgeFunction edgefunction, Object obj2)
        {
            propagateUnbalancedReturnFlow(obj, (AbstractionWithSourceStmt)obj1, edgefunction, obj2);
        }

        private final String debugName;
        private SingleDirectionSolver otherSolver;
        private Set leakedSources;
        private ConcurrentMap pausedPathEdges;
        static final boolean $assertionsDisabled = !heros/solver/BiDiIDESolver.desiredAssertionStatus();
        final BiDiIDESolver this$0;



        public SingleDirectionSolver(IDETabulationProblem ifdsProblem, String debugName)
        {
            this.this$0 = BiDiIDESolver.this;
            super(ifdsProblem);
            leakedSources = Collections.newSetFromMap(Maps.newConcurrentMap());
            pausedPathEdges = Maps.newConcurrentMap();
            this.debugName = debugName;
        }
    }

    private static class LeakKey
    {

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (relatedCallSite != null ? relatedCallSite.hashCode() : 0);
            result = 31 * result + (sourceStmt != null ? sourceStmt.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(!(obj instanceof LeakKey))
                return false;
            LeakKey other = (LeakKey)obj;
            if(relatedCallSite == null)
            {
                if(other.relatedCallSite != null)
                    return false;
            } else
            if(!relatedCallSite.equals(other.relatedCallSite))
                return false;
            if(sourceStmt == null)
            {
                if(other.sourceStmt != null)
                    return false;
            } else
            if(!sourceStmt.equals(other.sourceStmt))
                return false;
            return true;
        }

        private Object sourceStmt;
        private Object relatedCallSite;

        public LeakKey(Object sourceStmt, Object relatedCallSite)
        {
            this.sourceStmt = sourceStmt;
            this.relatedCallSite = relatedCallSite;
        }
    }

    private class PausedEdge
    {

        private Object retSiteC;
        private AbstractionWithSourceStmt targetVal;
        private EdgeFunction edgeFunction;
        private Object relatedCallSite;
        final BiDiIDESolver this$0;





        public PausedEdge(Object retSiteC, AbstractionWithSourceStmt targetVal, EdgeFunction edgeFunction, Object relatedCallSite)
        {
            this$0 = BiDiIDESolver.this;
            super();
            this.retSiteC = retSiteC;
            this.targetVal = targetVal;
            this.edgeFunction = edgeFunction;
            this.relatedCallSite = relatedCallSite;
        }
    }


    public BiDiIDESolver(IDETabulationProblem forwardProblem, IDETabulationProblem backwardProblem)
    {
        if(!forwardProblem.followReturnsPastSeeds() || !backwardProblem.followReturnsPastSeeds())
        {
            throw new IllegalArgumentException("This solver is only meant for bottom-up problems, so followReturnsPastSeeds() should return true.");
        } else
        {
            this.forwardProblem = new AugmentedTabulationProblem(forwardProblem);
            this.backwardProblem = new AugmentedTabulationProblem(backwardProblem);
            sharedExecutor = new CountingThreadPoolExecutor(Math.max(1, forwardProblem.numThreads()), 0x7fffffff, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            return;
        }
    }

    public void solve()
    {
        fwSolver = createSingleDirectionSolver(forwardProblem, "FW");
        bwSolver = createSingleDirectionSolver(backwardProblem, "BW");
        fwSolver.otherSolver = bwSolver;
        bwSolver.otherSolver = fwSolver;
        bwSolver.submitInitialSeeds();
        fwSolver.solve();
    }

    protected SingleDirectionSolver createSingleDirectionSolver(IDETabulationProblem problem, String debugName)
    {
        return new SingleDirectionSolver(problem, debugName);
    }

    private final IDETabulationProblem forwardProblem;
    private final IDETabulationProblem backwardProblem;
    private final CountingThreadPoolExecutor sharedExecutor;
    protected SingleDirectionSolver fwSolver;
    protected SingleDirectionSolver bwSolver;

}
