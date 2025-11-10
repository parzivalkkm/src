// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdamsMoultonIntegrator.java

package org.apache.commons.math.ode.nonstiff;

import java.util.*;
import org.apache.commons.math.linear.*;
import org.apache.commons.math.ode.*;
import org.apache.commons.math.ode.events.CombinedEventsManager;
import org.apache.commons.math.ode.sampling.NordsieckStepInterpolator;
import org.apache.commons.math.ode.sampling.StepHandler;

// Referenced classes of package org.apache.commons.math.ode.nonstiff:
//            AdamsIntegrator

public class AdamsMoultonIntegrator extends AdamsIntegrator
{
    private class Corrector
        implements RealMatrixPreservingVisitor
    {

        public void start(int rows, int columns, int startRow, int endRow, int startColumn, int endColumn)
        {
            Arrays.fill(after, 0.0D);
        }

        public void visit(int row, int column, double value)
            throws MatrixVisitorException
        {
            if((row & 1) == 0)
                after[column] -= value;
            else
                after[column] += value;
        }

        public double end()
        {
            double error = 0.0D;
            for(int i = 0; i < after.length; i++)
            {
                after[i] += previous[i] + scaled[i];
                double yScale = Math.max(Math.abs(previous[i]), Math.abs(after[i]));
                double tol = vecAbsoluteTolerance != null ? vecAbsoluteTolerance[i] + vecRelativeTolerance[i] * yScale : scalAbsoluteTolerance + scalRelativeTolerance * yScale;
                double ratio = (after[i] - before[i]) / tol;
                error += ratio * ratio;
            }

            return Math.sqrt(error / (double)after.length);
        }

        private final double previous[];
        private final double scaled[];
        private final double before[];
        private final double after[];
        final AdamsMoultonIntegrator this$0;

        public Corrector(double previous[], double scaled[], double state[])
        {
            this$0 = AdamsMoultonIntegrator.this;
            super();
            this.previous = previous;
            this.scaled = scaled;
            after = state;
            before = (double[])state.clone();
        }
    }


    public AdamsMoultonIntegrator(int nSteps, double minStep, double maxStep, double scalAbsoluteTolerance, 
            double scalRelativeTolerance)
        throws IllegalArgumentException
    {
        super("Adams-Moulton", nSteps, nSteps + 1, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
    }

    public AdamsMoultonIntegrator(int nSteps, double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
        throws IllegalArgumentException
    {
        super("Adams-Moulton", nSteps, nSteps + 1, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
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
        double yDot[] = new double[y0.length];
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
                double stepEnd = stepStart + stepSize;
                interpolator.setInterpolatedTime(stepEnd);
                System.arraycopy(interpolator.getInterpolatedState(), 0, yTmp, 0, y0.length);
                computeDerivatives(stepEnd, yTmp, yDot);
                double predictedScaled[] = new double[y0.length];
                for(int j = 0; j < y0.length; j++)
                    predictedScaled[j] = stepSize * yDot[j];

                Array2DRowRealMatrix nordsieckTmp = updateHighOrderDerivativesPhase1(nordsieck);
                updateHighOrderDerivativesPhase2(scaled, predictedScaled, nordsieckTmp);
                error = nordsieckTmp.walkInOptimizedOrder(new Corrector(y, predictedScaled, yTmp));
                if(error <= 1.0D)
                {
                    computeDerivatives(stepEnd, yTmp, yDot);
                    double correctedScaled[] = new double[y0.length];
                    for(int j = 0; j < y0.length; j++)
                        correctedScaled[j] = stepSize * yDot[j];

                    updateHighOrderDerivativesPhase2(predictedScaled, correctedScaled, nordsieckTmp);
                    interpolatorTmp.reinitialize(stepEnd, stepSize, correctedScaled, nordsieckTmp);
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
                        scaled = correctedScaled;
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
