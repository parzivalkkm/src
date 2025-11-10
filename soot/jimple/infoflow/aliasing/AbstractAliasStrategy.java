// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAliasStrategy.java

package soot.jimple.infoflow.aliasing;

import soot.SootMethod;
import soot.jimple.infoflow.InfoflowManager;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            IAliasingStrategy

public abstract class AbstractAliasStrategy
    implements IAliasingStrategy
{

    public AbstractAliasStrategy(InfoflowManager manager)
    {
        this.manager = manager;
    }

    public boolean hasProcessedMethod(SootMethod method)
    {
        return true;
    }

    protected final InfoflowManager manager;
}
