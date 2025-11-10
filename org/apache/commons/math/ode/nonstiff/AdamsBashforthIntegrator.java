// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdamsBashforthIntegrator.java

package org.apache.commons.math.ode.nonstiff;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math.linear.Array2DRowRealMatrix;
import org.apache.commons.math.ode.*;
import org.apache.commons.math.ode.events.CombinedEventsManager;
import org.apache.commons.math.ode.sampling.NordsieckStepInterpolator;
import org.apache.commons.math.ode.sampling.StepHandler;

// Referenced classes of package org.apache.commons.math.ode.nonstiff:
//            AdamsIntegrator

public class AdamsBashforthIntegrator extends AdamsIntegrator
{

    public AdamsBashforthIntegrator(int nSteps, double minStep, double maxStep, double scalAbsoluteTolerance, 
            double scalRelativeTolerance)
        throws IllegalArgumentException
    {
        super("Adams-Bashforth", nSteps, nSteps, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
    }

    public AdamsBashforthIntegrator(int nSteps, double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
        throws IllegalArgumentException
    {
        super("Adams-Bashforth", nSteps, nSteps, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
    }

    public double integrate(FirstOrderDifferentialEquations equations, double t0, double y0[], double t, double y[])
        throws DerivativeException, IntegratorException
    {
        int n = y0.length;
        sanityChecks(equations, t0, y0, t, y);
        setEquations(equations);
        resetEvaluations();
        boolean forward = t > t0;
        if(y != y0)
            System.arraycopy(y0, 0, y, 0, n);
        double yDot[] = new double[n];
        double yTmp[] = new double[y0.length];
        NordsieckStepInterpolator interpolator = new NordsieckStepInterpolator();
        interpolator.reinitialize(y, forward);
        NordsieckStepInterpolator interpolatorTmp = new NordsieckStepInterpolator();
        interpolatorTmp.reinitialize(yTmp, forward);
        StepHandler handler;
        for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.reset())
            handler = (StepHandler)i$.next();

        CombinedEventsManager manager = addEndTimeChecker(t0, t, eventsHandlersManager);
        start(t0, y, t);
        interpolator.reinitialize(stepStart, stepSize, scaled, nordsieck);
        interpolator.storeTime(stepStart);
        int lastRow = nordsieck.getRowDimension() - 1;
        double hNew = stepSize;
        interpolator.rescale(hNew);
        boolean lastStep = false;
        do
        {
            if(lastStep)
                break;
            interpolator.shift();
            double error = 0.0D;
            for(boolean loop = true; loop;)
            {
                stepSize = hNew;
                error = 0.0D;
                for(int i = 0; i < y0.length; i++)
                {
                    double yScale = Math.abs(y[i]);
                    double tol = vecAbsoluteTolerance != null ? vecAbsoluteTolerance[i] + vecRelativeTolerance[i] * yScale : scalAbsoluteTolerance + scalRelativeTolerance * yScale;
                    double ratio = nordsieck.getEntry(lastRow, i) / tol;
                    error += ratio * ratio;
                }

                error = Math.sqrt(error / (double)y0.length);
                if(error <= 1.0D)
                {
                    double stepEnd = stepStart + stepSize;
                    interpolator.setInterpolatedTime(stepEnd);
                    System.arraycopy(interpolator.getInterpolatedState(), 0, yTmp, 0, y0.length);
                    computeDerivatives(stepEnd, yTmp, yDot);
                    double predictedScaled[] = new double[y0.length];
                    for(int j = 0; j < y0.length; j++)
                        predictedScaled[j] = stepSize * yDot[j];

                    Array2DRowRealMatrix nordsieckTmp = updateHighOrderDerivativesPhase1(nordsieck);
                    updateHighOrderDerivativesPhase2(scaled, predictedScaled, nordsieckTmp);
                    interpolatorTmp.reinitialize(stepEnd, stepSize, predictedScaled, nordsieckTmp);
                    interpolatorTmp.storeTime(stepStart);
                    interpolatorTmp.shift();
                    interpolatorTmp.storeTime(stepEnd);
                    if(manager.evaluateStep(interpolatorTmp))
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
                            interpolator.rescale(hNew);
                        }
                    } else
                    {
                        scaled = predictedScaled;
                        nordsieck = nordsieckTmp;
                        interpolator.reinitialize(stepEnd, stepSize, scaled, nordsieck);
                        loop = false;
                    }
                } else
                {
                    double factor = computeStepGrowShrinkFactor(error);
                    hNew = filterStep(stepSize * factor, forward, false);
                    interpolator.rescale(hNew);
                }
            }

            double nextStep = stepStart + stepSize;
            System.arraycopy(yTmp, 0, y, 0, n);
            interpolator.storeTime(nextStep);
            manager.stepAccepted(nextStep, y);
            lastStep = manager.stop();
            StepHandler handler;
            for(Iterator i$ = stepHandlers.iterator(); i$.hasNext(); handler.handleStep(interpolator, lastStep))
            {
                handler = (StepHandler)i$.next();
                interpolator.setInterpolatedTime(nextStep);
            }

            stepStart = nextStep;
            if(!lastStep && manager.reset(stepStart, y))
            {
                start(stepStart, y, t);
                interpolator.reinitialize(stepStart, stepSize, scaled, nordsieck);
            }
            if(!lastStep)
            {
                stepSize = filterStep(stepSize, forward, true);
                double factor = computeStepGrowShrinkFactor(error);
                double scaledH = stepSize * factor;
                double nextT = stepStart + scaledH;
                boolean nextIsLast = forward ? nextT >= t : nextT <= t;
                hNew = filterStep(scaledH, forward, nextIsLast);
                interpolator.rescale(hNew);
            }
        } while(true);
        double stopTime = stepStart;
        stepStart = (0.0D / 0.0D);
        stepSize = (0.0D / 0.0D);
        return stopTime;
    }
}
