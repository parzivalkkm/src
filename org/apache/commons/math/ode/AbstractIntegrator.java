// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIntegrator.java

package org.apache.commons.math.ode;

import java.util.*;
import org.apache.commons.math.MaxEvaluationsExceededException;
import org.apache.commons.math.ode.events.CombinedEventsManager;
import org.apache.commons.math.ode.events.EventHandler;
import org.apache.commons.math.ode.events.EventState;
import org.apache.commons.math.ode.sampling.StepHandler;

// Referenced classes of package org.apache.commons.math.ode:
//            DerivativeException, IntegratorException, FirstOrderIntegrator, FirstOrderDifferentialEquations

public abstract class AbstractIntegrator
    implements FirstOrderIntegrator
{
    private static class EndTimeChecker
        implements EventHandler
    {

        public int eventOccurred(double t, double y[], boolean flag)
        {
            return 0;
        }

        public double g(double t, double y[])
        {
            return t - endTime;
        }

        public void resetState(double d, double ad[])
        {
        }

        private final double endTime;

        public EndTimeChecker(double endTime)
        {
            this.endTime = endTime;
        }
    }


    public AbstractIntegrator(String name)
    {
        this.name = name;
        stepHandlers = new ArrayList();
        stepStart = (0.0D / 0.0D);
        stepSize = (0.0D / 0.0D);
        eventsHandlersManager = new CombinedEventsManager();
        setMaxEvaluations(-1);
        resetEvaluations();
    }

    protected AbstractIntegrator()
    {
        this(null);
    }

    public String getName()
    {
        return name;
    }

    public void addStepHandler(StepHandler handler)
    {
        stepHandlers.add(handler);
    }

    public Collection getStepHandlers()
    {
        return Collections.unmodifiableCollection(stepHandlers);
    }

    public void clearStepHandlers()
    {
        stepHandlers.clear();
    }

    public void addEventHandler(EventHandler function, double maxCheckInterval, double convergence, int maxIterationCount)
    {
        eventsHandlersManager.addEventHandler(function, maxCheckInterval, convergence, maxIterationCount);
    }

    public Collection getEventHandlers()
    {
        return eventsHandlersManager.getEventsHandlers();
    }

    public void clearEventHandlers()
    {
        eventsHandlersManager.clearEventsHandlers();
    }

    protected boolean requiresDenseOutput()
    {
        for(Iterator i$ = stepHandlers.iterator(); i$.hasNext();)
        {
            StepHandler handler = (StepHandler)i$.next();
            if(handler.requiresDenseOutput())
                return true;
        }

        return false;
    }

    public double getCurrentStepStart()
    {
        return stepStart;
    }

    public double getCurrentSignedStepsize()
    {
        return stepSize;
    }

    public void setMaxEvaluations(int maxEvaluations)
    {
        this.maxEvaluations = maxEvaluations >= 0 ? maxEvaluations : 0x7fffffff;
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
    }

    public int getEvaluations()
    {
        return evaluations;
    }

    protected void resetEvaluations()
    {
        evaluations = 0;
    }

    protected void setEquations(FirstOrderDifferentialEquations equations)
    {
        this.equations = equations;
    }

    public void computeDerivatives(double t, double y[], double yDot[])
        throws DerivativeException
    {
        if(++evaluations > maxEvaluations)
        {
            throw new DerivativeException(new MaxEvaluationsExceededException(maxEvaluations));
        } else
        {
            equations.computeDerivatives(t, y, yDot);
            return;
        }
    }

    protected void sanityChecks(FirstOrderDifferentialEquations ode, double t0, double y0[], double t, double y[])
        throws IntegratorException
    {
        if(ode.getDimension() != y0.length)
            throw new IntegratorException("dimensions mismatch: ODE problem has dimension {0}, initial state vector has dimension {1}", new Object[] {
                Integer.valueOf(ode.getDimension()), Integer.valueOf(y0.length)
            });
        if(ode.getDimension() != y.length)
            throw new IntegratorException("dimensions mismatch: ODE problem has dimension {0}, final state vector has dimension {1}", new Object[] {
                Integer.valueOf(ode.getDimension()), Integer.valueOf(y.length)
            });
        if(Math.abs(t - t0) <= 9.9999999999999998E-013D * Math.max(Math.abs(t0), Math.abs(t)))
            throw new IntegratorException("too small integration interval: length = {0}", new Object[] {
                Double.valueOf(Math.abs(t - t0))
            });
        else
            return;
    }

    protected CombinedEventsManager addEndTimeChecker(double startTime, double endTime, CombinedEventsManager manager)
    {
        CombinedEventsManager newManager = new CombinedEventsManager();
        EventState state;
        for(Iterator i$ = manager.getEventsStates().iterator(); i$.hasNext(); newManager.addEventHandler(state.getEventHandler(), state.getMaxCheckInterval(), state.getConvergence(), state.getMaxIterationCount()))
            state = (EventState)i$.next();

        newManager.addEventHandler(new EndTimeChecker(endTime), (1.0D / 0.0D), Math.ulp(Math.max(Math.abs(startTime), Math.abs(endTime))), 100);
        return newManager;
    }

    protected Collection stepHandlers;
    protected double stepStart;
    protected double stepSize;
    protected CombinedEventsManager eventsHandlersManager;
    private final String name;
    private int maxEvaluations;
    private int evaluations;
    private transient FirstOrderDifferentialEquations equations;
}
