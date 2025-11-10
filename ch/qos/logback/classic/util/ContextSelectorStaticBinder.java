// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextSelectorStaticBinder.java

package ch.qos.logback.classic.util;

import ch.qos.logback.classic.ClassicConstants;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.selector.*;
import ch.qos.logback.core.util.Loader;
import ch.qos.logback.core.util.OptionHelper;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ContextSelectorStaticBinder
{

    public ContextSelectorStaticBinder()
    {
    }

    public static ContextSelectorStaticBinder getSingleton()
    {
        return singleton;
    }

    public void init(LoggerContext defaultLoggerContext, Object key)
        throws ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException
    {
        if(this.key == null)
            this.key = key;
        else
        if(this.key != key)
            throw new IllegalAccessException("Only certain classes can access this method.");
        String contextSelectorStr = OptionHelper.getSystemProperty("logback.ContextSelector");
        if(contextSelectorStr == null)
            contextSelector = new DefaultContextSelector(defaultLoggerContext);
        else
        if(contextSelectorStr.equals("JNDI"))
            contextSelector = new ContextJNDISelector(defaultLoggerContext);
        else
            contextSelector = dynamicalContextSelector(defaultLoggerContext, contextSelectorStr);
    }

    static ContextSelector dynamicalContextSelector(LoggerContext defaultLoggerContext, String contextSelectorStr)
        throws ClassNotFoundException, SecurityException, NoSuchMethodException, IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException
    {
        Class contextSelectorClass = Loader.loadClass(contextSelectorStr);
        Constructor cons = contextSelectorClass.getConstructor(new Class[] {
            ch/qos/logback/classic/LoggerContext
        });
        return (ContextSelector)cons.newInstance(new Object[] {
            defaultLoggerContext
        });
    }

    public ContextSelector getContextSelector()
    {
        return contextSelector;
    }

    static ContextSelectorStaticBinder singleton = new ContextSelectorStaticBinder();
    ContextSelector contextSelector;
    Object key;

}
