// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IMemoryManagerFactory.java

package soot.jimple.infoflow.solver.memory;

import soot.jimple.infoflow.data.FlowDroidMemoryManager;

// Referenced classes of package soot.jimple.infoflow.solver.memory:
//            IMemoryManager

public interface IMemoryManagerFactory
{

    public abstract IMemoryManager getMemoryManager(boolean flag, soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode pathdataerasuremode);
}
