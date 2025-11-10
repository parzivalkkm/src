// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinedEventsManager.java

package org.apache.commons.math.ode.events;

import java.util.*;
import org.apache.commons.math.ConvergenceException;
import org.apache.commons.math.ode.DerivativeException;
import org.apache.commons.math.ode.IntegratorException;
import org.apache.commons.math.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math.ode.events:
//            EventState, EventException, EventHandler

public class CombinedEventsManager
{

    public CombinedEventsManager()
    {
        first = null;
        initialized = false;
    }

    public void addEventHandler(EventHandler handler, double maxCheckInterval, double convergence, int maxIterationCount)
    {
        states.add(new EventState(handler, maxCheckInterval, convergence, maxIterationCount));
    }

    public Collection getEventsHandlers()
    {
        List list = new ArrayList();
        EventState state;
        for(Iterator i$ = states.iterator(); i$.hasNext(); list.add(state.getEventHandler()))
            state = (EventState)i$.next();

        return Collections.unmodifiableCollection(list);
    }

    public void clearEventsHandlers()
    {
        states.clear();
    }

    public Collection getEventsStates()
    {
        return states;
    }

    public boolean isEmpty()
    {
        return states.isEmpty();
    }

    public boolean evaluateStep(StepInterpolator interpolator)
        throws DerivativeException, IntegratorException
    {
        Iterator i$;
        try
        {
            first = null;
            if(states.isEmpty())
                return false;
        }
        catch(EventException se)
        {
            throw new IntegratorException(se);
        }
        catch(ConvergenceException ce)
        {
            throw new IntegratorException(ce);
        }
        if(!initialized)
        {
            double t0 = interpolator.getPreviousTime();
            interpolator.setInterpolatedTime(t0);
            double y[] = interpolator.getInterpolatedState();
            EventState state;
            for(Iterator i$ = states.iterator(); i$.hasNext(); state.reinitializeBegin(t0, y))
                state = (EventState)i$.next();

            initialized = true;
        }
        i$ = states.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            EventState state = (EventState)i$.next();
            if(state.evaluateStep(interpolator))
                if(first == null)
                    first = state;
                else
                if(interpolator.isForward())
                {
                    if(state.getEventTime() < first.getEventTime())
                        first = state;
                } else
                if(state.getEventTime() > first.getEventTime())
                    first = state;
        } while(true);
        return first != null;
    }

    public double getEventTime()
    {
        return first != null ? first.getEventTime() : (0.0D / 0.0D);
    }

    public void stepAccepted(double t, double y[])
        throws IntegratorException
    {
        try
        {
            EventState state;
            for(Iterator i$ = states.iterator(); i$.hasNext(); state.stepAccepted(t, y))
                state = (EventState)i$.next();

        }
        catch(EventException se)
        {
            throw new IntegratorException(se);
        }
    }

    public boolean stop()
    {
        for(Iterator i$ = states.iterator(); i$.hasNext();)
        {
            EventState state = (EventState)i$.next();
            if(state.stop())
                return true;
        }

        return false;
    }

    public boolean reset(double t, double y[])
        throws IntegratorException
    {
        try
        {
            boolean resetDerivatives = false;
            Iterator i$ = states.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                EventState state = (EventState)i$.next();
                if(state.reset(t, y))
                    resetDerivatives = true;
            } while(true);
            return resetDerivatives;
        }
        catch(EventException se)
        {
            throw new IntegratorException(se);
        }
    }

    private final List states = new ArrayList();
    private EventState first;
    private boolean initialized;
}
