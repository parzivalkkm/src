// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMemoryManagerFactory.java

package soot.jimple.infoflow.solver.memory;

import soot.jimple.infoflow.data.FlowDroidMemoryManager;

// Referenced classes of package soot.jimple.infoflow.solver.memory:
//            IMemoryManagerFactory, IMemoryManager

public class DefaultMemoryManagerFactory
    implements IMemoryManagerFactory
{

    public DefaultMemoryManagerFactory()
    {
    }

    public IMemoryManager getMemoryManager(boolean tracingEnabled, soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode erasePathData)
    {
        return new FlowDroidMemoryManager(tracingEnabled, erasePathData);
    }
}
