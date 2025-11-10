// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SecureLoader.java

package com.sun.xml.bind.v2.model.nav;

import java.security.AccessController;
import java.security.PrivilegedAction;

class SecureLoader
{

    SecureLoader()
    {
    }

    static ClassLoader getContextClassLoader()
    {
        if(System.getSecurityManager() == null)
            return Thread.currentThread().getContextClassLoader();
        else
            return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                public ClassLoader run()
                {
                    return Thread.currentThread().getContextClassLoader();
                }

                public volatile Object run()
                {
                    return run();
                }

            }
);
    }

    static ClassLoader getClassClassLoader(final Class c)
    {
        if(System.getSecurityManager() == null)
            return c.getClassLoader();
        else
            return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                public ClassLoader run()
                {
                    return c.getClassLoader();
                }

                public volatile Object run()
                {
                    return run();
                }

                final Class val$c;

            
            {
                c = class1;
                super();
            }
            }
);
    }

    static ClassLoader getSystemClassLoader()
    {
        if(System.getSecurityManager() == null)
            return ClassLoader.getSystemClassLoader();
        else
            return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                public ClassLoader run()
                {
                    return ClassLoader.getSystemClassLoader();
                }

                public volatile Object run()
                {
                    return run();
                }

            }
);
    }
}
