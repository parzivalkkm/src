// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourcePropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;
import soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.sourcesSinks.manager.SourceInfo;
import soot.jimple.infoflow.util.ByReferenceBoolean;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class SourcePropagationRule extends AbstractTaintPropagationRule
{

    public SourcePropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    private Collection propagate(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(source == getZeroValue())
        {
            SourceInfo sourceInfo = getManager().getSourceSinkManager() == null ? null : getManager().getSourceSinkManager().getSourceInfo(stmt, getManager());
            killSource.value = true;
            if(sourceInfo != null && !sourceInfo.getAccessPaths().isEmpty())
            {
                Set res = new HashSet();
                Iterator iterator = sourceInfo.getAccessPaths().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    AccessPath ap = (AccessPath)iterator.next();
                    Abstraction abs = new Abstraction(sourceInfo.getDefinition(), ap, stmt, sourceInfo.getUserData(), false, false);
                    res.add(abs);
                    Iterator iterator1 = stmt.getUseBoxes().iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        ValueBox vb = (ValueBox)iterator1.next();
                        if(ap.startsWith(vb.getValue()) && (!TypeUtils.isStringType(vb.getValue().getType()) || ap.getCanHaveImmutableAliases()))
                            getAliasing().computeAliases(d1, stmt, vb.getValue(), res, (SootMethod)getManager().getICFG().getMethodOf(stmt), abs);
                    } while(true);
                    if(stmt.containsInvokeExpr())
                        abs.setCorrespondingCallSite(stmt);
                } while(true);
                return res;
            }
            if(killAll != null)
                killAll.value = true;
        }
        return null;
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        return propagate(d1, source, stmt, killSource, killAll);
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        return propagate(d1, source, stmt, killSource, null);
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt stmt1, Stmt stmt2, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod dest, ByReferenceBoolean killAll)
    {
        if(!getManager().getConfig().getInspectSources() && getManager().getSourceSinkManager() != null)
        {
            SourceInfo sourceInfo = getManager().getSourceSinkManager().getSourceInfo(stmt, getManager());
            if(sourceInfo != null && !isCallbackOrReturn(sourceInfo.getDefinition()))
                killAll.value = true;
        }
        if(!getManager().getConfig().getInspectSinks() && getManager().getSourceSinkManager() != null)
        {
            boolean isSink = getManager().getSourceSinkManager().getSinkInfo(stmt, getManager(), source.getAccessPath()) != null;
            if(isSink)
                killAll.value = true;
        }
        return null;
    }

    private boolean isCallbackOrReturn(ISourceSinkDefinition definition)
    {
        if(definition instanceof MethodSourceSinkDefinition)
        {
            MethodSourceSinkDefinition methodDef = (MethodSourceSinkDefinition)definition;
            soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType callType = methodDef.getCallType();
            return callType == soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.Callback || callType == soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.Return;
        } else
        {
            return false;
        }
    }
}
