// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.Collection;
import java.util.Collections;
import soot.SootMethod;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.aliasing.IAliasingStrategy;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class StaticPropagationRule extends AbstractTaintPropagationRule
{

    public StaticPropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt stmt1, ByReferenceBoolean byreferenceboolean, ByReferenceBoolean byreferenceboolean1)
    {
        return null;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod dest, ByReferenceBoolean killAll)
    {
        soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode staticFieldMode = getManager().getConfig().getStaticFieldTrackingMode();
        if(staticFieldMode == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && (dest.isStaticInitializer() || source.getAccessPath().isStaticFieldRef()))
        {
            killAll.value = true;
            return null;
        }
        AccessPath ap = source.getAccessPath();
        if(ap.isStaticFieldRef())
        {
            boolean isLazyAnalysis = false;
            Aliasing aliasing = getAliasing();
            if(aliasing != null)
            {
                IAliasingStrategy strategy = aliasing.getAliasingStrategy();
                isLazyAnalysis = strategy != null && strategy.isLazyAnalysis();
            }
            if(isLazyAnalysis || manager.getICFG().isStaticFieldRead(dest, ap.getFirstField()))
            {
                Abstraction newAbs = source.deriveNewAbstraction(ap, stmt);
                if(newAbs != null)
                    return Collections.singleton(newAbs);
            }
        }
        return null;
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(getManager().getConfig().getStaticFieldTrackingMode() == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && source.getAccessPath().isStaticFieldRef())
        {
            killAll.value = true;
            return null;
        } else
        {
            return null;
        }
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt retSite, Stmt callSite, ByReferenceBoolean killAll)
    {
        if(!source.getAccessPath().isStaticFieldRef())
            return null;
        if(getManager().getConfig().getStaticFieldTrackingMode() == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && source.getAccessPath().isStaticFieldRef())
        {
            killAll.value = true;
            return null;
        } else
        {
            return Collections.singleton(source.deriveNewAbstraction(source.getAccessPath(), stmt));
        }
    }
}
