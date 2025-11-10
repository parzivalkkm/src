// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrapperPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.*;
import soot.RefType;
import soot.SootMethod;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.sourcesSinks.manager.SourceInfo;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.ByReferenceBoolean;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class WrapperPropagationRule extends AbstractTaintPropagationRule
{

    public WrapperPropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt stmt1, ByReferenceBoolean byreferenceboolean, ByReferenceBoolean byreferenceboolean1)
    {
        return null;
    }

    private Set computeWrapperTaints(Abstraction d1, Stmt iStmt, Abstraction source)
    {
        if(source == getZeroValue())
            return null;
        if(getManager().getTaintWrapper() == null)
            return null;
        Aliasing aliasing = getAliasing();
        if(aliasing != null && !source.getAccessPath().isStaticFieldRef() && !source.getAccessPath().isEmpty())
        {
            boolean found = false;
            if(iStmt.getInvokeExpr() instanceof InstanceInvokeExpr)
            {
                InstanceInvokeExpr iiExpr = (InstanceInvokeExpr)iStmt.getInvokeExpr();
                found = aliasing.mayAlias(iiExpr.getBase(), source.getAccessPath().getPlainValue());
            }
            if(!found)
            {
                int paramIdx = 0;
                do
                {
                    if(paramIdx >= iStmt.getInvokeExpr().getArgCount())
                        break;
                    if(aliasing.mayAlias(source.getAccessPath().getPlainValue(), iStmt.getInvokeExpr().getArg(paramIdx)))
                    {
                        found = true;
                        break;
                    }
                    paramIdx++;
                } while(true);
            }
            if(!found)
                return null;
        }
        if(!getManager().getConfig().getInspectSources())
        {
            SourceInfo sourceInfo = getManager().getSourceSinkManager() == null ? null : getManager().getSourceSinkManager().getSourceInfo(iStmt, getManager());
            if(sourceInfo != null)
                return null;
        }
        Set res = getManager().getTaintWrapper().getTaintsForMethod(iStmt, d1, source);
        if(res != null)
        {
            Set resWithAliases = new HashSet(res);
            Iterator iterator = res.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Abstraction abs = (Abstraction)iterator.next();
                if(!abs.equals(source))
                    checkAndPropagateAlias(d1, iStmt, resWithAliases, abs);
            } while(true);
            res = resWithAliases;
        }
        return res;
    }

    protected void checkAndPropagateAlias(Abstraction d1, Stmt iStmt, Set resWithAliases, Abstraction abs)
    {
        AccessPath val = abs.getAccessPath();
        boolean isBasicString = TypeUtils.isStringType(val.getBaseType()) && !val.getCanHaveImmutableAliases() && !getAliasing().isStringConstructorCall(iStmt);
        boolean taintsObjectValue = (val.getBaseType() instanceof RefType) && (abs.getAccessPath().getBaseType() instanceof RefType) && !isBasicString;
        boolean taintsStaticField = getManager().getConfig().getStaticFieldTrackingMode() != soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && abs.getAccessPath().isStaticFieldRef();
        boolean taintedValueOverwritten = (iStmt instanceof DefinitionStmt) ? Aliasing.baseMatches(((DefinitionStmt)iStmt).getLeftOp(), abs) : false;
        if(!taintedValueOverwritten && (taintsStaticField || taintsObjectValue && abs.getAccessPath().getTaintSubFields() || manager.getAliasing().canHaveAliases(iStmt, val.getCompleteValue(), abs)))
            getAliasing().computeAliases(d1, iStmt, val.getPlainValue(), resWithAliases, (SootMethod)getManager().getICFG().getMethodOf(iStmt), abs);
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        Collection wrapperTaints;
label0:
        {
            wrapperTaints = computeWrapperTaints(d1, stmt, source);
            if(wrapperTaints == null)
                break label0;
            Iterator iterator = wrapperTaints.iterator();
            Abstraction wrapperAbs;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                wrapperAbs = (Abstraction)iterator.next();
            } while(!wrapperAbs.getAccessPath().equals(source.getAccessPath()));
            if(wrapperAbs != source)
                killSource.value = true;
        }
        return wrapperTaints;
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt stmt1, Stmt stmt2, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod dest, ByReferenceBoolean killAll)
    {
        if(getManager().getTaintWrapper() != null && getManager().getTaintWrapper().isExclusive(stmt, source))
            killAll.value = true;
        return null;
    }
}
