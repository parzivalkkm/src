// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemPropertyConfiguration.java

package org.jfree.base.config;

import java.util.*;

// Referenced classes of package org.jfree.base.config:
//            HierarchicalConfiguration

public class SystemPropertyConfiguration extends HierarchicalConfiguration
{

    public SystemPropertyConfiguration()
    {
    }

    public void setConfigProperty(String key, String value)
    {
        throw new UnsupportedOperationException("The SystemPropertyConfiguration is readOnly");
    }

    public String getConfigProperty(String key, String defaultValue)
    {
        String value = System.getProperty(key);
        if(value != null)
            return value;
        break MISSING_BLOCK_LABEL_15;
        SecurityException se;
        se;
        return super.getConfigProperty(key, defaultValue);
    }

    public boolean isLocallyDefined(String key)
    {
        return System.getProperties().containsKey(key);
        SecurityException se;
        se;
        return false;
    }

    public Enumeration getConfigProperties()
    {
        return System.getProperties().keys();
        SecurityException se;
        se;
        return (new Vector()).elements();
    }
}
