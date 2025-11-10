// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurationModel.java

package ch.qos.logback.classic.model;

import ch.qos.logback.core.model.Model;
import java.util.Objects;

public class ConfigurationModel extends Model
{

    public ConfigurationModel()
    {
    }

    protected ConfigurationModel makeNewInstance()
    {
        return new ConfigurationModel();
    }

    protected void mirror(Model that)
    {
        ConfigurationModel actual = (ConfigurationModel)that;
        super.mirror(that);
        debugStr = actual.debugStr;
        scanStr = actual.scanStr;
        scanPeriodStr = actual.scanPeriodStr;
        packagingDataStr = actual.packagingDataStr;
    }

    public String getDebugStr()
    {
        return debugStr;
    }

    public void setDebugStr(String debugStr)
    {
        this.debugStr = debugStr;
    }

    public String getScanStr()
    {
        return scanStr;
    }

    public void setScanStr(String scanStr)
    {
        this.scanStr = scanStr;
    }

    public String getScanPeriodStr()
    {
        return scanPeriodStr;
    }

    public void setScanPeriodStr(String scanPeriodStr)
    {
        this.scanPeriodStr = scanPeriodStr;
    }

    public String getPackagingDataStr()
    {
        return packagingDataStr;
    }

    public void setPackagingDataStr(String packagingDataStr)
    {
        this.packagingDataStr = packagingDataStr;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Objects.hash(new Object[] {
            debugStr, packagingDataStr, scanPeriodStr, scanStr
        });
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
        {
            return false;
        } else
        {
            ConfigurationModel other = (ConfigurationModel)obj;
            return Objects.equals(debugStr, other.debugStr) && Objects.equals(packagingDataStr, other.packagingDataStr) && Objects.equals(scanPeriodStr, other.scanPeriodStr) && Objects.equals(scanStr, other.scanStr);
        }
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x11d9589caecd4793L;
    String debugStr;
    String scanStr;
    String scanPeriodStr;
    String packagingDataStr;
}
