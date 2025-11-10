// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubSystem.java

package org.jfree.base.modules;

import org.jfree.util.Configuration;
import org.jfree.util.ExtendedConfiguration;

// Referenced classes of package org.jfree.base.modules:
//            PackageManager

public interface SubSystem
{

    public abstract Configuration getGlobalConfig();

    public abstract ExtendedConfiguration getExtendedConfig();

    public abstract PackageManager getPackageManager();
}
