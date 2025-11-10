// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultPropagationRuleManagerFactory.java

package soot.jimple.infoflow.problems.rules;

import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.problems.TaintPropagationResults;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            PropagationRuleManager, IPropagationRuleManagerFactory

public class DefaultPropagationRuleManagerFactory
    implements IPropagationRuleManagerFactory
{

    public DefaultPropagationRuleManagerFactory()
    {
    }

    public PropagationRuleManager createRuleManager(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        return new PropagationRuleManager(manager, zeroValue, results);
    }
}
