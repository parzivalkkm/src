// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyFileConfiguration.java

package org.jfree.base.config;

import java.io.*;
import java.util.Properties;
import org.jfree.util.Log;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.base.config:
//            HierarchicalConfiguration

public class PropertyFileConfiguration extends HierarchicalConfiguration
{

    public PropertyFileConfiguration()
    {
    }

    public void load(String resourceName)
    {
        load(resourceName, org.jfree.base.config.PropertyFileConfiguration.class);
    }

    public void load(String resourceName, Class resourceSource)
    {
        InputStream in;
        in = ObjectUtilities.getResourceRelativeAsStream(resourceName, resourceSource);
        if(in == null)
            break MISSING_BLOCK_LABEL_44;
        load(in);
        try
        {
            in.close();
        }
        catch(IOException e) { }
        break MISSING_BLOCK_LABEL_66;
        Exception exception;
        exception;
        try
        {
            in.close();
        }
        catch(IOException e) { }
        throw exception;
        Log.debug("Configuration file not found in the classpath: " + resourceName);
    }

    public void load(InputStream in)
    {
        if(in == null)
            throw new NullPointerException();
        try
        {
            BufferedInputStream bin = new BufferedInputStream(in);
            Properties p = new Properties();
            p.load(bin);
            getConfiguration().putAll(p);
            bin.close();
        }
        catch(IOException ioe)
        {
            Log.warn("Unable to read configuration", ioe);
        }
    }
}
