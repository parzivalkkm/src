// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptySourceSinkManager.java

package soot.jimple.infoflow.sourcesSinks.manager;

import soot.SootMethod;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            MethodBasedSourceSinkManager, SourceInfo, SinkInfo

public class EmptySourceSinkManager extends MethodBasedSourceSinkManager
{

    public EmptySourceSinkManager()
    {
    }

    public SourceInfo getSourceMethodInfo(SootMethod sMethod)
    {
        return null;
    }

    public SinkInfo getSinkMethodInfo(SootMethod sMethod)
    {
        return null;
    }

    public void initialize()
    {
    }
}
