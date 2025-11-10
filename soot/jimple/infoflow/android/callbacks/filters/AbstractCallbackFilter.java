// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCallbackFilter.java

package soot.jimple.infoflow.android.callbacks.filters;

import soot.jimple.infoflow.android.callbacks.ComponentReachableMethods;

// Referenced classes of package soot.jimple.infoflow.android.callbacks.filters:
//            ICallbackFilter

public abstract class AbstractCallbackFilter
    implements ICallbackFilter
{

    public AbstractCallbackFilter()
    {
        reachableMethods = null;
    }

    public void setReachableMethods(ComponentReachableMethods rm)
    {
        reachableMethods = rm;
    }

    protected ComponentReachableMethods reachableMethods;
}
