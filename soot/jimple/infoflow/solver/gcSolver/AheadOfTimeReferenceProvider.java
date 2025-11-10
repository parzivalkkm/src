// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AheadOfTimeReferenceProvider.java

package soot.jimple.infoflow.solver.gcSolver;

import java.util.*;
import soot.*;
import soot.jimple.infoflow.solver.fastSolver.FastSolverLinkedNode;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.util.*;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            AbstractReferenceProvider

public class AheadOfTimeReferenceProvider extends AbstractReferenceProvider
{

    public AheadOfTimeReferenceProvider(BiDiInterproceduralCFG icfg)
    {
        super(icfg);
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext();)
        {
            SootClass sc = (SootClass)iterator.next();
            Iterator iterator1 = sc.getMethods().iterator();
            while(iterator1.hasNext()) 
            {
                SootMethod sm = (SootMethod)iterator1.next();
                methodToCallees.putAll(sm, getTransitiveCallees(sm));
            }
        }

    }

    public Set getMethodReferences(SootMethod method, FastSolverLinkedNode context)
    {
        return methodToCallees.get(method);
    }

    private final MultiMap methodToCallees = new HashMultiMap();
}
