// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterationManager.java

package org.apache.commons.math3.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.math3.exception.MaxCountExceededException;

// Referenced classes of package org.apache.commons.math3.util:
//            Incrementor, IterationListener, IterationEvent

public class IterationManager
{

    public IterationManager(int maxIterations)
    {
        iterations = new Incrementor(maxIterations);
        listeners = new CopyOnWriteArrayList();
    }

    public IterationManager(int maxIterations, Incrementor.MaxCountExceededCallback callBack)
    {
        iterations = new Incrementor(maxIterations, callBack);
        listeners = new CopyOnWriteArrayList();
    }

    public void addIterationListener(IterationListener listener)
    {
        listeners.add(listener);
    }

    public void fireInitializationEvent(IterationEvent e)
    {
        IterationListener l;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); l.initializationPerformed(e))
            l = (IterationListener)i$.next();

    }

    public void fireIterationPerformedEvent(IterationEvent e)
    {
        IterationListener l;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); l.iterationPerformed(e))
            l = (IterationListener)i$.next();

    }

    public void fireIterationStartedEvent(IterationEvent e)
    {
        IterationListener l;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); l.iterationStarted(e))
            l = (IterationListener)i$.next();

    }

    public void fireTerminationEvent(IterationEvent e)
    {
        IterationListener l;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); l.terminationPerformed(e))
            l = (IterationListener)i$.next();

    }

    public int getIterations()
    {
        return iterations.getCount();
    }

    public int getMaxIterations()
    {
        return iterations.getMaximalCount();
    }

    public void incrementIterationCount()
        throws MaxCountExceededException
    {
        iterations.incrementCount();
    }

    public void removeIterationListener(IterationListener listener)
    {
        listeners.remove(listener);
    }

    public void resetIterationCount()
    {
        iterations.resetCount();
    }

    private final Incrementor iterations;
    private final Collection listeners;
}
