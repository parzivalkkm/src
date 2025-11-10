// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseBoot.java

package org.jfree.base;

import org.jfree.JCommon;
import org.jfree.base.config.ModifiableConfiguration;
import org.jfree.base.modules.PackageManager;
import org.jfree.util.Configuration;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.base:
//            AbstractBoot, BootableProjectInfo

public class BaseBoot extends AbstractBoot
{

    private BaseBoot()
    {
        bootableProjectInfo = JCommon.INFO;
    }

    public static ModifiableConfiguration getConfiguration()
    {
        return (ModifiableConfiguration)getInstance().getGlobalConfig();
    }

    protected synchronized Configuration loadConfiguration()
    {
        return createDefaultHierarchicalConfiguration("/org/jfree/base/jcommon.properties", "/jcommon.properties", true, org.jfree.base.BaseBoot.class);
    }

    public static synchronized AbstractBoot getInstance()
    {
        if(singleton == null)
            singleton = new BaseBoot();
        return singleton;
    }

    protected void performBoot()
    {
        ObjectUtilities.setClassLoaderSource(getConfiguration().getConfigProperty("org.jfree.ClassLoader"));
        getPackageManager().addModule((org.jfree.base.log.DefaultLogModule.class).getName());
        getPackageManager().load("org.jfree.jcommon.modules.");
        getPackageManager().initializeModules();
    }

    protected BootableProjectInfo getProjectInfo()
    {
        return bootableProjectInfo;
    }

    private static BaseBoot singleton;
    private BootableProjectInfo bootableProjectInfo;
}
