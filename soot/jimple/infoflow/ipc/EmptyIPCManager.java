// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyIPCManager.java

package soot.jimple.infoflow.ipc;

import soot.SootMethod;

// Referenced classes of package soot.jimple.infoflow.ipc:
//            MethodBasedIPCManager

public class EmptyIPCManager extends MethodBasedIPCManager
{

    public EmptyIPCManager()
    {
    }

    public boolean isIPCMethod(SootMethod method)
    {
        return false;
    }

    public void updateJimpleForICC()
    {
    }
}
