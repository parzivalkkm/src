// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IPropagationRuleManagerFactory.java

package soot.jimple.infoflow.problems.rules;

import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.problems.TaintPropagationResults;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            PropagationRuleManager

public interface IPropagationRuleManagerFactory
{

    public abstract PropagationRuleManager createRuleManager(InfoflowManager infoflowmanager, Abstraction abstraction, TaintPropagationResults taintpropagationresults);
}
