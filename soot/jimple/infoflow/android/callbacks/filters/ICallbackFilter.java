// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ICallbackFilter.java

package soot.jimple.infoflow.android.callbacks.filters;

import soot.SootClass;
import soot.SootMethod;
import soot.jimple.infoflow.android.callbacks.ComponentReachableMethods;

public interface ICallbackFilter
{

    public abstract boolean accepts(SootClass sootclass, SootClass sootclass1);

    public abstract boolean accepts(SootClass sootclass, SootMethod sootmethod);

    public abstract void reset();

    public abstract void setReachableMethods(ComponentReachableMethods componentreachablemethods);
}
