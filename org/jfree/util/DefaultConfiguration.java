// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultConfiguration.java

package org.jfree.util;

import java.util.*;
import org.jfree.base.config.ModifiableConfiguration;

public class DefaultConfiguration extends Properties
    implements ModifiableConfiguration
{

    public DefaultConfiguration()
    {
    }

    public String getConfigProperty(String key)
    {
        return getProperty(key);
    }

    public String getConfigProperty(String key, String defaultValue)
    {
        return getProperty(key, defaultValue);
    }

    public Iterator findPropertyKeys(String prefix)
    {
        TreeSet collector = new TreeSet();
        Enumeration enum1 = keys();
        do
        {
            if(!enum1.hasMoreElements())
                break;
            String key = (String)enum1.nextElement();
            if(key.startsWith(prefix) && !collector.contains(key))
                collector.add(key);
        } while(true);
        return Collections.unmodifiableSet(collector).iterator();
    }

    public Enumeration getConfigProperties()
    {
        return keys();
    }

    public void setConfigProperty(String key, String value)
    {
        if(value == null)
            remove(key);
        else
            setProperty(key, value);
    }
}
