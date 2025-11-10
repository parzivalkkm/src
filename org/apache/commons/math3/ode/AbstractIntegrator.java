// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIntegrator.java

package org.apache.commons.math3.ode;

import java.util.*;
import org.apache.commons.math3.analysis.solvers.BracketingNthOrderBrentSolver;
import org.apache.commons.math3.analysis.solvers.UnivariateSolver;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.ode.events.EventHandler;
import org.apache.commons.math3.ode.events.EventState;
import org.apache.commons.math3.ode.sampling.AbstractStepInterpolator;
import org.apache.commons.math3.ode.sampling.StepHandler;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.ode:
//            ExpandableStatefulODE, FirstOrderIntegrator, FirstOrderDifferentialEquations, EquationsMapper

public abstract class AbstractIntegrator
    implements FirstOrderIntegrator
{

    public AbstractIntegrator(String name)
    {
        this.name = name;
        stepHandlers = new ArrayList();
        stepStart = (0.0D / 0.0D);
        stepSize = (0.0D / 0.0D);
        eventsStates = new ArrayList();
        statesInitialized = false;
        evaluations = new Incrementor();
        setMaxEvaluations(-1);
        evaluations.resetCount();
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

    public void addEventHandler(EventHandler handler, double maxCheckInterval, double convergence, int maxIterationCount)
    {
        addEventHandler(handler, maxCheckInterval, convergence, maxIterationCount, ((UnivariateSolver) (new BracketingNthOrderBrentSolver(convergence, 5))));
    }

    public void addEventHandler(EventHandler handler, double maxCheckInterval, double convergence, int maxIterationCount, UnivariateSolver solver)
    {
        eventsStates.add(new EventState(handler, maxCheckInterval, convergence, maxIterationCount, solver));
    }

    public Collection getEventHandlers()
    {
        List list = new ArrayList(eventsStates.size());
        EventState state;
        for(Iterator i$ = eventsStates.iterator(); i$.hasNext(); list.add(state.getEventHandler()))
            state = (EventState)i$.next();

        return Collections.unmodifiableCollection(list);
    }

    public void clearEventHandlers()
    {
        eventsStates.clear();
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
        evaluations.setMaximalCount(maxEvaluations >= 0 ? maxEvaluations : 0x7fffffff);
    }

    public int getMaxEvaluations()
    {
        return evaluations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    protected void initIntegration(double t0, double y0[], double t)
    {
        evaluations.resetCount();
        EventState state;
        for(Iterator i$ = eventsStates.iterator(); i$.hasNext(); state.getEventHandler().init(t0, y0, t))
        {
            state = (EventState)i$.next();
            state.setExpandable(expandable);
        }

        StepHandler handler;
        for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.init(t0, y0, t))
            handler = (StepHandler)i$.next();

        setStateInitialized(false);
    }

    protected void setEquations(ExpandableStatefulODE equations)
    {
        expandable = equations;
    }

    protected ExpandableStatefulODE getExpandable()
    {
        return expandable;
    }

    protected Incrementor getEvaluationsCounter()
    {
        return evaluations;
    }

    public double integrate(FirstOrderDifferentialEquations equations, double t0, double y0[], double t, double y[])
        throws DimensionMismatchException, NumberIsTooSmallException, MaxCountExceededException, NoBracketingException
    {
        if(y0.length != equations.getDimension())
            throw new DimensionMismatchException(y0.length, equations.getDimension());
        if(y.length != equations.getDimension())
        {
            throw new DimensionMismatchException(y.length, equations.getDimension());
        } else
        {
            ExpandableStatefulODE expandableODE = new ExpandableStatefulODE(equations);
            expandableODE.setTime(t0);
            expandableODE.setPrimaryState(y0);
            integrate(expandableODE, t);
            System.arraycopy(expandableODE.getPrimaryState(), 0, y, 0, y.length);
            return expandableODE.getTime();
        }
    }

    public abstract void integrate(ExpandableStatefulODE expandablestatefulode, double d)
        throws NumberIsTooSmallException, DimensionMismatchException, MaxCountExceededException, NoBracketingException;

    public void computeDerivatives(double t, double y[], double yDot[])
        throws MaxCountExceededException, DimensionMismatchException
    {
        evaluations.incrementCount();
        expandable.computeDerivatives(t, y, yDot);
    }

    protected void setStateInitialized(boolean stateInitialized)
    {
        statesInitialized = stateInitialized;
    }

    protected double acceptStep(AbstractStepInterpolator interpolator, double y[], double yDot[], double tEnd)
        throws MaxCountExceededException, DimensionMismatchException, NoBracketingException
    {
        double previousT = interpolator.getGlobalPreviousTime();
        double currentT = interpolator.getGlobalCurrentTime();
        if(!statesInitialized)
        {
            EventState state;
            for(Iterator i$ = eventsStates.iterator(); i$.hasNext(); state.reinitializeBegin(interpolator))
                state = (EventState)i$.next();

            statesInitialized = true;
        }
        final int orderingSign = interpolator.isForward() ? 1 : -1;
        SortedSet occurringEvents = new TreeSet(new Comparator() {

            public int compare(EventState es0, EventState es1)
            {
                return orderingSign * Double.compare(es0.getEventTime(), es1.getEventTime());
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((EventState)x0, (EventState)x1);
            }

            final int val$orderingSign;
            final AbstractIntegrator this$0;

            
            {
                this$0 = AbstractIntegrator.this;
                orderingSign = i;
                super();
            }
        }
);
        Iterator i$ = eventsStates.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            EventState state = (EventState)i$.next();
            if(state.evaluateStep(interpolator))
                occurringEvents.add(state);
        } while(true);
        do
        {
            if(occurringEvents.isEmpty())
                break;
            Iterator iterator = occurringEvents.iterator();
            EventState currentEvent = (EventState)iterator.next();
            iterator.remove();
            double eventT = currentEvent.getEventTime();
            interpolator.setSoftPreviousTime(previousT);
            interpolator.setSoftCurrentTime(eventT);
            interpolator.setInterpolatedTime(eventT);
            double eventYComplete[] = new double[y.length];
            expandable.getPrimaryMapper().insertEquationData(interpolator.getInterpolatedState(), eventYComplete);
            int index = 0;
            EquationsMapper arr$[] = expandable.getSecondaryMappers();
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                EquationsMapper secondary = arr$[i$];
                secondary.insertEquationData(interpolator.getInterpolatedSecondaryState(index++), eventYComplete);
            }

            for(Iterator i$ = eventsStates.iterator(); i$.hasNext();)
            {
                EventState state = (EventState)i$.next();
                state.stepAccepted(eventT, eventYComplete);
                isLastStep = isLastStep || state.stop();
            }

            StepHandler handler;
            for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.handleStep(interpolator, isLastStep))
                handler = (StepHandler)i$.next();

            if(isLastStep)
            {
                System.arraycopy(eventYComplete, 0, y, 0, y.length);
                return eventT;
            }
            boolean needReset = false;
            for(Iterator i$ = eventsStates.iterator(); i$.hasNext();)
            {
                EventState state = (EventState)i$.next();
                needReset = needReset || state.reset(eventT, eventYComplete);
            }

            if(needReset)
            {
                interpolator.setInterpolatedTime(eventT);
                System.arraycopy(eventYComplete, 0, y, 0, y.length);
                computeDerivatives(eventT, y, yDot);
                resetOccurred = true;
                return eventT;
            }
            previousT = eventT;
            interpolator.setSoftPreviousTime(eventT);
            interpolator.setSoftCurrentTime(currentT);
            if(currentEvent.evaluateStep(interpolator))
                occurringEvents.add(currentEvent);
        } while(true);
        interpolator.setInterpolatedTime(currentT);
        double currentY[] = new double[y.length];
        expandable.getPrimaryMapper().insertEquationData(interpolator.getInterpolatedState(), currentY);
        int index = 0;
        EquationsMapper arr$[] = expandable.getSecondaryMappers();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            EquationsMapper secondary = arr$[i$];
            secondary.insertEquationData(interpolator.getInterpolatedSecondaryState(index++), currentY);
        }

        for(Iterator i$ = eventsStates.iterator(); i$.hasNext();)
        {
            EventState state = (EventState)i$.next();
            state.stepAccepted(currentT, currentY);
            isLastStep = isLastStep || state.stop();
        }

        isLastStep = isLastStep || Precision.equals(currentT, tEnd, 1);
        StepHandler handler;
        for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.handleStep(interpolator, isLastStep))
            handler = (StepHandler)i$.next();

        return currentT;
    }

    protected void sanityChecks(ExpandableStatefulODE equations, double t)
        throws NumberIsTooSmallException, DimensionMismatchException
    {
        double threshold = 1000D * FastMath.ulp(FastMath.max(FastMath.abs(equations.getTime()), FastMath.abs(t)));
        double dt = FastMath.abs(equations.getTime() - t);
        if(dt <= threshold)
            throw new NumberIsTooSmallException(LocalizedFormats.TOO_SMALL_INTEGRATION_INTERVAL, Double.valueOf(dt), Double.valueOf(threshold), false);
        else
            return;
    }

    protected Collection stepHandlers;
    protected double stepStart;
    protected double stepSize;
    protected boolean isLastStep;
    protected boolean resetOccurred;
    private Collection eventsStates;
    private boolean statesInitialized;
    private final String name;
    private Incrementor evaluations;
    private transient ExpandableStatefulODE expandable;
}
