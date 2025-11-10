// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SharedCloseable.java

package soot.util;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

public final class SharedCloseable
    implements AutoCloseable
{

    public SharedCloseable(Closeable resource)
    {
        numRefs = 1L;
        this.resource = resource;
    }

    public SharedCloseable acquire()
    {
        long oldCount = NUM_REFS_UPDATER.getAndIncrement(this);
        if(oldCount <= 0L)
        {
            NUM_REFS_UPDATER.getAndDecrement(this);
            throw new IllegalStateException("Already closed");
        } else
        {
            return this;
        }
    }

    public boolean release()
    {
        long newCount = NUM_REFS_UPDATER.decrementAndGet(this);
        if(newCount == 0L)
        {
            try
            {
                resource.close();
            }
            catch(IOException ioexception) { }
            return true;
        }
        if(newCount < 0L)
            throw new IllegalStateException("Already closed");
        else
            return false;
    }

    public Closeable get()
    {
        return resource;
    }

    public void close()
    {
        release();
    }

    private static final AtomicLongFieldUpdater NUM_REFS_UPDATER = AtomicLongFieldUpdater.newUpdater(soot/util/SharedCloseable, "numRefs");
    private volatile long numRefs;
    private final Closeable resource;

}
