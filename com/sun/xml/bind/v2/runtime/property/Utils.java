// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Utils.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.v2.model.nav.Navigator;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.logging.Level;
import java.util.logging.Logger;

final class Utils
{

    private Utils()
    {
    }

    private static final Logger LOGGER;
    static final Navigator REFLECTION_NAVIGATOR;

    static 
    {
        LOGGER = Logger.getLogger(com/sun/xml/bind/v2/runtime/property/Utils.getName());
        try
        {
            final Class refNav = Class.forName("com.sun.xml.bind.v2.model.nav.ReflectionNavigator");
            Method getInstance = (Method)AccessController.doPrivileged(new PrivilegedAction() {

                public Method run()
                {
                    try
                    {
                        Method getInstance = refNav.getDeclaredMethod("getInstance", new Class[0]);
                        getInstance.setAccessible(true);
                        return getInstance;
                    }
                    catch(NoSuchMethodException e)
                    {
                        throw new IllegalStateException("ReflectionNavigator.getInstance can't be found");
                    }
                }

                public volatile Object run()
                {
                    return run();
                }

                final Class val$refNav;

            
            {
                refNav = class1;
                super();
            }
            }
);
            REFLECTION_NAVIGATOR = (Navigator)getInstance.invoke(null, new Object[0]);
        }
        catch(ClassNotFoundException e)
        {
            throw new IllegalStateException("Can't find ReflectionNavigator class");
        }
        catch(InvocationTargetException e)
        {
            throw new IllegalStateException("ReflectionNavigator.getInstance throws the exception");
        }
        catch(IllegalAccessException e)
        {
            throw new IllegalStateException("ReflectionNavigator.getInstance method is inaccessible");
        }
        catch(SecurityException e)
        {
            LOGGER.log(Level.FINE, "Unable to access ReflectionNavigator.getInstance", e);
            throw e;
        }
    }
}
