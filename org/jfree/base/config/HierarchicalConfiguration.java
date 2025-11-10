// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HierarchicalConfiguration.java

package org.jfree.base.config;

import java.io.*;
import java.util.*;
import org.jfree.util.Configuration;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.base.config:
//            ModifiableConfiguration

public class HierarchicalConfiguration
    implements ModifiableConfiguration, PublicCloneable
{

    public HierarchicalConfiguration()
    {
        configuration = new Properties();
    }

    public HierarchicalConfiguration(Configuration parentConfiguration)
    {
        this();
        this.parentConfiguration = parentConfiguration;
    }

    public String getConfigProperty(String key)
    {
        return getConfigProperty(key, null);
    }

    public String getConfigProperty(String key, String defaultValue)
    {
        String value = configuration.getProperty(key);
        if(value == null)
            if(isRootConfig())
                value = defaultValue;
            else
                value = parentConfiguration.getConfigProperty(key, defaultValue);
        return value;
    }

    public void setConfigProperty(String key, String value)
    {
        if(key == null)
            throw new NullPointerException();
        if(value == null)
            configuration.remove(key);
        else
            configuration.setProperty(key, value);
    }

    private boolean isRootConfig()
    {
        return parentConfiguration == null;
    }

    public boolean isLocallyDefined(String key)
    {
        return configuration.containsKey(key);
    }

    protected Properties getConfiguration()
    {
        return configuration;
    }

    public void insertConfiguration(HierarchicalConfiguration config)
    {
        config.setParentConfig(getParentConfig());
        setParentConfig(config);
    }

    protected void setParentConfig(Configuration config)
    {
        if(parentConfiguration == this)
        {
            throw new IllegalArgumentException("Cannot add myself as parent configuration.");
        } else
        {
            parentConfiguration = config;
            return;
        }
    }

    protected Configuration getParentConfig()
    {
        return parentConfiguration;
    }

    public Enumeration getConfigProperties()
    {
        return configuration.keys();
    }

    public Iterator findPropertyKeys(String prefix)
    {
        TreeSet keys = new TreeSet();
        collectPropertyKeys(prefix, this, keys);
        return Collections.unmodifiableSet(keys).iterator();
    }

    private void collectPropertyKeys(String prefix, Configuration config, TreeSet collector)
    {
        Enumeration enum1 = config.getConfigProperties();
        do
        {
            if(!enum1.hasMoreElements())
                break;
            String key = (String)enum1.nextElement();
            if(key.startsWith(prefix) && !collector.contains(key))
                collector.add(key);
        } while(true);
        if(config instanceof HierarchicalConfiguration)
        {
            HierarchicalConfiguration hconfig = (HierarchicalConfiguration)config;
            if(hconfig.parentConfiguration != null)
                collectPropertyKeys(prefix, hconfig.parentConfiguration, collector);
        }
    }

    protected boolean isParentSaved()
    {
        return true;
    }

    protected void configurationLoaded()
    {
    }

    private void writeObject(ObjectOutputStream out)
        throws IOException
    {
        out.defaultWriteObject();
        if(!isParentSaved())
        {
            out.writeBoolean(false);
        } else
        {
            out.writeBoolean(true);
            out.writeObject(parentConfiguration);
        }
    }

    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        in.defaultReadObject();
        boolean readParent = in.readBoolean();
        if(readParent)
            parentConfiguration = (ModifiableConfiguration)in.readObject();
        else
            parentConfiguration = null;
        configurationLoaded();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        HierarchicalConfiguration config = (HierarchicalConfiguration)super.clone();
        config.configuration = (Properties)configuration.clone();
        return config;
    }

    private Properties configuration;
    private transient Configuration parentConfiguration;
}
