// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBulkAliasStrategy.java

package soot.jimple.infoflow.aliasing;

import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.AccessPath;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            AbstractAliasStrategy

public abstract class AbstractBulkAliasStrategy extends AbstractAliasStrategy
{

    public AbstractBulkAliasStrategy(InfoflowManager manager)
    {
        super(manager);
    }

    public boolean isInteractive()
    {
        return false;
    }

    public boolean mayAlias(AccessPath ap1, AccessPath ap2)
    {
        return false;
    }

    public boolean isLazyAnalysis()
    {
        return false;
    }
}
