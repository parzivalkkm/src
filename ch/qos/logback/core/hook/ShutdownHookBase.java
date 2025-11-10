// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShutdownHookBase.java

package ch.qos.logback.core.hook;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.ContextBase;
import ch.qos.logback.core.spi.ContextAwareBase;

// Referenced classes of package ch.qos.logback.core.hook:
//            ShutdownHook

public abstract class ShutdownHookBase extends ContextAwareBase
    implements ShutdownHook
{

    public ShutdownHookBase()
    {
    }

    protected void stop()
    {
        addInfo("Logback context being closed via shutdown hook");
        Context hookContext = getContext();
        if(hookContext instanceof ContextBase)
        {
            ContextBase context = (ContextBase)hookContext;
            context.stop();
        }
    }
}
