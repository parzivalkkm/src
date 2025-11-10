// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassPackagingData.java

package ch.qos.logback.classic.spi;

import java.io.Serializable;

/**
 * @deprecated Class ClassPackagingData is deprecated
 */

public class ClassPackagingData
    implements Serializable
{

    public ClassPackagingData()
    {
    }

    public ClassPackagingData(String codeLocation, String version)
    {
        this.codeLocation = codeLocation;
        this.version = version;
        exact = true;
    }

    public ClassPackagingData(String classLocation, String version, boolean exact)
    {
        codeLocation = classLocation;
        this.version = version;
        this.exact = exact;
    }

    public String getCodeLocation()
    {
        return codeLocation;
    }

    public String getVersion()
    {
        return version;
    }

    public boolean isExact()
    {
        return exact;
    }

    public void setCodeLocation(String codeLocation)
    {
        this.codeLocation = codeLocation;
    }

    public void setVersion(String version)
    {
        this.version = version;
    }

    public void setExact(boolean exact)
    {
        this.exact = exact;
    }

    public int hashCode()
    {
        int PRIME = 31;
        int result = 1;
        result = 31 * result + (codeLocation != null ? codeLocation.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        ClassPackagingData other = (ClassPackagingData)obj;
        if(codeLocation == null)
        {
            if(other.codeLocation != null)
                return false;
        } else
        if(!codeLocation.equals(other.codeLocation))
            return false;
        if(exact != other.exact)
            return false;
        if(version == null)
        {
            if(other.version != null)
                return false;
        } else
        if(!version.equals(other.version))
            return false;
        return true;
    }

    private static final long serialVersionUID = 0xf4d55532ec138717L;
    String codeLocation;
    String version;
    boolean exact;
}
