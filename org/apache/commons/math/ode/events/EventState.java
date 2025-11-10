// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventState.java

package org.apache.commons.math.ode.events;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;
import org.apache.commons.math.analysis.solvers.BrentSolver;
import org.apache.commons.math.ode.DerivativeException;
import org.apache.commons.math.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math.ode.events:
//            EventException, EventHandler

public class EventState
{

    public EventState(EventHandler handler, double maxCheckInterval, double convergence, int maxIterationCount)
    {
        this.handler = handler;
        this.maxCheckInterval = maxCheckInterval;
        this.convergence = Math.abs(convergence);
        this.maxIterationCount = maxIterationCount;
        t0 = (0.0D / 0.0D);
        g0 = (0.0D / 0.0D);
        g0Positive = true;
        pendingEvent = false;
        pendingEventTime = (0.0D / 0.0D);
        previousEventTime = (0.0D / 0.0D);
        increasing = true;
        nextAction = 3;
    }

    public EventHandler getEventHandler()
    {
        return handler;
    }

    public double getMaxCheckInterval()
    {
        return maxCheckInterval;
    }

    public double getConvergence()
    {
        return convergence;
    }

    public int getMaxIterationCount()
    {
        return maxIterationCount;
    }

    public void reinitializeBegin(double tStart, double yStart[])
        throws EventException
    {
        t0 = tStart;
        g0 = handler.g(tStart, yStart);
        g0Positive = g0 >= 0.0D;
    }

    public boolean evaluateStep(final StepInterpolator interpolator)
        throws DerivativeException, EventException, ConvergenceException
    {
        double t1;
        int n;
        double h;
        double ta;
        double ga;
        double tb;
        int i;
        forward = interpolator.isForward();
        t1 = interpolator.getCurrentTime();
        n = Math.max(1, (int)Math.ceil(Math.abs(t1 - t0) / maxCheckInterval));
        h = (t1 - t0) / (double)n;
        ta = t0;
        ga = g0;
        tb = t0 + (interpolator.isForward() ? convergence : -convergence);
        i = 0;
_L3:
        double gb;
        if(i >= n)
            break MISSING_BLOCK_LABEL_483;
        tb += h;
        interpolator.setInterpolatedTime(tb);
        gb = handler.g(tb, interpolator.getInterpolatedState());
        if(!(g0Positive ^ (gb >= 0.0D))) goto _L2; else goto _L1
_L1:
        if(ga * gb > 0.0D)
        {
            double epsilon = (forward ? 0.25D : -0.25D) * convergence;
            for(int k = 0; k < 4 && ga * gb > 0.0D; k++)
            {
                ta += epsilon;
                interpolator.setInterpolatedTime(ta);
                ga = handler.g(ta, interpolator.getInterpolatedState());
            }

            if(ga * gb > 0.0D)
                throw MathRuntimeException.createInternalError(null);
        }
        increasing = gb >= ga;
        UnivariateRealFunction f = new UnivariateRealFunction() {

            public double value(double t)
                throws FunctionEvaluationException
            {
                try
                {
                    interpolator.setInterpolatedTime(t);
                    return handler.g(t, interpolator.getInterpolatedState());
                }
                catch(DerivativeException e)
                {
                    throw new FunctionEvaluationException(e, t);
                }
                catch(EventException e)
                {
                    throw new FunctionEvaluationException(e, t);
                }
            }

            final StepInterpolator val$interpolator;
            final EventState this$0;

            
            {
                this$0 = EventState.this;
                interpolator = stepinterpolator;
                super();
            }
        }
;
        BrentSolver solver = new BrentSolver();
        solver.setAbsoluteAccuracy(convergence);
        solver.setMaximalIterationCount(maxIterationCount);
        double root = ta > tb ? solver.solve(f, tb, ta) : solver.solve(f, ta, tb);
        if(Math.abs(root - ta) <= convergence && Math.abs(root - previousEventTime) <= convergence)
        {
            ta = tb;
            ga = gb;
            break MISSING_BLOCK_LABEL_477;
        }
        if(!Double.isNaN(previousEventTime) && Math.abs(previousEventTime - root) <= convergence)
            break MISSING_BLOCK_LABEL_477;
        pendingEventTime = root;
        if(pendingEvent && Math.abs(t1 - pendingEventTime) <= convergence)
            return false;
        try
        {
            pendingEvent = true;
            return true;
        }
        catch(FunctionEvaluationException e)
        {
            Throwable cause = e.getCause();
            if(cause != null && (cause instanceof DerivativeException))
                throw (DerivativeException)cause;
            if(cause != null && (cause instanceof EventException))
                throw (EventException)cause;
            else
                throw new EventException(e);
        }
_L2:
        ta = tb;
        ga = gb;
        i++;
          goto _L3
        pendingEvent = false;
        pendingEventTime = (0.0D / 0.0D);
        return false;
    }

    public double getEventTime()
    {
        return pendingEventTime;
    }

    public void stepAccepted(double t, double y[])
        throws EventException
    {
        t0 = t;
        g0 = handler.g(t, y);
        if(pendingEvent)
        {
            previousEventTime = t;
            g0Positive = increasing;
            nextAction = handler.eventOccurred(t, y, !(increasing ^ forward));
        } else
        {
            g0Positive = g0 >= 0.0D;
            nextAction = 3;
        }
    }

    public boolean stop()
    {
        return nextAction == 0;
    }

    public boolean reset(double t, double y[])
        throws EventException
    {
        if(!pendingEvent)
            return false;
        if(nextAction == 1)
            handler.resetState(t, y);
        pendingEvent = false;
        pendingEventTime = (0.0D / 0.0D);
        return nextAction == 1 || nextAction == 2;
    }

    private final EventHandler handler;
    private final double maxCheckInterval;
    private final double convergence;
    private final int maxIterationCount;
    private double t0;
    private double g0;
    private boolean g0Positive;
    private boolean pendingEvent;
    private double pendingEventTime;
    private double previousEventTime;
    private boolean forward;
    private boolean increasing;
    private int nextAction;

}
