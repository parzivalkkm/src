// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogConfiguration.java

package org.jfree.base.log;

import org.jfree.base.AbstractBoot;
import org.jfree.base.BaseBoot;
import org.jfree.base.config.ModifiableConfiguration;
import org.jfree.util.Configuration;

public class LogConfiguration
{

    private LogConfiguration()
    {
    }

    public static String getLogTarget()
    {
        return BaseBoot.getInstance().getGlobalConfig().getConfigProperty("org.jfree.base.LogTarget", LOGTARGET_DEFAULT);
    }

    public static void setLogTarget(String logTarget)
    {
        BaseBoot.getConfiguration().setConfigProperty("org.jfree.base.LogTarget", logTarget);
    }

    public static String getLogLevel()
    {
        return BaseBoot.getInstance().getGlobalConfig().getConfigProperty("org.jfree.base.LogLevel", "Info");
    }

    public static void setLogLevel(String level)
    {
        BaseBoot.getConfiguration().setConfigProperty("org.jfree.base.LogLevel", level);
    }

    public static boolean isDisableLogging()
    {
        return BaseBoot.getInstance().getGlobalConfig().getConfigProperty("org.jfree.base.NoDefaultDebug", "false").equalsIgnoreCase("true");
    }

    public static void setDisableLogging(boolean disableLogging)
    {
        BaseBoot.getConfiguration().setConfigProperty("org.jfree.base.NoDefaultDebug", String.valueOf(disableLogging));
    }

    static Class _mthclass$(String x0)
    {
        return Class.forName(x0);
        ClassNotFoundException x1;
        x1;
        throw new NoClassDefFoundError(x1.getMessage());
    }

    public static final String DISABLE_LOGGING_DEFAULT = "false";
    public static final String LOGLEVEL = "org.jfree.base.LogLevel";
    public static final String LOGLEVEL_DEFAULT = "Info";
    public static final String LOGTARGET = "org.jfree.base.LogTarget";
    public static final String LOGTARGET_DEFAULT;
    public static final String DISABLE_LOGGING = "org.jfree.base.NoDefaultDebug";

    static 
    {
        LOGTARGET_DEFAULT = (org.jfree.util.PrintStreamLogTarget.class).getName();
    }
}
