// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FinalizableReferenceQueue.java

package com.google.common.base;

import java.io.*;
import java.lang.ref.*;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.base:
//            FinalizableReference

public class FinalizableReferenceQueue
    implements Closeable
{
    static class DirectLoader
        implements FinalizerLoader
    {

        public Class loadFinalizer()
        {
            try
            {
                return Class.forName("com.google.common.base.internal.Finalizer");
            }
            catch(ClassNotFoundException e)
            {
                throw new AssertionError(e);
            }
        }

        DirectLoader()
        {
        }
    }

    static class DecoupledLoader
        implements FinalizerLoader
    {

        public Class loadFinalizer()
        {
            try
            {
                ClassLoader finalizerLoader = newLoader(getBaseUrl());
                return finalizerLoader.loadClass("com.google.common.base.internal.Finalizer");
            }
            catch(Exception e)
            {
                FinalizableReferenceQueue.logger.log(Level.WARNING, "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.", e);
            }
            return null;
        }

        URL getBaseUrl()
            throws IOException
        {
            String finalizerPath = (new StringBuilder()).append("com.google.common.base.internal.Finalizer".replace('.', '/')).append(".class").toString();
            URL finalizerUrl = getClass().getClassLoader().getResource(finalizerPath);
            if(finalizerUrl == null)
                throw new FileNotFoundException(finalizerPath);
            String urlString = finalizerUrl.toString();
            if(!urlString.endsWith(finalizerPath))
            {
                throw new IOException((new StringBuilder()).append("Unsupported path style: ").append(urlString).toString());
            } else
            {
                urlString = urlString.substring(0, urlString.length() - finalizerPath.length());
                return new URL(finalizerUrl, urlString);
            }
        }

        URLClassLoader newLoader(URL base)
        {
            return new URLClassLoader(new URL[] {
                base
            }, null);
        }

        private static final String LOADING_ERROR = "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.";

        DecoupledLoader()
        {
        }
    }

    static class SystemLoader
        implements FinalizerLoader
    {

        public Class loadFinalizer()
        {
            if(disabled)
                return null;
            ClassLoader systemLoader;
            try
            {
                systemLoader = ClassLoader.getSystemClassLoader();
            }
            catch(SecurityException e)
            {
                FinalizableReferenceQueue.logger.info("Not allowed to access system class loader.");
                return null;
            }
            if(systemLoader != null)
                try
                {
                    return systemLoader.loadClass("com.google.common.base.internal.Finalizer");
                }
                catch(ClassNotFoundException e)
                {
                    return null;
                }
            else
                return null;
        }

        static boolean disabled;

        SystemLoader()
        {
        }
    }

    static interface FinalizerLoader
    {

        public abstract Class loadFinalizer();
    }


    public FinalizableReferenceQueue()
    {
        frqRef = new PhantomReference(this, queue);
        boolean threadStarted = false;
        try
        {
            startFinalizer.invoke(null, new Object[] {
                com/google/common/base/FinalizableReference, queue, frqRef
            });
            threadStarted = true;
        }
        catch(IllegalAccessException impossible)
        {
            throw new AssertionError(impossible);
        }
        catch(Throwable t)
        {
            logger.log(Level.INFO, "Failed to start reference finalizer thread. Reference cleanup will only occur when new references are created.", t);
        }
        this.threadStarted = threadStarted;
    }

    public void close()
    {
        frqRef.enqueue();
        cleanUp();
    }

    void cleanUp()
    {
        if(threadStarted)
            return;
        Reference reference;
        while((reference = queue.poll()) != null) 
        {
            reference.clear();
            try
            {
                ((FinalizableReference)reference).finalizeReferent();
            }
            catch(Throwable t)
            {
                logger.log(Level.SEVERE, "Error cleaning up after reference.", t);
            }
        }
    }

    private static transient Class loadFinalizer(FinalizerLoader loaders[])
    {
        FinalizerLoader afinalizerloader[] = loaders;
        int i = afinalizerloader.length;
        for(int j = 0; j < i; j++)
        {
            FinalizerLoader loader = afinalizerloader[j];
            Class finalizer = loader.loadFinalizer();
            if(finalizer != null)
                return finalizer;
        }

        throw new AssertionError();
    }

    static Method getStartFinalizer(Class finalizer)
    {
        try
        {
            return finalizer.getMethod("startFinalizer", new Class[] {
                java/lang/Class, java/lang/ref/ReferenceQueue, java/lang/ref/PhantomReference
            });
        }
        catch(NoSuchMethodException e)
        {
            throw new AssertionError(e);
        }
    }

    private static final Logger logger = Logger.getLogger(com/google/common/base/FinalizableReferenceQueue.getName());
    private static final String FINALIZER_CLASS_NAME = "com.google.common.base.internal.Finalizer";
    private static final Method startFinalizer;
    final ReferenceQueue queue = new ReferenceQueue();
    final PhantomReference frqRef;
    final boolean threadStarted;

    static 
    {
        Class finalizer = loadFinalizer(new FinalizerLoader[] {
            new SystemLoader(), new DecoupledLoader(), new DirectLoader()
        });
        startFinalizer = getStartFinalizer(finalizer);
    }

}
