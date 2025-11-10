// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IPathBuilderFactory.java

package soot.jimple.infoflow.data.pathBuilders;

import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            IAbstractionPathBuilder

public interface IPathBuilderFactory
{

    public abstract IAbstractionPathBuilder createPathBuilder(InfoflowManager infoflowmanager, int i);

    public abstract IAbstractionPathBuilder createPathBuilder(InfoflowManager infoflowmanager, InterruptableExecutor interruptableexecutor);

    public abstract boolean supportsPathReconstruction();

    public abstract boolean isContextSensitive();
}
