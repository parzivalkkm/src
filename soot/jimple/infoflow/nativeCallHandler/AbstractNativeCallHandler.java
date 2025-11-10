// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNativeCallHandler.java

package soot.jimple.infoflow.nativeCallHandler;

import soot.jimple.infoflow.InfoflowManager;

// Referenced classes of package soot.jimple.infoflow.nativeCallHandler:
//            INativeCallHandler

public abstract class AbstractNativeCallHandler
    implements INativeCallHandler
{

    public AbstractNativeCallHandler()
    {
    }

    public void initialize(InfoflowManager manager)
    {
        this.manager = manager;
    }

    public void shutdown()
    {
    }

    protected InfoflowManager manager;
}
