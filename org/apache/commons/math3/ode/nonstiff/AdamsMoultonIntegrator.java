// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdamsMoultonIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import java.util.Arrays;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrixPreservingVisitor;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.ode.ExpandableStatefulODE;
import org.apache.commons.math3.ode.sampling.NordsieckStepInterpolator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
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
                if(i < mainSetDimension)
                {
                    double yScale = FastMath.max(FastMath.abs(previous[i]), FastMath.abs(after[i]));
                    double tol = vecAbsoluteTolerance != null ? vecAbsoluteTolerance[i] + vecRelativeTolerance[i] * yScale : scalAbsoluteTolerance + scalRelativeTolerance * yScale;
                    double ratio = (after[i] - before[i]) / tol;
                    error += ratio * ratio;
                }
            }

            return FastMath.sqrt(error / (double)mainSetDimension);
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
        throws NumberIsTooSmallException
    {
        super("Adams-Moulton", nSteps, nSteps + 1, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
    }

    public AdamsMoultonIntegrator(int nSteps, double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
        throws IllegalArgumentException
    {
        super("Adams-Moulton", nSteps, nSteps + 1, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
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
        double yTmp[] = new double[y.length];
        double predictedScaled[] = new double[y.length];
        Array2DRowRealMatrix nordsieckTmp = null;
        NordsieckStepInterpolator interpolator = new NordsieckStepInterpolator();
        interpolator.reinitialize(y, forward, equations.getPrimaryMapper(), equations.getSecondaryMappers());
        initIntegration(equations.getTime(), y0, t);
        start(equations.getTime(), y, t);
        interpolator.reinitialize(stepStart, stepSize, scaled, nordsieck);
        interpolator.storeTime(stepStart);
        double hNew = stepSize;
        interpolator.rescale(hNew);
        isLastStep = false;
        do
        {
            double error = 10D;
            double stepEnd;
            do
            {
                if(error < 1.0D)
                    break;
                stepSize = hNew;
                stepEnd = stepStart + stepSize;
                interpolator.setInterpolatedTime(stepEnd);
                ExpandableStatefulODE expandable = getExpandable();
                EquationsMapper primary = expandable.getPrimaryMapper();
                primary.insertEquationData(interpolator.getInterpolatedState(), yTmp);
                int index = 0;
                EquationsMapper arr$[] = expandable.getSecondaryMappers();
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    EquationsMapper secondary = arr$[i$];
                    secondary.insertEquationData(interpolator.getInterpolatedSecondaryState(index), yTmp);
                    index++;
                }

                computeDerivatives(stepEnd, yTmp, yDot);
                for(int j = 0; j < y0.length; j++)
                    predictedScaled[j] = stepSize * yDot[j];

                nordsieckTmp = updateHighOrderDerivativesPhase1(nordsieck);
                updateHighOrderDerivativesPhase2(scaled, predictedScaled, nordsieckTmp);
                error = nordsieckTmp.walkInOptimizedOrder(new Corrector(y, predictedScaled, yTmp));
                if(error >= 1.0D)
                {
                    double factor = computeStepGrowShrinkFactor(error);
                    hNew = filterStep(stepSize * factor, forward, false);
                    interpolator.rescale(hNew);
                }
            } while(true);
            stepEnd = stepStart + stepSize;
            computeDerivatives(stepEnd, yTmp, yDot);
            double correctedScaled[] = new double[y0.length];
            for(int j = 0; j < y0.length; j++)
                correctedScaled[j] = stepSize * yDot[j];

            updateHighOrderDerivativesPhase2(predictedScaled, correctedScaled, nordsieckTmp);
            System.arraycopy(yTmp, 0, y, 0, y.length);
            interpolator.reinitialize(stepEnd, stepSize, correctedScaled, nordsieckTmp);
            interpolator.storeTime(stepStart);
            interpolator.shift();
            interpolator.storeTime(stepEnd);
            stepStart = acceptStep(interpolator, y, yDot, t);
            scaled = correctedScaled;
            nordsieck = nordsieckTmp;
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

    private static final String METHOD_NAME = "Adams-Moulton";
}
