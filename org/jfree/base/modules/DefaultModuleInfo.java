// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultModuleInfo.java

package org.jfree.base.modules;


// Referenced classes of package org.jfree.base.modules:
//            ModuleInfo

public class DefaultModuleInfo
    implements ModuleInfo
{

    public DefaultModuleInfo()
    {
    }

    public DefaultModuleInfo(String moduleClass, String majorVersion, String minorVersion, String patchLevel)
    {
        if(moduleClass == null)
        {
            throw new NullPointerException("Module class must not be null.");
        } else
        {
            this.moduleClass = moduleClass;
            this.majorVersion = majorVersion;
            this.minorVersion = minorVersion;
            this.patchLevel = patchLevel;
            return;
        }
    }

    public String getModuleClass()
    {
        return moduleClass;
    }

    public void setModuleClass(String moduleClass)
    {
        if(moduleClass == null)
        {
            throw new NullPointerException();
        } else
        {
            this.moduleClass = moduleClass;
            return;
        }
    }

    public String getMajorVersion()
    {
        return majorVersion;
    }

    public void setMajorVersion(String majorVersion)
    {
        this.majorVersion = majorVersion;
    }

    public String getMinorVersion()
    {
        return minorVersion;
    }

    public void setMinorVersion(String minorVersion)
    {
        this.minorVersion = minorVersion;
    }

    public String getPatchLevel()
    {
        return patchLevel;
    }

    public void setPatchLevel(String patchLevel)
    {
        this.patchLevel = patchLevel;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof DefaultModuleInfo))
            return false;
        ModuleInfo defaultModuleInfo = (ModuleInfo)o;
        return moduleClass.equals(defaultModuleInfo.getModuleClass());
    }

    public int hashCode()
    {
        int result = moduleClass.hashCode();
        return result;
    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer();
        buffer.append(getClass().getName());
        buffer.append("={ModuleClass=");
        buffer.append(getModuleClass());
        if(getMajorVersion() != null)
        {
            buffer.append("; Version=");
            buffer.append(getMajorVersion());
            if(getMinorVersion() != null)
            {
                buffer.append("-");
                buffer.append(getMinorVersion());
                if(getPatchLevel() != null)
                {
                    buffer.append("_");
                    buffer.append(getPatchLevel());
                }
            }
        }
        buffer.append("}");
        return buffer.toString();
    }

    private String moduleClass;
    private String majorVersion;
    private String minorVersion;
    private String patchLevel;
}
