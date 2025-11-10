// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFactory.java

package com.sun.xml.bind.v2;

import com.sun.xml.bind.Util;
import java.lang.ref.WeakReference;
import java.lang.reflect.*;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.sun.xml.bind.v2:
//            Messages

public final class ClassFactory
{

    public ClassFactory()
    {
    }

    public static void cleanCache()
    {
        if(tls != null)
            try
            {
                tls.remove();
            }
            catch(Exception e)
            {
                logger.log(Level.WARNING, "Unable to clean Thread Local cache of classes used in Unmarshaller: {0}", e.getLocalizedMessage());
            }
    }

    public static Object create0(final Class clazz)
        throws IllegalAccessException, InvocationTargetException, InstantiationException
    {
        Map m = (Map)tls.get();
        Constructor cons = null;
        WeakReference consRef = (WeakReference)m.get(clazz);
        if(consRef != null)
            cons = (Constructor)consRef.get();
        if(cons == null)
        {
            if(System.getSecurityManager() == null)
                cons = tryGetDeclaredConstructor(clazz);
            else
                cons = (Constructor)AccessController.doPrivileged(new PrivilegedAction() {

                    public Constructor run()
                    {
                        return ClassFactory.tryGetDeclaredConstructor(clazz);
                    }

                    public volatile Object run()
                    {
                        return run();
                    }

                    final Class val$clazz;

            
            {
                clazz = class1;
                super();
            }
                }
);
            int classMod = clazz.getModifiers();
            if(!Modifier.isPublic(classMod) || !Modifier.isPublic(cons.getModifiers()))
                try
                {
                    cons.setAccessible(true);
                }
                catch(SecurityException e)
                {
                    logger.log(Level.FINE, (new StringBuilder()).append("Unable to make the constructor of ").append(clazz).append(" accessible").toString(), e);
                    throw e;
                }
            m.put(clazz, new WeakReference(cons));
        }
        return cons.newInstance(emptyObject);
    }

    private static Constructor tryGetDeclaredConstructor(Class clazz)
    {
        try
        {
            return clazz.getDeclaredConstructor(emptyClass);
        }
        catch(NoSuchMethodException e)
        {
            logger.log(Level.INFO, (new StringBuilder()).append("No default constructor found on ").append(clazz).toString(), e);
            NoSuchMethodError exp;
            if(clazz.getDeclaringClass() != null && !Modifier.isStatic(clazz.getModifiers()))
                exp = new NoSuchMethodError(Messages.NO_DEFAULT_CONSTRUCTOR_IN_INNER_CLASS.format(new Object[] {
                    clazz.getName()
                }));
            else
                exp = new NoSuchMethodError(e.getMessage());
            exp.initCause(e);
            throw exp;
        }
    }

    public static Object create(Class clazz)
    {
        try
        {
            return create0(clazz);
        }
        catch(InstantiationException e)
        {
            logger.log(Level.INFO, (new StringBuilder()).append("failed to create a new instance of ").append(clazz).toString(), e);
            throw new InstantiationError(e.toString());
        }
        catch(IllegalAccessException e)
        {
            logger.log(Level.INFO, (new StringBuilder()).append("failed to create a new instance of ").append(clazz).toString(), e);
            throw new IllegalAccessError(e.toString());
        }
        catch(InvocationTargetException e)
        {
            Throwable target = e.getTargetException();
            if(target instanceof RuntimeException)
                throw (RuntimeException)target;
            if(target instanceof Error)
                throw (Error)target;
            else
                throw new IllegalStateException(target);
        }
    }

    public static Object create(Method method)
    {
        Throwable errorMsg;
        try
        {
            return method.invoke(null, emptyObject);
        }
        catch(InvocationTargetException ive)
        {
            Throwable target = ive.getTargetException();
            if(target instanceof RuntimeException)
                throw (RuntimeException)target;
            if(target instanceof Error)
                throw (Error)target;
            else
                throw new IllegalStateException(target);
        }
        catch(IllegalAccessException e)
        {
            logger.log(Level.INFO, (new StringBuilder()).append("failed to create a new instance of ").append(method.getReturnType().getName()).toString(), e);
            throw new IllegalAccessError(e.toString());
        }
        catch(IllegalArgumentException iae)
        {
            logger.log(Level.INFO, (new StringBuilder()).append("failed to create a new instance of ").append(method.getReturnType().getName()).toString(), iae);
            errorMsg = iae;
        }
        catch(NullPointerException npe)
        {
            logger.log(Level.INFO, (new StringBuilder()).append("failed to create a new instance of ").append(method.getReturnType().getName()).toString(), npe);
            errorMsg = npe;
        }
        catch(ExceptionInInitializerError eie)
        {
            logger.log(Level.INFO, (new StringBuilder()).append("failed to create a new instance of ").append(method.getReturnType().getName()).toString(), eie);
            errorMsg = eie;
        }
        NoSuchMethodError exp = new NoSuchMethodError(errorMsg.getMessage());
        exp.initCause(errorMsg);
        throw exp;
    }

    public static Class inferImplClass(Class fieldType, Class knownImplClasses[])
    {
        if(!fieldType.isInterface())
            return fieldType;
        Class aclass[] = knownImplClasses;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class impl = aclass[j];
            if(fieldType.isAssignableFrom(impl))
                return impl.asSubclass(fieldType);
        }

        return null;
    }

    private static final Class emptyClass[] = new Class[0];
    private static final Object emptyObject[] = new Object[0];
    private static final Logger logger = Util.getClassLogger();
    private static final ThreadLocal tls = new ThreadLocal() {

        public Map initialValue()
        {
            return new WeakHashMap();
        }

        public volatile Object initialValue()
        {
            return initialValue();
        }

    }
;


}
