// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractTaintPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.problems.TaintPropagationResults;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            ITaintPropagationRule

public abstract class AbstractTaintPropagationRule
    implements ITaintPropagationRule
{

    public AbstractTaintPropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        this.manager = manager;
        this.zeroValue = zeroValue;
        this.results = results;
    }

    protected InfoflowManager getManager()
    {
        return manager;
    }

    protected Aliasing getAliasing()
    {
        return manager.getAliasing();
    }

    protected Abstraction getZeroValue()
    {
        return zeroValue;
    }

    protected TaintPropagationResults getResults()
    {
        return results;
    }

    protected final InfoflowManager manager;
    protected final Abstraction zeroValue;
    protected final TaintPropagationResults results;
}
