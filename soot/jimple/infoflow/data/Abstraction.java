// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Abstraction.java

package soot.jimple.infoflow.data;

import gnu.trove.set.hash.TCustomHashSet;
import gnu.trove.strategy.HashingStrategy;
import java.util.*;
import soot.SootMethod;
import soot.Unit;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.collect.AtomicBitSet;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.solver.fastSolver.FastSolverLinkedNode;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.data:
//            SourceContext, AccessPath

public class Abstraction
    implements Cloneable, FastSolverLinkedNode
{
    public static class NeighborHashingStrategy
        implements HashingStrategy
    {

        public int computeHashCode(Abstraction abs)
        {
            if(abs.neighborHashCode != 0)
            {
                return abs.neighborHashCode;
            } else
            {
                int prime = 31;
                int result = 1;
                result = 31 * result + abs.hashCode();
                result = 31 * result + (abs.accessPath != null ? abs.accessPath.hashCode() : 0);
                result = 31 * result + (abs.predecessor != null ? abs.predecessor.hashCode() : 0);
                result = 31 * result + (abs.currentStmt != null ? abs.currentStmt.hashCode() : 0);
                result = 31 * result + (abs.sourceContext != null ? abs.sourceContext.hashCode() : 0);
                result = 31 * result + (abs.activationUnit != null ? abs.activationUnit.hashCode() : 0);
                result = 31 * result + (abs.postdominators != null ? abs.postdominators.hashCode() : 0);
                abs.neighborHashCode = result;
                return result;
            }
        }

        public boolean equals(Abstraction abs1, Abstraction abs2)
        {
            if(abs1 == abs2)
                return true;
            if(abs1 == null || abs2 == null || abs1.getClass() != abs2.getClass())
                return false;
            int hashCode1 = abs1.neighborHashCode;
            int hashCode2 = abs2.neighborHashCode;
            if(hashCode1 != 0 && hashCode2 != 0 && hashCode1 != hashCode2)
                return false;
            if(abs1.accessPath == null)
            {
                if(abs2.accessPath != null)
                    return false;
            } else
            if(!abs1.accessPath.equals(abs2.accessPath))
                return false;
            if(abs1.predecessor == null)
            {
                if(abs2.predecessor != null)
                    return false;
            } else
            if(!abs1.predecessor.equals(abs2.predecessor))
                return false;
            if(abs1.currentStmt == null)
            {
                if(abs2.currentStmt != null)
                    return false;
            } else
            if(!abs1.currentStmt.equals(abs2.currentStmt))
                return false;
            return abs1.localEquals(abs2);
        }

        public volatile boolean equals(Object obj, Object obj1)
        {
            return equals((Abstraction)obj, (Abstraction)obj1);
        }

        public volatile int computeHashCode(Object obj)
        {
            return computeHashCode((Abstraction)obj);
        }

        private static final long serialVersionUID = 0x431ec3ee5d8979fdL;
        private static final NeighborHashingStrategy INSTANCE = new NeighborHashingStrategy();



        public NeighborHashingStrategy()
        {
        }
    }


    public Abstraction(ISourceSinkDefinition definition, AccessPath sourceVal, Stmt sourceStmt, Object userData, boolean exceptionThrown, boolean isImplicit)
    {
        this(sourceVal, new SourceContext(definition, sourceVal, sourceStmt, userData), exceptionThrown, isImplicit);
    }

    Abstraction(AccessPath apToTaint, SourceContext sourceContext, boolean exceptionThrown, boolean isImplicit)
    {
        predecessor = null;
        neighbors = null;
        currentStmt = null;
        correspondingCallSite = null;
        this.sourceContext = null;
        activationUnit = null;
        this.exceptionThrown = false;
        hashCode = 0;
        neighborHashCode = 0;
        postdominators = null;
        this.isImplicit = false;
        dependsOnCutAP = false;
        pathFlags = null;
        propagationPathLength = 0;
        this.sourceContext = sourceContext;
        accessPath = apToTaint;
        activationUnit = null;
        this.exceptionThrown = exceptionThrown;
        neighbors = null;
        this.isImplicit = isImplicit;
        currentStmt = sourceContext != null ? sourceContext.getStmt() : null;
    }

    protected Abstraction(AccessPath p, Abstraction original)
    {
        predecessor = null;
        neighbors = null;
        currentStmt = null;
        correspondingCallSite = null;
        sourceContext = null;
        activationUnit = null;
        exceptionThrown = false;
        hashCode = 0;
        neighborHashCode = 0;
        postdominators = null;
        isImplicit = false;
        dependsOnCutAP = false;
        pathFlags = null;
        propagationPathLength = 0;
        if(original == null)
        {
            sourceContext = null;
            exceptionThrown = false;
            activationUnit = null;
            isImplicit = false;
        } else
        {
            sourceContext = original.sourceContext;
            exceptionThrown = original.exceptionThrown;
            activationUnit = original.activationUnit;
            if(!$assertionsDisabled && activationUnit != null && !flowSensitiveAliasing)
                throw new AssertionError();
            postdominators = original.postdominators != null ? ((List) (new ArrayList(original.postdominators))) : null;
            dependsOnCutAP = original.dependsOnCutAP;
            isImplicit = original.isImplicit;
        }
        accessPath = p;
        neighbors = null;
        currentStmt = null;
    }

    public static void initialize(InfoflowConfiguration config)
    {
        flowSensitiveAliasing = config.getFlowSensitiveAliasing();
    }

    public Abstraction deriveInactiveAbstraction(Stmt activationUnit)
    {
        if(!flowSensitiveAliasing)
            if(!$assertionsDisabled && !isAbstractionActive())
                throw new AssertionError();
            else
                return this;
        if(!isAbstractionActive())
            return this;
        Abstraction a = deriveNewAbstractionMutable(accessPath, null);
        if(a == null)
        {
            return null;
        } else
        {
            a.postdominators = null;
            a.activationUnit = activationUnit;
            a.dependsOnCutAP |= a.getAccessPath().isCutOffApproximation();
            return a;
        }
    }

    public Abstraction deriveNewAbstraction(AccessPath p, Stmt currentStmt)
    {
        return deriveNewAbstraction(p, currentStmt, isImplicit);
    }

    public Abstraction deriveNewAbstraction(AccessPath p, Stmt currentStmt, boolean isImplicit)
    {
        if(accessPath.equals(p) && this.currentStmt == currentStmt && this.isImplicit == isImplicit)
            return this;
        Abstraction abs = deriveNewAbstractionMutable(p, currentStmt);
        if(abs == null)
        {
            return null;
        } else
        {
            abs.isImplicit = isImplicit;
            return abs;
        }
    }

    protected Abstraction deriveNewAbstractionMutable(AccessPath p, Stmt currentStmt)
    {
        if(p == null)
            return null;
        Abstraction abs;
        if(accessPath.equals(p) && this.currentStmt == currentStmt)
        {
            abs = clone();
            abs.currentStmt = currentStmt;
            return abs;
        }
        abs = new Abstraction(p, this);
        abs.predecessor = this;
        abs.currentStmt = currentStmt;
        abs.propagationPathLength = propagationPathLength + 1;
        if(!abs.getAccessPath().isEmpty())
            abs.postdominators = null;
        if(!abs.isAbstractionActive())
            abs.dependsOnCutAP = abs.dependsOnCutAP || p.isCutOffApproximation();
        abs.sourceContext = null;
        return abs;
    }

    public Abstraction deriveNewAbstractionOnThrow(Stmt throwStmt)
    {
        Abstraction abs = clone();
        abs.currentStmt = throwStmt;
        abs.sourceContext = null;
        abs.exceptionThrown = true;
        return abs;
    }

    public Abstraction deriveNewAbstractionOnCatch(AccessPath ap)
    {
        if(!$assertionsDisabled && !exceptionThrown)
            throw new AssertionError();
        Abstraction abs = deriveNewAbstractionMutable(ap, null);
        if(abs == null)
        {
            return null;
        } else
        {
            abs.exceptionThrown = false;
            return abs;
        }
    }

    public boolean isAbstractionActive()
    {
        return activationUnit == null;
    }

    public boolean isImplicit()
    {
        return isImplicit;
    }

    public String toString()
    {
        return (new StringBuilder()).append(isAbstractionActive() ? "" : "_").append(accessPath.toString()).append(" | ").append(activationUnit != null ? activationUnit.toString() : "").append(">>").toString();
    }

    public AccessPath getAccessPath()
    {
        return accessPath;
    }

    public Unit getActivationUnit()
    {
        return activationUnit;
    }

    public Abstraction getActiveCopy()
    {
        if(isAbstractionActive())
        {
            return this;
        } else
        {
            Abstraction a = clone();
            a.sourceContext = null;
            a.activationUnit = null;
            return a;
        }
    }

    public boolean getExceptionThrown()
    {
        return exceptionThrown;
    }

    public Abstraction deriveConditionalAbstractionEnter(soot.jimple.infoflow.solver.cfg.IInfoflowCFG.UnitContainer postdom, Stmt conditionalUnit)
    {
        if(!$assertionsDisabled && !isAbstractionActive())
            throw new AssertionError();
        if(postdominators != null && postdominators.contains(postdom))
            return this;
        Abstraction abs = deriveNewAbstractionMutable(AccessPath.getEmptyAccessPath(), conditionalUnit);
        if(abs == null)
            return null;
        if(abs.postdominators == null)
            abs.postdominators = Collections.singletonList(postdom);
        else
            abs.postdominators.add(0, postdom);
        return abs;
    }

    public Abstraction deriveConditionalAbstractionCall(Unit conditionalCallSite)
    {
        if(!$assertionsDisabled && !isAbstractionActive())
            throw new AssertionError();
        if(!$assertionsDisabled && conditionalCallSite == null)
            throw new AssertionError();
        Abstraction abs = deriveNewAbstractionMutable(AccessPath.getEmptyAccessPath(), (Stmt)conditionalCallSite);
        if(abs == null)
        {
            return null;
        } else
        {
            abs.postdominators = null;
            return abs;
        }
    }

    public Abstraction dropTopPostdominator()
    {
        if(postdominators == null || postdominators.isEmpty())
        {
            return this;
        } else
        {
            Abstraction abs = clone();
            abs.sourceContext = null;
            abs.postdominators.remove(0);
            return abs;
        }
    }

    public soot.jimple.infoflow.solver.cfg.IInfoflowCFG.UnitContainer getTopPostdominator()
    {
        if(postdominators == null || postdominators.isEmpty())
            return null;
        else
            return (soot.jimple.infoflow.solver.cfg.IInfoflowCFG.UnitContainer)postdominators.get(0);
    }

    public boolean isTopPostdominator(Unit u)
    {
        soot.jimple.infoflow.solver.cfg.IInfoflowCFG.UnitContainer uc = getTopPostdominator();
        if(uc == null)
            return false;
        else
            return uc.getUnit() == u;
    }

    public boolean isTopPostdominator(SootMethod sm)
    {
        soot.jimple.infoflow.solver.cfg.IInfoflowCFG.UnitContainer uc = getTopPostdominator();
        if(uc == null)
            return false;
        else
            return uc.getMethod() == sm;
    }

    public Abstraction clone()
    {
        Abstraction abs = new Abstraction(accessPath, this);
        abs.predecessor = this;
        abs.neighbors = null;
        abs.currentStmt = null;
        abs.correspondingCallSite = null;
        abs.propagationPathLength = propagationPathLength + 1;
        if(!$assertionsDisabled && !abs.equals(this))
            throw new AssertionError();
        else
            return abs;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        Abstraction other = (Abstraction)obj;
        if(hashCode != 0 && other.hashCode != 0 && hashCode != other.hashCode)
            return false;
        if(accessPath == null)
        {
            if(other.accessPath != null)
                return false;
        } else
        if(!accessPath.equals(other.accessPath))
            return false;
        return localEquals(other);
    }

    private boolean localEquals(Abstraction other)
    {
        if(sourceContext == null)
        {
            if(other.sourceContext != null)
                return false;
        } else
        if(!sourceContext.equals(other.sourceContext))
            return false;
        if(activationUnit == null)
        {
            if(other.activationUnit != null)
                return false;
        } else
        if(!activationUnit.equals(other.activationUnit))
            return false;
        if(exceptionThrown != other.exceptionThrown)
            return false;
        if(postdominators == null)
        {
            if(other.postdominators != null)
                return false;
        } else
        if(!postdominators.equals(other.postdominators))
            return false;
        if(dependsOnCutAP != other.dependsOnCutAP)
            return false;
        return isImplicit == other.isImplicit;
    }

    public int hashCode()
    {
        if(hashCode != 0)
        {
            return hashCode;
        } else
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (sourceContext != null ? sourceContext.hashCode() : 0);
            result = 31 * result + (accessPath != null ? accessPath.hashCode() : 0);
            result = 31 * result + (activationUnit != null ? activationUnit.hashCode() : 0);
            result = 31 * result + (exceptionThrown ? 1231 : '\u04D5');
            result = 31 * result + (postdominators != null ? postdominators.hashCode() : 0);
            result = 31 * result + (dependsOnCutAP ? 1231 : '\u04D5');
            result = 31 * result + (isImplicit ? 1231 : '\u04D5');
            hashCode = result;
            return hashCode;
        }
    }

    public boolean entails(Abstraction other)
    {
        if(accessPath == null)
        {
            if(other.accessPath != null)
                return false;
        } else
        if(!accessPath.entails(other.accessPath))
            return false;
        return localEquals(other);
    }

    public SourceContext getSourceContext()
    {
        return sourceContext;
    }

    public boolean dependsOnCutAP()
    {
        return dependsOnCutAP;
    }

    public Abstraction getPredecessor()
    {
        return predecessor;
    }

    public Set getNeighbors()
    {
        return neighbors;
    }

    public Stmt getCurrentStmt()
    {
        return currentStmt;
    }

    public boolean addNeighbor(Abstraction originalAbstraction)
    {
        if(originalAbstraction == this)
            return false;
        if(predecessor == originalAbstraction.predecessor && currentStmt == originalAbstraction.currentStmt && predecessor == originalAbstraction.predecessor)
            return false;
        Abstraction abstraction = this;
        JVM INSTR monitorenter ;
        if(neighbors != null) goto _L2; else goto _L1
_L1:
        neighbors = new TCustomHashSet(NeighborHashingStrategy.INSTANCE);
          goto _L3
_L2:
        if(!InfoflowConfiguration.getMergeNeighbors()) goto _L3; else goto _L4
_L4:
        Iterator iterator = neighbors.iterator();
_L6:
        Abstraction nb;
        if(iterator.hasNext())
        {
            nb = (Abstraction)iterator.next();
            if(nb != originalAbstraction)
                continue; /* Loop/switch isn't completed */
            return false;
        }
          goto _L3
        if(originalAbstraction.predecessor != nb.predecessor || originalAbstraction.currentStmt != nb.currentStmt || originalAbstraction.correspondingCallSite != nb.correspondingCallSite) goto _L6; else goto _L5
_L5:
        false;
        abstraction;
        JVM INSTR monitorexit ;
        return;
_L3:
        neighbors.add(originalAbstraction);
        abstraction;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    public void setCorrespondingCallSite(Stmt callSite)
    {
        correspondingCallSite = callSite;
    }

    public Stmt getCorrespondingCallSite()
    {
        return correspondingCallSite;
    }

    public static Abstraction getZeroAbstraction(boolean flowSensitiveAliasing)
    {
        Abstraction zeroValue = new Abstraction(AccessPath.getZeroAccessPath(), null, false, false);
        flowSensitiveAliasing = flowSensitiveAliasing;
        return zeroValue;
    }

    public void setPredecessor(Abstraction predecessor)
    {
        this.predecessor = predecessor;
        if(!$assertionsDisabled && this.predecessor == this)
        {
            throw new AssertionError();
        } else
        {
            neighborHashCode = 0;
            return;
        }
    }

    public void setSourceContext(SourceContext sourceContext)
    {
        this.sourceContext = sourceContext;
        hashCode = 0;
        neighborHashCode = 0;
    }

    public boolean registerPathFlag(int id, int maxSize)
    {
        if(pathFlags == null || pathFlags.size() < maxSize)
            synchronized(this)
            {
                if(pathFlags == null)
                {
                    AtomicBitSet pf = new AtomicBitSet(maxSize);
                    pathFlags = pf;
                } else
                if(pathFlags.size() < maxSize)
                {
                    AtomicBitSet pf = new AtomicBitSet(maxSize);
                    for(int i = 0; i < pathFlags.size(); i++)
                        if(pathFlags.get(i))
                            pf.set(i);

                    pathFlags = pf;
                }
            }
        return pathFlags.set(id);
    }

    public Abstraction injectSourceContext(SourceContext sourceContext)
    {
        if(this.sourceContext != null && this.sourceContext.equals(sourceContext))
        {
            return this;
        } else
        {
            Abstraction abs = clone();
            abs.predecessor = null;
            abs.neighbors = null;
            abs.sourceContext = sourceContext;
            abs.currentStmt = currentStmt;
            return abs;
        }
    }

    void setAccessPath(AccessPath accessPath)
    {
        this.accessPath = accessPath;
        hashCode = 0;
        neighborHashCode = 0;
    }

    void setCurrentStmt(Stmt currentStmt)
    {
        this.currentStmt = currentStmt;
    }

    public int getNeighborCount()
    {
        return neighbors != null ? neighbors.size() : 0;
    }

    public int getPathLength()
    {
        return propagationPathLength;
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object getActiveCopy()
    {
        return getActiveCopy();
    }

    public volatile Object getPredecessor()
    {
        return getPredecessor();
    }

    public volatile void setPredecessor(Object obj)
    {
        setPredecessor((Abstraction)obj);
    }

    public volatile boolean addNeighbor(Object obj)
    {
        return addNeighbor((Abstraction)obj);
    }

    protected static boolean flowSensitiveAliasing = true;
    protected AccessPath accessPath;
    protected Abstraction predecessor;
    protected volatile Set neighbors;
    protected Stmt currentStmt;
    protected Stmt correspondingCallSite;
    protected SourceContext sourceContext;
    protected Unit activationUnit;
    protected boolean exceptionThrown;
    protected int hashCode;
    protected int neighborHashCode;
    protected List postdominators;
    protected boolean isImplicit;
    protected boolean dependsOnCutAP;
    protected AtomicBitSet pathFlags;
    protected int propagationPathLength;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/Abstraction.desiredAssertionStatus();


}
