// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdamsBashforthIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.ode.ExpandableStatefulODE;
import org.apache.commons.math3.ode.sampling.NordsieckStepInterpolator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            AdamsIntegrator

public class AdamsBashforthIntegrator extends AdamsIntegrator
{

    public AdamsBashforthIntegrator(int nSteps, double minStep, double maxStep, double scalAbsoluteTolerance, 
            double scalRelativeTolerance)
        throws NumberIsTooSmallException
    {
        super("Adams-Bashforth", nSteps, nSteps, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
    }

    public AdamsBashforthIntegrator(int nSteps, double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
        throws IllegalArgumentException
    {
        super("Adams-Bashforth", nSteps, nSteps, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
    }

    public void integrate(ExpandableStatefulODE equations, double t)
        throws NumberIsTooSmallException, DimensionMismatchException, MaxCountExceededException, NoBracketingException
    {
        sanityChecks(equations, t);
        setEquations(equations);
        boolean forward = t > equations.getTime();
        double y0[] = equations.getCompleteState();
        double y[] = (double[])y0.clone();
        double yDot[] = new double[y.length];
        NordsieckStepInterpolator interpolator = new NordsieckStepInterpolator();
        interpolator.reinitialize(y, forward, equations.getPrimaryMapper(), equations.getSecondaryMappers());
        initIntegration(equations.getTime(), y0, t);
        start(equations.getTime(), y, t);
        interpolator.reinitialize(stepStart, stepSize, scaled, nordsieck);
        interpolator.storeTime(stepStart);
        int lastRow = nordsieck.getRowDimension() - 1;
        double hNew = stepSize;
        interpolator.rescale(hNew);
        isLastStep = false;
        do
        {
            double error = 10D;
            do
            {
                if(error < 1.0D)
                    break;
                stepSize = hNew;
                error = 0.0D;
                for(int i = 0; i < mainSetDimension; i++)
                {
                    double yScale = FastMath.abs(y[i]);
                    double tol = vecAbsoluteTolerance != null ? vecAbsoluteTolerance[i] + vecRelativeTolerance[i] * yScale : scalAbsoluteTolerance + scalRelativeTolerance * yScale;
                    double ratio = nordsieck.getEntry(lastRow, i) / tol;
                    error += ratio * ratio;
                }

                error = FastMath.sqrt(error / (double)mainSetDimension);
                if(error >= 1.0D)
                {
                    double factor = computeStepGrowShrinkFactor(error);
                    hNew = filterStep(stepSize * factor, forward, false);
                    interpolator.rescale(hNew);
                }
            } while(true);
            double stepEnd = stepStart + stepSize;
            interpolator.shift();
            interpolator.setInterpolatedTime(stepEnd);
            ExpandableStatefulODE expandable = getExpandable();
            EquationsMapper primary = expandable.getPrimaryMapper();
            primary.insertEquationData(interpolator.getInterpolatedState(), y);
            int index = 0;
            EquationsMapper arr$[] = expandable.getSecondaryMappers();
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                EquationsMapper secondary = arr$[i$];
                secondary.insertEquationData(interpolator.getInterpolatedSecondaryState(index), y);
                index++;
            }

            computeDerivatives(stepEnd, y, yDot);
            double predictedScaled[] = new double[y0.length];
            for(int j = 0; j < y0.length; j++)
                predictedScaled[j] = stepSize * yDot[j];

            Array2DRowRealMatrix nordsieckTmp = updateHighOrderDerivativesPhase1(nordsieck);
            updateHighOrderDerivativesPhase2(scaled, predictedScaled, nordsieckTmp);
            interpolator.reinitialize(stepEnd, stepSize, predictedScaled, nordsieckTmp);
            interpolator.storeTime(stepEnd);
            stepStart = acceptStep(interpolator, y, yDot, t);
            scaled = predictedScaled;
            nordsieck = nordsieckTmp;
            interpolator.reinitialize(stepEnd, stepSize, scaled, nordsieck);
            if(!isLastStep)
            {
                interpolator.storeTime(stepStart);
                if(resetOccurred)
                {
                    start(stepStart, y, t);
                    interpolator.reinitialize(stepStart, stepSize, scaled, nordsieck);
                }
                double factor = computeStepGrowShrinkFactor(error);
                double scaledH = stepSize * factor;
                double nextT = stepStart + scaledH;
                boolean nextIsLast = forward ? nextT >= t : nextT <= t;
                hNew = filterStep(scaledH, forward, nextIsLast);
                double filteredNextT = stepStart + hNew;
                boolean filteredNextIsLast = forward ? filteredNextT >= t : filteredNextT <= t;
                if(filteredNextIsLast)
                    hNew = t - stepStart;
                interpolator.rescale(hNew);
            }
        } while(!isLastStep);
        equations.setTime(stepStart);
        equations.setCompleteState(y);
        resetInternalState();
    }

    private static final String METHOD_NAME = "Adams-Bashforth";
}
