// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultLog.java

package org.jfree.base.log;

import org.jfree.util.*;

// Referenced classes of package org.jfree.base.log:
//            LogConfiguration

public class DefaultLog extends Log
{

    protected DefaultLog()
    {
    }

    public void init()
    {
        removeTarget(DEFAULT_LOG_TARGET);
        String logLevel = LogConfiguration.getLogLevel();
        if(logLevel.equalsIgnoreCase("error"))
            setDebuglevel(0);
        else
        if(logLevel.equalsIgnoreCase("warn"))
            setDebuglevel(1);
        else
        if(logLevel.equalsIgnoreCase("info"))
            setDebuglevel(2);
        else
        if(logLevel.equalsIgnoreCase("debug"))
            setDebuglevel(3);
    }

    public synchronized void addTarget(LogTarget target)
    {
        super.addTarget(target);
        if(target != DEFAULT_LOG_TARGET)
            removeTarget(DEFAULT_LOG_TARGET);
    }

    public static DefaultLog getDefaultLog()
    {
        return defaultLogInstance;
    }

    public static void installDefaultLog()
    {
        Log.defineLog(defaultLogInstance);
    }

    private static final PrintStreamLogTarget DEFAULT_LOG_TARGET;
    private static final DefaultLog defaultLogInstance;

    static 
    {
        DEFAULT_LOG_TARGET = new PrintStreamLogTarget();
        defaultLogInstance = new DefaultLog();
        defaultLogInstance.addTarget(DEFAULT_LOG_TARGET);
        try
        {
            String property = System.getProperty("org.jfree.DebugDefault", "false");
            if(Boolean.valueOf(property).booleanValue())
                defaultLogInstance.setDebuglevel(3);
            else
                defaultLogInstance.setDebuglevel(1);
        }
        catch(SecurityException se)
        {
            defaultLogInstance.setDebuglevel(1);
        }
    }
}
