// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SkipSystemClassRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class SkipSystemClassRule extends AbstractTaintPropagationRule
{

    public SkipSystemClassRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt stmt1, ByReferenceBoolean byreferenceboolean, ByReferenceBoolean byreferenceboolean1)
    {
        return null;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod dest, ByReferenceBoolean killAll)
    {
        if(isSystemClassDest(dest))
            killAll.value = true;
        return null;
    }

    private boolean isSystemClassDest(SootMethod dest)
    {
        return dest == objectCons || dest == objectClinit || dest == objectGetClass || dest == threadCons;
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        Collection callees = getManager().getICFG().getCalleesOfCallAt(stmt);
        if(callees.isEmpty())
            return null;
        for(Iterator iterator = getManager().getICFG().getCalleesOfCallAt(stmt).iterator(); iterator.hasNext();)
        {
            SootMethod callee = (SootMethod)iterator.next();
            if(!isSystemClassDest(callee))
                return null;
        }

        return Collections.singleton(source);
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt stmt1, Stmt stmt2, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }

    private final SootMethod objectCons = Scene.v().getObjectType().getSootClass().getMethodUnsafe("void <init>()");
    private final SootMethod objectClinit = Scene.v().getObjectType().getSootClass().getMethodUnsafe("void <clinit>()");
    private final SootMethod objectGetClass = Scene.v().getObjectType().getSootClass().getMethodUnsafe("java.lang.Class getClass()");
    private final SootMethod threadCons = Scene.v().grabMethod("<java.lang.Thread: void <init>()>");
}
