// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventState.java

package org.apache.commons.math3.ode.events;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.solvers.*;
import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.exception.NoBracketingException;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.ode.ExpandableStatefulODE;
import org.apache.commons.math3.ode.sampling.StepInterpolator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.events:
//            EventHandler

public class EventState
{
    private static class LocalMaxCountExceededException extends RuntimeException
    {

        public MaxCountExceededException getException()
        {
            return wrapped;
        }

        private static final long serialVersionUID = 0x1330545L;
        private final MaxCountExceededException wrapped;

        public LocalMaxCountExceededException(MaxCountExceededException exception)
        {
            wrapped = exception;
        }
    }


    public EventState(EventHandler handler, double maxCheckInterval, double convergence, int maxIterationCount, UnivariateSolver solver)
    {
        this.handler = handler;
        this.maxCheckInterval = maxCheckInterval;
        this.convergence = FastMath.abs(convergence);
        this.maxIterationCount = maxIterationCount;
        this.solver = solver;
        expandable = null;
        t0 = (0.0D / 0.0D);
        g0 = (0.0D / 0.0D);
        g0Positive = true;
        pendingEvent = false;
        pendingEventTime = (0.0D / 0.0D);
        previousEventTime = (0.0D / 0.0D);
        increasing = true;
        nextAction = EventHandler.Action.CONTINUE;
    }

    public EventHandler getEventHandler()
    {
        return handler;
    }

    public void setExpandable(ExpandableStatefulODE expandable)
    {
        this.expandable = expandable;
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

    public void reinitializeBegin(StepInterpolator interpolator)
        throws MaxCountExceededException
    {
        t0 = interpolator.getPreviousTime();
        interpolator.setInterpolatedTime(t0);
        g0 = handler.g(t0, getCompleteState(interpolator));
        if(g0 == 0.0D)
        {
            double epsilon = FastMath.max(solver.getAbsoluteAccuracy(), FastMath.abs(solver.getRelativeAccuracy() * t0));
            double tStart = t0 + 0.5D * epsilon;
            interpolator.setInterpolatedTime(tStart);
            g0 = handler.g(tStart, getCompleteState(interpolator));
        }
        g0Positive = g0 >= 0.0D;
    }

    private double[] getCompleteState(StepInterpolator interpolator)
    {
        double complete[] = new double[expandable.getTotalDimension()];
        expandable.getPrimaryMapper().insertEquationData(interpolator.getInterpolatedState(), complete);
        int index = 0;
        EquationsMapper arr$[] = expandable.getSecondaryMappers();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            EquationsMapper secondary = arr$[i$];
            secondary.insertEquationData(interpolator.getInterpolatedSecondaryState(index++), complete);
        }

        return complete;
    }

    public boolean evaluateStep(final StepInterpolator interpolator)
        throws MaxCountExceededException, NoBracketingException
    {
        double dt;
        int n;
        double h;
        UnivariateFunction f;
        double ta;
        double ga;
        int i;
        double tb;
        double gb;
        try
        {
            forward = interpolator.isForward();
            double t1 = interpolator.getCurrentTime();
            dt = t1 - t0;
            if(FastMath.abs(dt) < convergence)
                return false;
        }
        catch(LocalMaxCountExceededException lmcee)
        {
            throw lmcee.getException();
        }
        n = FastMath.max(1, (int)FastMath.ceil(FastMath.abs(dt) / maxCheckInterval));
        h = dt / (double)n;
        f = new UnivariateFunction() {

            public double value(double t)
                throws LocalMaxCountExceededException
            {
                try
                {
                    interpolator.setInterpolatedTime(t);
                    return handler.g(t, getCompleteState(interpolator));
                }
                catch(MaxCountExceededException mcee)
                {
                    throw new LocalMaxCountExceededException(mcee);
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
        ta = t0;
        ga = g0;
        i = 0;
_L3:
        if(i >= n)
            break MISSING_BLOCK_LABEL_588;
        tb = t0 + (double)(i + 1) * h;
        interpolator.setInterpolatedTime(tb);
        gb = handler.g(tb, getCompleteState(interpolator));
        if(!(g0Positive ^ (gb >= 0.0D))) goto _L2; else goto _L1
_L1:
        increasing = gb >= ga;
        double root;
        if(solver instanceof BracketedUnivariateSolver)
        {
            BracketedUnivariateSolver bracketing = (BracketedUnivariateSolver)solver;
            root = forward ? bracketing.solve(maxIterationCount, f, ta, tb, AllowedSolution.RIGHT_SIDE) : bracketing.solve(maxIterationCount, f, tb, ta, AllowedSolution.LEFT_SIDE);
        } else
        {
            double baseRoot = forward ? solver.solve(maxIterationCount, f, ta, tb) : solver.solve(maxIterationCount, f, tb, ta);
            int remainingEval = maxIterationCount - solver.getEvaluations();
            BracketedUnivariateSolver bracketing = new PegasusSolver(solver.getRelativeAccuracy(), solver.getAbsoluteAccuracy());
            root = forward ? UnivariateSolverUtils.forceSide(remainingEval, f, bracketing, baseRoot, ta, tb, AllowedSolution.RIGHT_SIDE) : UnivariateSolverUtils.forceSide(remainingEval, f, bracketing, baseRoot, tb, ta, AllowedSolution.LEFT_SIDE);
        }
        if(!Double.isNaN(previousEventTime) && FastMath.abs(root - ta) <= convergence && FastMath.abs(root - previousEventTime) <= convergence)
        {
            do
            {
                ta = forward ? ta + convergence : ta - convergence;
                ga = f.value(ta);
            } while(g0Positive ^ (ga >= 0.0D) && forward ^ (ta >= tb));
            i--;
            break MISSING_BLOCK_LABEL_582;
        }
        if(Double.isNaN(previousEventTime) || FastMath.abs(previousEventTime - root) > convergence)
        {
            pendingEventTime = root;
            pendingEvent = true;
            return true;
        }
        ta = tb;
        ga = gb;
        break MISSING_BLOCK_LABEL_582;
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
        return pendingEvent ? pendingEventTime : forward ? (1.0D / 0.0D) : (-1.0D / 0.0D);
    }

    public void stepAccepted(double t, double y[])
    {
        t0 = t;
        g0 = handler.g(t, y);
        if(pendingEvent && FastMath.abs(pendingEventTime - t) <= convergence)
        {
            previousEventTime = t;
            g0Positive = increasing;
            nextAction = handler.eventOccurred(t, y, !(increasing ^ forward));
        } else
        {
            g0Positive = g0 >= 0.0D;
            nextAction = EventHandler.Action.CONTINUE;
        }
    }

    public boolean stop()
    {
        return nextAction == EventHandler.Action.STOP;
    }

    public boolean reset(double t, double y[])
    {
        if(!pendingEvent || FastMath.abs(pendingEventTime - t) > convergence)
            return false;
        if(nextAction == EventHandler.Action.RESET_STATE)
            handler.resetState(t, y);
        pendingEvent = false;
        pendingEventTime = (0.0D / 0.0D);
        return nextAction == EventHandler.Action.RESET_STATE || nextAction == EventHandler.Action.RESET_DERIVATIVES;
    }

    private final EventHandler handler;
    private final double maxCheckInterval;
    private final double convergence;
    private final int maxIterationCount;
    private ExpandableStatefulODE expandable;
    private double t0;
    private double g0;
    private boolean g0Positive;
    private boolean pendingEvent;
    private double pendingEventTime;
    private double previousEventTime;
    private boolean forward;
    private boolean increasing;
    private EventHandler.Action nextAction;
    private final UnivariateSolver solver;


}
