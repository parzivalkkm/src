// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatusListenerConfigHelper.java

package ch.qos.logback.core.util;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ContextAware;
import ch.qos.logback.core.spi.LifeCycle;
import ch.qos.logback.core.status.*;

// Referenced classes of package ch.qos.logback.core.util:
//            OptionHelper

public class StatusListenerConfigHelper
{

    public StatusListenerConfigHelper()
    {
    }

    public static void installIfAsked(Context context)
    {
        String slClass = OptionHelper.getSystemProperty("logback.statusListenerClass");
        if(!OptionHelper.isNullOrEmpty(slClass))
            addStatusListener(context, slClass);
    }

    private static void addStatusListener(Context context, String listenerClassName)
    {
        StatusListener listener = null;
        if("SYSOUT".equalsIgnoreCase(listenerClassName) || "STDOUT".equalsIgnoreCase(listenerClassName))
            listener = new OnConsoleStatusListener();
        else
            listener = createListenerPerClassName(context, listenerClassName);
        initAndAddListener(context, listener);
    }

    private static void initAndAddListener(Context context, StatusListener listener)
    {
        if(listener != null)
        {
            if(listener instanceof ContextAware)
                ((ContextAware)listener).setContext(context);
            boolean effectivelyAdded = context.getStatusManager().add(listener);
            if(effectivelyAdded && (listener instanceof LifeCycle))
                ((LifeCycle)listener).start();
        }
    }

    private static StatusListener createListenerPerClassName(Context context, String listenerClass)
    {
        try
        {
            return (StatusListener)OptionHelper.instantiateByClassName(listenerClass, ch/qos/logback/core/status/StatusListener, context);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }

    public static void addOnConsoleListenerInstance(Context context, OnConsoleStatusListener onConsoleStatusListener)
    {
        onConsoleStatusListener.setContext(context);
        boolean effectivelyAdded = context.getStatusManager().add(onConsoleStatusListener);
        if(effectivelyAdded)
            onConsoleStatusListener.start();
    }
}
