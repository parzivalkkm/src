// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ITaintPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.Collection;
import soot.SootMethod;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.util.ByReferenceBoolean;

public interface ITaintPropagationRule
{

    public abstract Collection propagateNormalFlow(Abstraction abstraction, Abstraction abstraction1, Stmt stmt, Stmt stmt1, ByReferenceBoolean byreferenceboolean, ByReferenceBoolean byreferenceboolean1);

    public abstract Collection propagateCallFlow(Abstraction abstraction, Abstraction abstraction1, Stmt stmt, SootMethod sootmethod, ByReferenceBoolean byreferenceboolean);

    public abstract Collection propagateCallToReturnFlow(Abstraction abstraction, Abstraction abstraction1, Stmt stmt, ByReferenceBoolean byreferenceboolean, ByReferenceBoolean byreferenceboolean1);

    public abstract Collection propagateReturnFlow(Collection collection, Abstraction abstraction, Stmt stmt, Stmt stmt1, Stmt stmt2, ByReferenceBoolean byreferenceboolean);
}
