// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultLogModule.java

package org.jfree.base.log;

import org.jfree.base.modules.*;
import org.jfree.util.*;

// Referenced classes of package org.jfree.base.log:
//            LogConfiguration, DefaultLog

public class DefaultLogModule extends AbstractModule
{

    public DefaultLogModule()
        throws ModuleInitializeException
    {
        loadModuleInfo();
    }

    public void initialize(SubSystem subSystem)
        throws ModuleInitializeException
    {
        if(LogConfiguration.isDisableLogging())
            return;
        if(LogConfiguration.getLogTarget().equals((org.jfree.util.PrintStreamLogTarget.class).getName()))
        {
            DefaultLog.installDefaultLog();
            Log.getInstance().addTarget(new PrintStreamLogTarget());
            if("true".equals(subSystem.getGlobalConfig().getConfigProperty("org.jfree.base.LogAutoInit")))
                Log.getInstance().init();
            Log.info("Default log target started ... previous log messages could have been ignored.");
        }
    }
}
