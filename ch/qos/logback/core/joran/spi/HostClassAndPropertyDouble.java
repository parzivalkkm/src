// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HostClassAndPropertyDouble.java

package ch.qos.logback.core.joran.spi;


public class HostClassAndPropertyDouble
{

    public HostClassAndPropertyDouble(Class hostClass, String propertyName)
    {
        this.hostClass = hostClass;
        this.propertyName = propertyName;
    }

    public Class getHostClass()
    {
        return hostClass;
    }

    public String getPropertyName()
    {
        return propertyName;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (hostClass != null ? hostClass.hashCode() : 0);
        result = 31 * result + (propertyName != null ? propertyName.hashCode() : 0);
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
        HostClassAndPropertyDouble other = (HostClassAndPropertyDouble)obj;
        if(hostClass == null)
        {
            if(other.hostClass != null)
                return false;
        } else
        if(!hostClass.equals(other.hostClass))
            return false;
        if(propertyName == null)
        {
            if(other.propertyName != null)
                return false;
        } else
        if(!propertyName.equals(other.propertyName))
            return false;
        return true;
    }

    final Class hostClass;
    final String propertyName;
}
