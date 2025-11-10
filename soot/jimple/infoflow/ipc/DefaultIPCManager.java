// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultIPCManager.java

package soot.jimple.infoflow.ipc;

import java.util.List;
import soot.SootMethod;

// Referenced classes of package soot.jimple.infoflow.ipc:
//            MethodBasedIPCManager

public class DefaultIPCManager extends MethodBasedIPCManager
{

    public DefaultIPCManager(List ipcMethods)
    {
        this.ipcMethods = ipcMethods;
    }

    public void setSinks(List ipcMethods)
    {
        this.ipcMethods = ipcMethods;
    }

    public boolean isIPCMethod(SootMethod sMethod)
    {
        return ipcMethods.contains(sMethod.toString());
    }

    public void updateJimpleForICC()
    {
    }

    private List ipcMethods;
}
