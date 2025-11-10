// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SinkPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.Collection;
import soot.SootMethod;
import soot.Value;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.sourcesSinks.manager.SinkInfo;
import soot.jimple.infoflow.util.BaseSelector;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class SinkPropagationRule extends AbstractTaintPropagationRule
{

    public SinkPropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
        killState = false;
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt returnStmt = (ReturnStmt)stmt;
            checkForSink(d1, source, stmt, returnStmt.getOp());
        } else
        if(stmt instanceof IfStmt)
        {
            IfStmt ifStmt = (IfStmt)stmt;
            checkForSink(d1, source, stmt, ifStmt.getCondition());
        } else
        if(stmt instanceof LookupSwitchStmt)
        {
            LookupSwitchStmt switchStmt = (LookupSwitchStmt)stmt;
            checkForSink(d1, source, stmt, switchStmt.getKey());
        } else
        if(stmt instanceof TableSwitchStmt)
        {
            TableSwitchStmt switchStmt = (TableSwitchStmt)stmt;
            checkForSink(d1, source, stmt, switchStmt.getKey());
        } else
        if(stmt instanceof AssignStmt)
        {
            AssignStmt assignStmt = (AssignStmt)stmt;
            checkForSink(d1, source, stmt, assignStmt.getRightOp());
        }
        return null;
    }

    private void checkForSink(Abstraction d1, Abstraction source, Stmt stmt, Value retVal)
    {
        AccessPath ap = source.getAccessPath();
        Aliasing aliasing = getAliasing();
        ISourceSinkManager sourceSinkManager = getManager().getSourceSinkManager();
        if(ap != null && sourceSinkManager != null && aliasing != null && source.isAbstractionActive())
        {
            Value avalue[] = BaseSelector.selectBaseList(retVal, false);
            int i = avalue.length;
            for(int j = 0; j < i; j++)
            {
                Value val = avalue[j];
                if(!aliasing.mayAlias(val, ap.getPlainValue()))
                    continue;
                SinkInfo sinkInfo = sourceSinkManager.getSinkInfo(stmt, getManager(), source.getAccessPath());
                if(sinkInfo != null && getResults().addResult(new AbstractionAtSink(sinkInfo.getDefinition(), source, stmt)))
                    killState = true;
            }

        }
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod dest, ByReferenceBoolean killAll)
    {
        if(killAll != null)
            killAll.value |= killState;
        return null;
    }

    protected boolean isTaintVisibleInCallee(Stmt stmt, Abstraction source)
    {
        if(getAliasing() == null)
            return false;
        InvokeExpr iexpr = stmt.getInvokeExpr();
        boolean found = false;
        Value apBaseValue = source.getAccessPath().getPlainValue();
        if(apBaseValue != null)
        {
            for(int i = 0; i < iexpr.getArgCount(); i++)
                if(getAliasing().mayAlias(iexpr.getArg(i), apBaseValue) && (source.getAccessPath().getTaintSubFields() || source.getAccessPath().isLocal()))
                    return true;

        }
        return !found && (iexpr instanceof InstanceInvokeExpr) && ((InstanceInvokeExpr)iexpr).getBase() == source.getAccessPath().getPlainValue();
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(source.isAbstractionActive() && !source.getAccessPath().isStaticFieldRef() && (!stmt.containsInvokeExpr() || isTaintVisibleInCallee(stmt, source)))
        {
            ISourceSinkManager ssm = getManager().getSourceSinkManager();
            if(ssm != null)
            {
                SinkInfo sinkInfo = ssm.getSinkInfo(stmt, getManager(), source.getAccessPath());
                if(sinkInfo != null && !getResults().addResult(new AbstractionAtSink(sinkInfo.getDefinition(), source, stmt)))
                    killState = true;
            }
        }
        if(killAll != null)
            killAll.value |= killState;
        return null;
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt retSite, Stmt callSite, ByReferenceBoolean killAll)
    {
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt returnStmt = (ReturnStmt)stmt;
            ISourceSinkManager ssm = getManager().getSourceSinkManager();
            Aliasing aliasing = getAliasing();
            boolean matches = source.getAccessPath().isLocal() || source.getAccessPath().getTaintSubFields();
            if(matches && source.isAbstractionActive() && ssm != null && aliasing != null && aliasing.mayAlias(source.getAccessPath().getPlainValue(), returnStmt.getOp()))
            {
                SinkInfo sinkInfo = ssm.getSinkInfo(returnStmt, getManager(), source.getAccessPath());
                if(sinkInfo != null && !getResults().addResult(new AbstractionAtSink(sinkInfo.getDefinition(), source, returnStmt)))
                    killState = true;
            }
        }
        if(killAll != null)
            killAll.value |= killState;
        return null;
    }

    private boolean killState;
}
