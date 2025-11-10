// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ITaintWrapperDataFlowAnalysis.java

package soot.jimple.infoflow.taintWrappers;


// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            ITaintPropagationWrapper

public interface ITaintWrapperDataFlowAnalysis
{

    public abstract void setTaintWrapper(ITaintPropagationWrapper itaintpropagationwrapper);

    public abstract ITaintPropagationWrapper getTaintWrapper();
}
