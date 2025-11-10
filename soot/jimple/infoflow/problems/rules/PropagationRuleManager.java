// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropagationRuleManager.java

package soot.jimple.infoflow.problems.rules;

import java.util.*;
import soot.SootMethod;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            SourcePropagationRule, SinkPropagationRule, StaticPropagationRule, ArrayPropagationRule, 
//            ExceptionPropagationRule, WrapperPropagationRule, ImplicitPropagtionRule, StrongUpdatePropagationRule, 
//            TypingPropagationRule, SkipSystemClassRule, StopAfterFirstKFlowsPropagationRule, ITaintPropagationRule

public class PropagationRuleManager
{

    public PropagationRuleManager(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        this.manager = manager;
        this.zeroValue = zeroValue;
        this.results = results;
        List ruleList = new ArrayList();
        ruleList.add(new SourcePropagationRule(manager, zeroValue, results));
        ruleList.add(new SinkPropagationRule(manager, zeroValue, results));
        ruleList.add(new StaticPropagationRule(manager, zeroValue, results));
        if(manager.getConfig().getEnableArrayTracking())
            ruleList.add(new ArrayPropagationRule(manager, zeroValue, results));
        if(manager.getConfig().getEnableExceptionTracking())
            ruleList.add(new ExceptionPropagationRule(manager, zeroValue, results));
        if(manager.getTaintWrapper() != null)
            ruleList.add(new WrapperPropagationRule(manager, zeroValue, results));
        if(manager.getConfig().getImplicitFlowMode().trackControlFlowDependencies())
            ruleList.add(new ImplicitPropagtionRule(manager, zeroValue, results));
        ruleList.add(new StrongUpdatePropagationRule(manager, zeroValue, results));
        if(manager.getConfig().getEnableTypeChecking())
            ruleList.add(new TypingPropagationRule(manager, zeroValue, results));
        ruleList.add(new SkipSystemClassRule(manager, zeroValue, results));
        if(manager.getConfig().getStopAfterFirstKFlows() > 0)
            ruleList.add(new StopAfterFirstKFlowsPropagationRule(manager, zeroValue, results));
        rules = (ITaintPropagationRule[])ruleList.toArray(new ITaintPropagationRule[ruleList.size()]);
    }

    public Set applyNormalFlowFunction(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt)
    {
        return applyNormalFlowFunction(d1, source, stmt, destStmt, null, null);
    }

    public Set applyNormalFlowFunction(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        Set res = null;
        if(killSource == null)
            killSource = new ByReferenceBoolean();
        ITaintPropagationRule aitaintpropagationrule[] = rules;
        int i = aitaintpropagationrule.length;
        for(int j = 0; j < i; j++)
        {
            ITaintPropagationRule rule = aitaintpropagationrule[j];
            Collection ruleOut = rule.propagateNormalFlow(d1, source, stmt, destStmt, killSource, killAll);
            if(killAll != null && killAll.value)
                return null;
            if(ruleOut == null || ruleOut.isEmpty())
                continue;
            if(res == null)
                res = new HashSet(ruleOut);
            else
                res.addAll(ruleOut);
        }

        if((killAll == null || !killAll.value) && !killSource.value)
            if(res == null)
            {
                res = new HashSet();
                res.add(source);
            } else
            {
                res.add(source);
            }
        return res;
    }

    public Set applyCallFlowFunction(Abstraction d1, Abstraction source, Stmt stmt, SootMethod dest, ByReferenceBoolean killAll)
    {
        Set res = null;
        ITaintPropagationRule aitaintpropagationrule[] = rules;
        int i = aitaintpropagationrule.length;
        for(int j = 0; j < i; j++)
        {
            ITaintPropagationRule rule = aitaintpropagationrule[j];
            Collection ruleOut = rule.propagateCallFlow(d1, source, stmt, dest, killAll);
            if(killAll.value)
                return null;
            if(ruleOut == null || ruleOut.isEmpty())
                continue;
            if(res == null)
                res = new HashSet(ruleOut);
            else
                res.addAll(ruleOut);
        }

        return res;
    }

    public Set applyCallToReturnFlowFunction(Abstraction d1, Abstraction source, Stmt stmt)
    {
        return applyCallToReturnFlowFunction(d1, source, stmt, new ByReferenceBoolean(), null, false);
    }

    public Set applyCallToReturnFlowFunction(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll, boolean noAddSource)
    {
        Set res = null;
        ITaintPropagationRule aitaintpropagationrule[] = rules;
        int i = aitaintpropagationrule.length;
        for(int j = 0; j < i; j++)
        {
            ITaintPropagationRule rule = aitaintpropagationrule[j];
            Collection ruleOut = rule.propagateCallToReturnFlow(d1, source, stmt, killSource, killAll);
            if(killAll != null && killAll.value)
                return null;
            if(ruleOut == null || ruleOut.isEmpty())
                continue;
            if(res == null)
                res = new HashSet(ruleOut);
            else
                res.addAll(ruleOut);
        }

        if(!noAddSource && !killSource.value)
            if(res == null)
            {
                res = new HashSet();
                res.add(source);
            } else
            {
                res.add(source);
            }
        return res;
    }

    public Set applyReturnFlowFunction(Collection callerD1s, Abstraction source, Stmt stmt, Stmt retSite, Stmt callSite, ByReferenceBoolean killAll)
    {
        Set res = null;
        ITaintPropagationRule aitaintpropagationrule[] = rules;
        int i = aitaintpropagationrule.length;
        for(int j = 0; j < i; j++)
        {
            ITaintPropagationRule rule = aitaintpropagationrule[j];
            Collection ruleOut = rule.propagateReturnFlow(callerD1s, source, stmt, retSite, callSite, killAll);
            if(killAll != null && killAll.value)
                return null;
            if(ruleOut == null || ruleOut.isEmpty())
                continue;
            if(res == null)
                res = new HashSet(ruleOut);
            else
                res.addAll(ruleOut);
        }

        return res;
    }

    public ITaintPropagationRule[] getRules()
    {
        return rules;
    }

    protected final InfoflowManager manager;
    protected final Abstraction zeroValue;
    protected final TaintPropagationResults results;
    protected final ITaintPropagationRule rules[];
}
