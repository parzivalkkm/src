// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Closer.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.io:
//            Closeables

public final class Closer
    implements Closeable
{
    static final class SuppressingSuppressor
        implements Suppressor
    {

        static boolean isAvailable()
        {
            return addSuppressed != null;
        }

        private static Method getAddSuppressed()
        {
            try
            {
                return java/lang/Throwable.getMethod("addSuppressed", new Class[] {
                    java/lang/Throwable
                });
            }
            catch(Throwable e)
            {
                return null;
            }
        }

        public void suppress(Closeable closeable, Throwable thrown, Throwable suppressed)
        {
            if(thrown == suppressed)
                return;
            try
            {
                addSuppressed.invoke(thrown, new Object[] {
                    suppressed
                });
            }
            catch(Throwable e)
            {
                LoggingSuppressor.INSTANCE.suppress(closeable, thrown, suppressed);
            }
        }

        static final SuppressingSuppressor INSTANCE = new SuppressingSuppressor();
        static final Method addSuppressed = getAddSuppressed();


        SuppressingSuppressor()
        {
        }
    }

    static final class LoggingSuppressor
        implements Suppressor
    {

        public void suppress(Closeable closeable, Throwable thrown, Throwable suppressed)
        {
            Closeables.logger.log(Level.WARNING, (new StringBuilder()).append("Suppressing exception thrown when closing ").append(closeable).toString(), suppressed);
        }

        static final LoggingSuppressor INSTANCE = new LoggingSuppressor();


        LoggingSuppressor()
        {
        }
    }

    static interface Suppressor
    {

        public abstract void suppress(Closeable closeable, Throwable throwable, Throwable throwable1);
    }


    public static Closer create()
    {
        return new Closer(SUPPRESSOR);
    }

    Closer(Suppressor suppressor)
    {
        this.suppressor = (Suppressor)Preconditions.checkNotNull(suppressor);
    }

    public Closeable register(Closeable closeable)
    {
        if(closeable != null)
            stack.addFirst(closeable);
        return closeable;
    }

    public RuntimeException rethrow(Throwable e)
        throws IOException
    {
        Preconditions.checkNotNull(e);
        thrown = e;
        Throwables.propagateIfPossible(e, java/io/IOException);
        throw new RuntimeException(e);
    }

    public RuntimeException rethrow(Throwable e, Class declaredType)
        throws IOException, Exception
    {
        Preconditions.checkNotNull(e);
        thrown = e;
        Throwables.propagateIfPossible(e, java/io/IOException);
        Throwables.propagateIfPossible(e, declaredType);
        throw new RuntimeException(e);
    }

    public RuntimeException rethrow(Throwable e, Class declaredType1, Class declaredType2)
        throws IOException, Exception, Exception
    {
        Preconditions.checkNotNull(e);
        thrown = e;
        Throwables.propagateIfPossible(e, java/io/IOException);
        Throwables.propagateIfPossible(e, declaredType1, declaredType2);
        throw new RuntimeException(e);
    }

    public void close()
        throws IOException
    {
        Throwable throwable = thrown;
        while(!stack.isEmpty()) 
        {
            Closeable closeable = (Closeable)stack.removeFirst();
            try
            {
                closeable.close();
            }
            catch(Throwable e)
            {
                if(throwable == null)
                    throwable = e;
                else
                    suppressor.suppress(closeable, throwable, e);
            }
        }
        if(thrown == null && throwable != null)
        {
            Throwables.propagateIfPossible(throwable, java/io/IOException);
            throw new AssertionError(throwable);
        } else
        {
            return;
        }
    }

    private static final Suppressor SUPPRESSOR;
    final Suppressor suppressor;
    private final Deque stack = new ArrayDeque(4);
    private Throwable thrown;

    static 
    {
        SUPPRESSOR = ((Suppressor) (SuppressingSuppressor.isAvailable() ? ((Suppressor) (SuppressingSuppressor.INSTANCE)) : ((Suppressor) (LoggingSuppressor.INSTANCE))));
    }
}
