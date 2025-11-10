// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Finalizer.java

package com.google.common.base.internal;

import java.lang.ref.*;
import java.lang.reflect.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Finalizer
    implements Runnable
{

    public static void startFinalizer(Class finalizableReferenceClass, ReferenceQueue queue, PhantomReference frqReference)
    {
        if(!finalizableReferenceClass.getName().equals("com.google.common.base.FinalizableReference"))
            throw new IllegalArgumentException("Expected com.google.common.base.FinalizableReference.");
        Finalizer finalizer = new Finalizer(finalizableReferenceClass, queue, frqReference);
        String threadName = com/google/common/base/internal/Finalizer.getName();
        Thread thread = null;
        if(bigThreadConstructor != null)
            try
            {
                boolean inheritThreadLocals = false;
                long defaultStackSize = 0L;
                thread = (Thread)bigThreadConstructor.newInstance(new Object[] {
                    (ThreadGroup)null, finalizer, threadName, Long.valueOf(defaultStackSize), Boolean.valueOf(inheritThreadLocals)
                });
            }
            catch(Throwable t)
            {
                logger.log(Level.INFO, "Failed to create a thread without inherited thread-local values", t);
            }
        if(thread == null)
            thread = new Thread((ThreadGroup)null, finalizer, threadName);
        thread.setDaemon(true);
        try
        {
            if(inheritableThreadLocals != null)
                inheritableThreadLocals.set(thread, null);
        }
        catch(Throwable t)
        {
            logger.log(Level.INFO, "Failed to clear thread local values inherited by reference finalizer thread.", t);
        }
        thread.start();
    }

    private Finalizer(Class finalizableReferenceClass, ReferenceQueue queue, PhantomReference frqReference)
    {
        this.queue = queue;
        finalizableReferenceClassReference = new WeakReference(finalizableReferenceClass);
        this.frqReference = frqReference;
    }

    public void run()
    {
        do
            try
            {
                while(cleanUp(queue.remove())) ;
                break;
            }
            catch(InterruptedException interruptedexception) { }
        while(true);
    }

    private boolean cleanUp(Reference reference)
    {
        Method finalizeReferentMethod = getFinalizeReferentMethod();
        if(finalizeReferentMethod == null)
            return false;
        do
        {
            reference.clear();
            if(reference == frqReference)
                return false;
            try
            {
                finalizeReferentMethod.invoke(reference, new Object[0]);
            }
            catch(Throwable t)
            {
                logger.log(Level.SEVERE, "Error cleaning up after reference.", t);
            }
        } while((reference = queue.poll()) != null);
        return true;
    }

    private Method getFinalizeReferentMethod()
    {
        Class finalizableReferenceClass = (Class)finalizableReferenceClassReference.get();
        if(finalizableReferenceClass == null)
            return null;
        try
        {
            return finalizableReferenceClass.getMethod("finalizeReferent", new Class[0]);
        }
        catch(NoSuchMethodException e)
        {
            throw new AssertionError(e);
        }
    }

    private static Field getInheritableThreadLocalsField()
    {
        try
        {
            Field inheritableThreadLocals = java/lang/Thread.getDeclaredField("inheritableThreadLocals");
            inheritableThreadLocals.setAccessible(true);
            return inheritableThreadLocals;
        }
        catch(Throwable t)
        {
            logger.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
        }
        return null;
    }

    private static Constructor getBigThreadConstructor()
    {
        try
        {
            return java/lang/Thread.getConstructor(new Class[] {
                java/lang/ThreadGroup, java/lang/Runnable, java/lang/String, Long.TYPE, Boolean.TYPE
            });
        }
        catch(Throwable t)
        {
            return null;
        }
    }

    private static final Logger logger = Logger.getLogger(com/google/common/base/internal/Finalizer.getName());
    private static final String FINALIZABLE_REFERENCE = "com.google.common.base.FinalizableReference";
    private final WeakReference finalizableReferenceClassReference;
    private final PhantomReference frqReference;
    private final ReferenceQueue queue;
    private static final Constructor bigThreadConstructor;
    private static final Field inheritableThreadLocals;

    static 
    {
        bigThreadConstructor = getBigThreadConstructor();
        inheritableThreadLocals = bigThreadConstructor != null ? null : getInheritableThreadLocalsField();
    }
}
