// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IReversibleTaintWrapper.java

package soot.jimple.infoflow.taintWrappers;

import java.util.Set;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;

// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            ITaintPropagationWrapper

public interface IReversibleTaintWrapper
    extends ITaintPropagationWrapper
{

    public abstract Set getInverseTaintsForMethod(Stmt stmt, Abstraction abstraction, Abstraction abstraction1);
}
