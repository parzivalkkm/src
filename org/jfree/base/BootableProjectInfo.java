// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BootableProjectInfo.java

package org.jfree.base;

import java.util.ArrayList;

// Referenced classes of package org.jfree.base:
//            BasicProjectInfo

public class BootableProjectInfo extends BasicProjectInfo
{

    public BootableProjectInfo()
    {
        autoBoot = true;
    }

    public BootableProjectInfo(String name, String version, String licence, String info)
    {
        this();
        setName(name);
        setVersion(version);
        setLicenceName(licence);
        setInfo(info);
    }

    public BootableProjectInfo(String name, String version, String info, String copyright, String licenceName)
    {
        this();
        setName(name);
        setVersion(version);
        setLicenceName(licenceName);
        setInfo(info);
        setCopyright(copyright);
    }

    public BootableProjectInfo[] getDependencies()
    {
        ArrayList dependencies = new ArrayList();
        Library libraries[] = getLibraries();
        for(int i = 0; i < libraries.length; i++)
        {
            Library lib = libraries[i];
            if(lib instanceof BootableProjectInfo)
                dependencies.add(lib);
        }

        Library optionalLibraries[] = getOptionalLibraries();
        for(int i = 0; i < optionalLibraries.length; i++)
        {
            Library lib = optionalLibraries[i];
            if(lib instanceof BootableProjectInfo)
                dependencies.add(lib);
        }

        return (BootableProjectInfo[])(BootableProjectInfo[])dependencies.toArray(new BootableProjectInfo[dependencies.size()]);
    }

    /**
     * @deprecated Method addDependency is deprecated
     */

    public void addDependency(BootableProjectInfo projectInfo)
    {
        if(projectInfo == null)
        {
            throw new NullPointerException();
        } else
        {
            addLibrary(projectInfo);
            return;
        }
    }

    public String getBootClass()
    {
        return bootClass;
    }

    public void setBootClass(String bootClass)
    {
        this.bootClass = bootClass;
    }

    public boolean isAutoBoot()
    {
        return autoBoot;
    }

    public void setAutoBoot(boolean autoBoot)
    {
        this.autoBoot = autoBoot;
    }

    private String bootClass;
    private boolean autoBoot;
}
