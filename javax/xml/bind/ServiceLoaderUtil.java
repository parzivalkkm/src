// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ServiceLoaderUtil.java

package javax.xml.bind;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

class ServiceLoaderUtil
{
    static abstract class ExceptionHandler
    {

        public abstract Exception createException(Throwable throwable, String s);

        ExceptionHandler()
        {
        }
    }


    ServiceLoaderUtil()
    {
    }

    static Object firstByServiceLoader(Class spiClass, Logger logger, ExceptionHandler handler)
        throws Exception
    {
        try
        {
            ServiceLoader serviceLoader = ServiceLoader.load(spiClass);
            Iterator iterator = serviceLoader.iterator();
            if(iterator.hasNext())
            {
                Object impl = iterator.next();
                logger.fine((new StringBuilder()).append("ServiceProvider loading Facility used; returning object [").append(impl.getClass().getName()).append("]").toString());
                return impl;
            }
        }
        catch(Throwable t)
        {
            throw handler.createException(t, (new StringBuilder()).append("Error while searching for service [").append(spiClass.getName()).append("]").toString());
        }
        return null;
    }

    static Object lookupUsingOSGiServiceLoader(String factoryId, Logger logger)
    {
        Class serviceClass = Class.forName(factoryId);
        Class target = Class.forName("org.glassfish.hk2.osgiresourcelocator.ServiceLoader");
        Method m = target.getMethod("lookupProviderClasses", new Class[] {
            java/lang/Class
        });
        Iterator iter = ((Iterable)m.invoke(null, new Object[] {
            serviceClass
        })).iterator();
        if(iter.hasNext())
        {
            Object next = iter.next();
            logger.fine((new StringBuilder()).append("Found implementation using OSGi facility; returning object [").append(next.getClass().getName()).append("].").toString());
            return next;
        }
        try
        {
            return null;
        }
        catch(ReflectiveOperationException ignored)
        {
            logger.log(Level.FINE, (new StringBuilder()).append("Unable to find from OSGi: [").append(factoryId).append("]").toString(), ignored);
        }
        return null;
    }

    static void checkPackageAccess(String className)
    {
        SecurityManager s = System.getSecurityManager();
        if(s != null)
        {
            int i = className.lastIndexOf('.');
            if(i != -1)
                s.checkPackageAccess(className.substring(0, i));
        }
    }

    static Class nullSafeLoadClass(String className, ClassLoader classLoader)
        throws ClassNotFoundException
    {
        if(classLoader == null)
            return Class.forName(className);
        else
            return classLoader.loadClass(className);
    }

    static Object newInstance(String className, String defaultImplClassName, ExceptionHandler handler)
        throws Exception
    {
        try
        {
            return safeLoadClass(className, defaultImplClassName, contextClassLoader(handler)).newInstance();
        }
        catch(ClassNotFoundException x)
        {
            throw handler.createException(x, (new StringBuilder()).append("Provider ").append(className).append(" not found").toString());
        }
        catch(Exception x)
        {
            throw handler.createException(x, (new StringBuilder()).append("Provider ").append(className).append(" could not be instantiated: ").append(x).toString());
        }
    }

    static Class safeLoadClass(String className, String defaultImplClassName, ClassLoader classLoader)
        throws ClassNotFoundException
    {
        try
        {
            checkPackageAccess(className);
        }
        catch(SecurityException se)
        {
            if(defaultImplClassName != null && defaultImplClassName.equals(className))
                return Class.forName(className);
            else
                throw se;
        }
        return nullSafeLoadClass(className, classLoader);
    }

    static ClassLoader contextClassLoader(ExceptionHandler exceptionHandler)
        throws Exception
    {
        try
        {
            return Thread.currentThread().getContextClassLoader();
        }
        catch(Exception x)
        {
            throw exceptionHandler.createException(x, x.toString());
        }
    }

    private static final String OSGI_SERVICE_LOADER_CLASS_NAME = "org.glassfish.hk2.osgiresourcelocator.ServiceLoader";
    private static final String OSGI_SERVICE_LOADER_METHOD_NAME = "lookupProviderClasses";
}
