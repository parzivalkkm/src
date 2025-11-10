// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextUtil.java

package ch.qos.logback.core.util;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ContextAwareBase;
import java.util.*;

public class ContextUtil extends ContextAwareBase
{

    public ContextUtil(Context context)
    {
        setContext(context);
    }

    public void addProperties(Properties props)
    {
        if(props == null)
            return;
        java.util.Map.Entry e;
        String key;
        for(Iterator iterator = props.entrySet().iterator(); iterator.hasNext(); context.putProperty(key, (String)e.getValue()))
        {
            e = (java.util.Map.Entry)iterator.next();
            key = (String)e.getKey();
        }

    }

    public static Map getFilenameCollisionMap(Context context)
    {
        if(context == null)
        {
            return null;
        } else
        {
            Map map = (Map)context.getObject("FA_FILENAMES_MAP");
            return map;
        }
    }

    public static Map getFilenamePatternCollisionMap(Context context)
    {
        if(context == null)
        {
            return null;
        } else
        {
            Map map = (Map)context.getObject("RFA_FILENAME_PATTERN_COLLISION_MAP");
            return map;
        }
    }

    public void addGroovyPackages(List frameworkPackages)
    {
        addFrameworkPackage(frameworkPackages, "org.codehaus.groovy.runtime");
    }

    public void addFrameworkPackage(List frameworkPackages, String packageName)
    {
        if(!frameworkPackages.contains(packageName))
            frameworkPackages.add(packageName);
    }

    static final String GROOVY_RUNTIME_PACKAGE = "org.codehaus.groovy.runtime";
}
