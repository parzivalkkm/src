// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnDemandReferenceProvider.java

package soot.jimple.infoflow.solver.gcSolver;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.Set;
import soot.SootMethod;
import soot.jimple.infoflow.solver.fastSolver.FastSolverLinkedNode;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            AbstractReferenceProvider

public class OnDemandReferenceProvider extends AbstractReferenceProvider
{

    public OnDemandReferenceProvider(BiDiInterproceduralCFG icfg)
    {
        super(icfg);
        methodToReferences = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Set load(SootMethod key)
                throws Exception
            {
                return getTransitiveCallees(key);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final OnDemandReferenceProvider this$0;

            
            {
                this.this$0 = OnDemandReferenceProvider.this;
                super();
            }
        }
);
    }

    public Set getMethodReferences(SootMethod method, FastSolverLinkedNode context)
    {
        return (Set)methodToReferences.getUnchecked(method);
    }

    protected final LoadingCache methodToReferences;
}
