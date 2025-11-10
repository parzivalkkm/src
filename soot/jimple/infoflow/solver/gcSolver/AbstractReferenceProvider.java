// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractReferenceProvider.java

package soot.jimple.infoflow.solver.gcSolver;

import java.util.*;
import soot.SootMethod;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            IGCReferenceProvider

public abstract class AbstractReferenceProvider
    implements IGCReferenceProvider
{

    public AbstractReferenceProvider(BiDiInterproceduralCFG icfg)
    {
        this.icfg = icfg;
    }

    protected Set getTransitiveCallees(SootMethod method)
    {
        Set callees = new HashSet();
        List workList = new ArrayList();
        workList.add(method);
        while(!workList.isEmpty()) 
        {
            SootMethod sm = (SootMethod)workList.remove(0);
            if(sm.isConcrete() && sm.hasActiveBody())
            {
                Iterator iterator = icfg.getCallsFromWithin(sm).iterator();
                while(iterator.hasNext()) 
                {
                    Object callSite = iterator.next();
                    Iterator iterator1 = icfg.getCalleesOfCallAt(callSite).iterator();
                    while(iterator1.hasNext()) 
                    {
                        SootMethod callee = (SootMethod)iterator1.next();
                        if(callees.add(callee))
                            workList.add(callee);
                    }
                }
            }
        }
        return callees;
    }

    protected final BiDiInterproceduralCFG icfg;
}
