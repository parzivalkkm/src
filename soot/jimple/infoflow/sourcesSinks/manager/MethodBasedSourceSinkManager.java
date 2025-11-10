// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodBasedSourceSinkManager.java

package soot.jimple.infoflow.sourcesSinks.manager;

import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.AccessPath;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            ISourceSinkManager, SourceInfo, SinkInfo

public abstract class MethodBasedSourceSinkManager
    implements ISourceSinkManager
{

    public MethodBasedSourceSinkManager()
    {
    }

    public abstract SourceInfo getSourceMethodInfo(SootMethod sootmethod);

    public abstract SinkInfo getSinkMethodInfo(SootMethod sootmethod);

    public SourceInfo getSourceInfo(Stmt sCallSite, InfoflowManager manager)
    {
        if(!$assertionsDisabled && sCallSite == null)
            throw new AssertionError();
        if(!sCallSite.containsInvokeExpr())
            return null;
        else
            return getSourceMethodInfo(sCallSite.getInvokeExpr().getMethod());
    }

    public SinkInfo getSinkInfo(Stmt sCallSite, InfoflowManager manager, AccessPath ap)
    {
        if(!$assertionsDisabled && sCallSite == null)
            throw new AssertionError();
        if(!sCallSite.containsInvokeExpr())
            return null;
        else
            return getSinkMethodInfo(sCallSite.getInvokeExpr().getMethod());
    }

    protected boolean typeIsString(Type type)
    {
        return (type instanceof RefType) && ((RefType)type).getSootClass().getName().equals("java.lang.String");
    }

    static final boolean $assertionsDisabled = !soot/jimple/infoflow/sourcesSinks/manager/MethodBasedSourceSinkManager.desiredAssertionStatus();

}
