// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtendedConfigurationWrapper.java

package org.jfree.util;

import java.util.Enumeration;
import java.util.Iterator;

// Referenced classes of package org.jfree.util:
//            Configuration, ExtendedConfiguration

public class ExtendedConfigurationWrapper
    implements ExtendedConfiguration
{

    public ExtendedConfigurationWrapper(Configuration parent)
    {
        if(parent == null)
        {
            throw new NullPointerException("Parent given must not be null");
        } else
        {
            this.parent = parent;
            return;
        }
    }

    public boolean getBoolProperty(String name)
    {
        return getBoolProperty(name, false);
    }

    public boolean getBoolProperty(String name, boolean defaultValue)
    {
        return "true".equals(parent.getConfigProperty(name, String.valueOf(defaultValue)));
    }

    public int getIntProperty(String name)
    {
        return getIntProperty(name, 0);
    }

    public int getIntProperty(String name, int defaultValue)
    {
        String retval;
        retval = parent.getConfigProperty(name);
        if(retval == null)
            return defaultValue;
        return Integer.parseInt(retval);
        Exception e;
        e;
        return defaultValue;
    }

    public boolean isPropertySet(String name)
    {
        return parent.getConfigProperty(name) != null;
    }

    public Iterator findPropertyKeys(String prefix)
    {
        return parent.findPropertyKeys(prefix);
    }

    public String getConfigProperty(String key)
    {
        return parent.getConfigProperty(key);
    }

    public String getConfigProperty(String key, String defaultValue)
    {
        return parent.getConfigProperty(key, defaultValue);
    }

    public Enumeration getConfigProperties()
    {
        return parent.getConfigProperties();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        ExtendedConfigurationWrapper wrapper = (ExtendedConfigurationWrapper)super.clone();
        wrapper.parent = (Configuration)parent.clone();
        return parent;
    }

    private Configuration parent;
}
