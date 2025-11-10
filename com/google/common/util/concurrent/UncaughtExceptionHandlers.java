// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UncaughtExceptionHandlers.java

package com.google.common.util.concurrent;

import java.io.PrintStream;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class UncaughtExceptionHandlers
{
    static final class Exiter
        implements Thread.UncaughtExceptionHandler
    {

        public void uncaughtException(Thread t, Throwable e)
        {
            logger.log(Level.SEVERE, String.format(Locale.ROOT, "Caught an exception in %s.  Shutting down.", new Object[] {
                t
            }), e);
            runtime.exit(1);
            break MISSING_BLOCK_LABEL_82;
            Throwable errorInLogging;
            errorInLogging;
            System.err.println(e.getMessage());
            System.err.println(errorInLogging.getMessage());
            runtime.exit(1);
            break MISSING_BLOCK_LABEL_82;
            Exception exception;
            exception;
            runtime.exit(1);
            throw exception;
        }

        private static final Logger logger = Logger.getLogger(com/google/common/util/concurrent/UncaughtExceptionHandlers$Exiter.getName());
        private final Runtime runtime;


        Exiter(Runtime runtime)
        {
            this.runtime = runtime;
        }
    }


    private UncaughtExceptionHandlers()
    {
    }

    public static Thread.UncaughtExceptionHandler systemExit()
    {
        return new Exiter(Runtime.getRuntime());
    }
}
