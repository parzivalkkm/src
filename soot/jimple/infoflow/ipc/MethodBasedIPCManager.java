// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodBasedIPCManager.java

package soot.jimple.infoflow.ipc;

import heros.InterproceduralCFG;
import soot.SootMethod;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.infoflow.ipc:
//            IIPCManager

public abstract class MethodBasedIPCManager
    implements IIPCManager
{

    public MethodBasedIPCManager()
    {
    }

    public abstract boolean isIPCMethod(SootMethod sootmethod);

    public boolean isIPC(Stmt sCallSite, InterproceduralCFG cfg)
    {
        if(!$assertionsDisabled && sCallSite == null)
            throw new AssertionError();
        else
            return sCallSite.containsInvokeExpr() && isIPCMethod(sCallSite.getInvokeExpr().getMethod());
    }

    static final boolean $assertionsDisabled = !soot/jimple/infoflow/ipc/MethodBasedIPCManager.desiredAssertionStatus();

}
