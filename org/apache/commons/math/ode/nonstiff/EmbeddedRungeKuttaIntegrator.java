// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmbeddedRungeKuttaIntegrator.java

package org.apache.commons.math.ode.nonstiff;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math.ode.*;
import org.apache.commons.math.ode.events.CombinedEventsManager;
import org.apache.commons.math.ode.sampling.*;

// Referenced classes of package org.apache.commons.math.ode.nonstiff:
//            AdaptiveStepsizeIntegrator, RungeKuttaStepInterpolator

public abstract class EmbeddedRungeKuttaIntegrator extends AdaptiveStepsizeIntegrator
{

    protected EmbeddedRungeKuttaIntegrator(String name, boolean fsal, double c[], double a[][], double b[], RungeKuttaStepInterpolator prototype, double minStep, double maxStep, double scalAbsoluteTolerance, double scalRelativeTolerance)
    {
        super(name, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
        this.fsal = fsal;
        this.c = c;
        this.a = a;
        this.b = b;
        this.prototype = prototype;
        exp = -1D / (double)getOrder();
        setSafety(0.90000000000000002D);
        setMinReduction(0.20000000000000001D);
        setMaxGrowth(10D);
    }

    protected EmbeddedRungeKuttaIntegrator(String name, boolean fsal, double c[], double a[][], double b[], RungeKuttaStepInterpolator prototype, double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
    {
        super(name, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
        this.fsal = fsal;
        this.c = c;
        this.a = a;
        this.b = b;
        this.prototype = prototype;
        exp = -1D / (double)getOrder();
        setSafety(0.90000000000000002D);
        setMinReduction(0.20000000000000001D);
        setMaxGrowth(10D);
    }

    public abstract int getOrder();

    public double getSafety()
    {
        return safety;
    }

    public void setSafety(double safety)
    {
        this.safety = safety;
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
        double yDotK[][] = new double[stages][y0.length];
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
        double hNew = 0.0D;
        boolean firstTime = true;
        StepHandler handler;
        for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.reset())
            handler = (StepHandler)i$.next();

        CombinedEventsManager manager = addEndTimeChecker(t0, t, eventsHandlersManager);
        boolean lastStep = false;
        do
        {
            if(lastStep)
                break;
            interpolator.shift();
            double error = 0.0D;
            for(boolean loop = true; loop;)
            {
                if(firstTime || !fsal)
                    computeDerivatives(stepStart, y, yDotK[0]);
                if(firstTime)
                {
                    double scale[] = new double[y0.length];
                    if(vecAbsoluteTolerance == null)
                    {
                        for(int i = 0; i < scale.length; i++)
                            scale[i] = scalAbsoluteTolerance + scalRelativeTolerance * Math.abs(y[i]);

                    } else
                    {
                        for(int i = 0; i < scale.length; i++)
                            scale[i] = vecAbsoluteTolerance[i] + vecRelativeTolerance[i] * Math.abs(y[i]);

                    }
                    hNew = initializeStep(equations, forward, getOrder(), scale, stepStart, y, yDotK[0], yTmp, yDotK[1]);
                    firstTime = false;
                }
                stepSize = hNew;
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

                error = estimateError(yDotK, y, yTmp, stepSize);
                if(error <= 1.0D)
                {
                    interpolator.storeTime(stepStart + stepSize);
                    if(manager.evaluateStep(interpolator))
                    {
                        double dt = manager.getEventTime() - stepStart;
                        if(Math.abs(dt) <= Math.ulp(stepStart))
                        {
                            interpolator.storeTime(stepStart);
                            System.arraycopy(y, 0, yTmp, 0, y0.length);
                            hNew = 0.0D;
                            stepSize = 0.0D;
                            loop = false;
                        } else
                        {
                            hNew = dt;
                        }
                    } else
                    {
                        loop = false;
                    }
                } else
                {
                    double factor = Math.min(maxGrowth, Math.max(minReduction, safety * Math.pow(error, exp)));
                    hNew = filterStep(stepSize * factor, forward, false);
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
            if(fsal)
                System.arraycopy(yDotK[stages - 1], 0, yDotK[0], 0, y0.length);
            if(manager.reset(stepStart, y) && !lastStep)
                computeDerivatives(stepStart, y, yDotK[0]);
            if(!lastStep)
            {
                stepSize = filterStep(stepSize, forward, true);
                double factor = Math.min(maxGrowth, Math.max(minReduction, safety * Math.pow(error, exp)));
                double scaledH = stepSize * factor;
                double nextT = stepStart + scaledH;
                boolean nextIsLast = forward ? nextT >= t : nextT <= t;
                hNew = filterStep(scaledH, forward, nextIsLast);
            }
        } while(true);
        double stopTime = stepStart;
        resetInternalState();
        return stopTime;
    }

    public double getMinReduction()
    {
        return minReduction;
    }

    public void setMinReduction(double minReduction)
    {
        this.minReduction = minReduction;
    }

    public double getMaxGrowth()
    {
        return maxGrowth;
    }

    public void setMaxGrowth(double maxGrowth)
    {
        this.maxGrowth = maxGrowth;
    }

    protected abstract double estimateError(double ad[][], double ad1[], double ad2[], double d);

    private final boolean fsal;
    private final double c[];
    private final double a[][];
    private final double b[];
    private final RungeKuttaStepInterpolator prototype;
    private final double exp;
    private double safety;
    private double minReduction;
    private double maxGrowth;
}
