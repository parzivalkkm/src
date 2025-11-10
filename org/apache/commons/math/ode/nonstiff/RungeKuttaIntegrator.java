// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RungeKuttaIntegrator.java

package org.apache.commons.math.ode.nonstiff;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math.ode.*;
import org.apache.commons.math.ode.events.CombinedEventsManager;
import org.apache.commons.math.ode.sampling.*;

// Referenced classes of package org.apache.commons.math.ode.nonstiff:
//            RungeKuttaStepInterpolator

public abstract class RungeKuttaIntegrator extends AbstractIntegrator
{

    protected RungeKuttaIntegrator(String name, double c[], double a[][], double b[], RungeKuttaStepInterpolator prototype, double step)
    {
        super(name);
        this.c = c;
        this.a = a;
        this.b = b;
        this.prototype = prototype;
        this.step = Math.abs(step);
    }

    public double integrate(FirstOrderDifferentialEquations equations, double t0, double y0[], double t, double y[])
        throws DerivativeException, IntegratorException
    {
        sanityChecks(equations, t0, y0, t, y);
        setEquations(equations);
        resetEvaluations();
        boolean forward = t > t0;
        int stages = c.length + 1;
        if(y != y0)
            System.arraycopy(y0, 0, y, 0, y0.length);
        double yDotK[][] = new double[stages][];
        for(int i = 0; i < stages; i++)
            yDotK[i] = new double[y0.length];

        double yTmp[] = new double[y0.length];
        AbstractStepInterpolator interpolator;
        if(requiresDenseOutput() || !eventsHandlersManager.isEmpty())
        {
            RungeKuttaStepInterpolator rki = (RungeKuttaStepInterpolator)prototype.copy();
            rki.reinitialize(this, yTmp, yDotK, forward);
            interpolator = rki;
        } else
        {
            interpolator = new DummyStepInterpolator(yTmp, yDotK[stages - 1], forward);
        }
        interpolator.storeTime(t0);
        stepStart = t0;
        stepSize = forward ? step : -step;
        StepHandler handler;
        for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.reset())
            handler = (StepHandler)i$.next();

        CombinedEventsManager manager = addEndTimeChecker(t0, t, eventsHandlersManager);
        boolean lastStep = false;
        while(!lastStep) 
        {
            interpolator.shift();
            for(boolean loop = true; loop;)
            {
                computeDerivatives(stepStart, y, yDotK[0]);
                for(int k = 1; k < stages; k++)
                {
                    for(int j = 0; j < y0.length; j++)
                    {
                        double sum = a[k - 1][0] * yDotK[0][j];
                        for(int l = 1; l < k; l++)
                            sum += a[k - 1][l] * yDotK[l][j];

                        yTmp[j] = y[j] + stepSize * sum;
                    }

                    computeDerivatives(stepStart + c[k - 1] * stepSize, yTmp, yDotK[k]);
                }

                for(int j = 0; j < y0.length; j++)
                {
                    double sum = b[0] * yDotK[0][j];
                    for(int l = 1; l < stages; l++)
                        sum += b[l] * yDotK[l][j];

                    yTmp[j] = y[j] + stepSize * sum;
                }

                interpolator.storeTime(stepStart + stepSize);
                if(manager.evaluateStep(interpolator))
                {
                    double dt = manager.getEventTime() - stepStart;
                    if(Math.abs(dt) <= Math.ulp(stepStart))
                    {
                        interpolator.storeTime(stepStart);
                        System.arraycopy(y, 0, yTmp, 0, y0.length);
                        stepSize = 0.0D;
                        loop = false;
                    } else
                    {
                        stepSize = dt;
                    }
                } else
                {
                    loop = false;
                }
            }

            double nextStep = stepStart + stepSize;
            System.arraycopy(yTmp, 0, y, 0, y0.length);
            manager.stepAccepted(nextStep, y);
            lastStep = manager.stop();
            interpolator.storeTime(nextStep);
            StepHandler handler;
            for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.handleStep(interpolator, lastStep))
                handler = (StepHandler)i$.next();

            stepStart = nextStep;
            if(manager.reset(stepStart, y) && !lastStep)
                computeDerivatives(stepStart, y, yDotK[0]);
            stepSize = forward ? step : -step;
        }
        double stopTime = stepStart;
        stepStart = (0.0D / 0.0D);
        stepSize = (0.0D / 0.0D);
        return stopTime;
    }

    private final double c[];
    private final double a[][];
    private final double b[];
    private final RungeKuttaStepInterpolator prototype;
    private final double step;
}
