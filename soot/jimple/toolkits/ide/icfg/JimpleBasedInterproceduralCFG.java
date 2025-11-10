// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleBasedInterproceduralCFG.java

package soot.jimple.toolkits.ide.icfg;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.*;

// Referenced classes of package soot.jimple.toolkits.ide.icfg:
//            AbstractJimpleBasedICFG

public class JimpleBasedInterproceduralCFG extends AbstractJimpleBasedICFG
{
    public class EdgeFilter extends Filter
    {

        final JimpleBasedInterproceduralCFG this$0;

        protected EdgeFilter()
        {
            this.this$0 = JimpleBasedInterproceduralCFG.this;
            super(new EdgePredicate() {

                public boolean want(Edge e)
                {
                    return e.kind().isExplicit() || e.kind().isFake() || e.kind().isClinit() || this$0.includeReflectiveCalls && e.kind().isReflection();
                }

                final JimpleBasedInterproceduralCFG val$this$0;

                
                {
                    this$0 = jimplebasedinterproceduralcfg;
                    super();
                }
            }
);
        }
    }


    public JimpleBasedInterproceduralCFG()
    {
        this(true);
    }

    public JimpleBasedInterproceduralCFG(boolean enableExceptions)
    {
        this(enableExceptions, false);
    }

    public JimpleBasedInterproceduralCFG(boolean enableExceptions, boolean includeReflectiveCalls)
    {
        super(enableExceptions);
        this.includeReflectiveCalls = false;
        includePhantomCallees = false;
        fallbackToImmediateCallees = false;
        unitToCallees = IDESolver.DEFAULT_CACHE_BUILDER.build(loaderUnitToCallees);
        methodToCallers = IDESolver.DEFAULT_CACHE_BUILDER.build(loaderMethodToCallers);
        this.includeReflectiveCalls = includeReflectiveCalls;
        cg = Scene.v().getCallGraph();
        initializeUnitToOwner();
    }

    protected void initializeUnitToOwner()
    {
        SootMethod m;
        for(Iterator iter = Scene.v().getReachableMethods().listener(); iter.hasNext(); initializeUnitToOwner(m))
            m = ((MethodOrMethodContext)iter.next()).method();

    }

    public Collection getCalleesOfCallAt(Unit u)
    {
        return (Collection)unitToCallees.getUnchecked(u);
    }

    public Collection getCallersOf(SootMethod m)
    {
        return (Collection)methodToCallers.getUnchecked(m);
    }

    public void setIncludePhantomCallees(boolean includePhantomCallees)
    {
        this.includePhantomCallees = includePhantomCallees;
    }

    public void setFallbackToImmediateCallees(boolean fallbackToImmediateCallees)
    {
        this.fallbackToImmediateCallees = fallbackToImmediateCallees;
    }

    public volatile Collection getCallersOf(Object obj)
    {
        return getCallersOf((SootMethod)obj);
    }

    public volatile Collection getCalleesOfCallAt(Object obj)
    {
        return getCalleesOfCallAt((Unit)obj);
    }

    protected static final Logger logger = LoggerFactory.getLogger(heros/solver/IDESolver);
    protected boolean includeReflectiveCalls;
    protected boolean includePhantomCallees;
    protected boolean fallbackToImmediateCallees;
    protected final CallGraph cg;
    protected CacheLoader loaderUnitToCallees = new CacheLoader() {

        public Collection load(Unit u)
            throws Exception
        {
            ArrayList res = null;
            Iterator edgeIter = (new EdgeFilter()).wrap(cg.edgesOutOf(u));
            do
            {
                if(!edgeIter.hasNext())
                    break;
                Edge edge = (Edge)edgeIter.next();
                SootMethod m = edge.getTgt().method();
                if(includePhantomCallees || m.hasActiveBody())
                {
                    if(res == null)
                        res = new ArrayList();
                    res.add(m);
                } else
                if(IDESolver.DEBUG)
                    JimpleBasedInterproceduralCFG.logger.error(String.format("Method %s is referenced but has no body!", new Object[] {
                        m.getSignature(), new Exception()
                    }));
            } while(true);
            if(res != null)
            {
                res.trimToSize();
                return res;
            }
            if(fallbackToImmediateCallees && (u instanceof Stmt))
            {
                Stmt s = (Stmt)u;
                if(s.containsInvokeExpr())
                {
                    SootMethod immediate = s.getInvokeExpr().getMethod();
                    if(includePhantomCallees || immediate.hasActiveBody())
                        return Collections.singleton(immediate);
                }
            }
            return Collections.emptySet();
        }

        public volatile Object load(Object obj)
            throws Exception
        {
            return load((Unit)obj);
        }

        final JimpleBasedInterproceduralCFG this$0;

            
            {
                this.this$0 = JimpleBasedInterproceduralCFG.this;
                super();
            }
    }
;
    protected final LoadingCache unitToCallees;
    protected CacheLoader loaderMethodToCallers = new CacheLoader() {

        public Collection load(SootMethod m)
            throws Exception
        {
            ArrayList res = new ArrayList();
            Edge edge;
            for(Iterator edgeIter = (new EdgeFilter()).wrap(cg.edgesInto(m)); edgeIter.hasNext(); res.add(edge.srcUnit()))
                edge = (Edge)edgeIter.next();

            res.trimToSize();
            return res;
        }

        public volatile Object load(Object obj)
            throws Exception
        {
            return load((SootMethod)obj);
        }

        final JimpleBasedInterproceduralCFG this$0;

            
            {
                this.this$0 = JimpleBasedInterproceduralCFG.this;
                super();
            }
    }
;
    protected final LoadingCache methodToCallers;

}
