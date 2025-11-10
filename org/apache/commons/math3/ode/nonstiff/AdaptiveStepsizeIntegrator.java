// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdaptiveStepsizeIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.ode.*;
import org.apache.commons.math3.util.FastMath;

public abstract class AdaptiveStepsizeIntegrator extends AbstractIntegrator
{

    public AdaptiveStepsizeIntegrator(String name, double minStep, double maxStep, double scalAbsoluteTolerance, 
            double scalRelativeTolerance)
    {
        super(name);
        setStepSizeControl(minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
        resetInternalState();
    }

    public AdaptiveStepsizeIntegrator(String name, double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
    {
        super(name);
        setStepSizeControl(minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
        resetInternalState();
    }

    public void setStepSizeControl(double minimalStep, double maximalStep, double absoluteTolerance, double relativeTolerance)
    {
        minStep = FastMath.abs(minimalStep);
        maxStep = FastMath.abs(maximalStep);
        initialStep = -1D;
        scalAbsoluteTolerance = absoluteTolerance;
        scalRelativeTolerance = relativeTolerance;
        vecAbsoluteTolerance = null;
        vecRelativeTolerance = null;
    }

    public void setStepSizeControl(double minimalStep, double maximalStep, double absoluteTolerance[], double relativeTolerance[])
    {
        minStep = FastMath.abs(minimalStep);
        maxStep = FastMath.abs(maximalStep);
        initialStep = -1D;
        scalAbsoluteTolerance = 0.0D;
        scalRelativeTolerance = 0.0D;
        vecAbsoluteTolerance = (double[])absoluteTolerance.clone();
        vecRelativeTolerance = (double[])relativeTolerance.clone();
    }

    public void setInitialStepSize(double initialStepSize)
    {
        if(initialStepSize < minStep || initialStepSize > maxStep)
            initialStep = -1D;
        else
            initialStep = initialStepSize;
    }

    protected void sanityChecks(ExpandableStatefulODE equations, double t)
        throws DimensionMismatchException, NumberIsTooSmallException
    {
        super.sanityChecks(equations, t);
        mainSetDimension = equations.getPrimaryMapper().getDimension();
        if(vecAbsoluteTolerance != null && vecAbsoluteTolerance.length != mainSetDimension)
            throw new DimensionMismatchException(mainSetDimension, vecAbsoluteTolerance.length);
        if(vecRelativeTolerance != null && vecRelativeTolerance.length != mainSetDimension)
            throw new DimensionMismatchException(mainSetDimension, vecRelativeTolerance.length);
        else
            return;
    }

    public double initializeStep(boolean forward, int order, double scale[], double t0, double y0[], double yDot0[], 
            double y1[], double yDot1[])
        throws MaxCountExceededException, DimensionMismatchException
    {
        if(initialStep > 0.0D)
            return forward ? initialStep : -initialStep;
        double yOnScale2 = 0.0D;
        double yDotOnScale2 = 0.0D;
        for(int j = 0; j < scale.length; j++)
        {
            double ratio = y0[j] / scale[j];
            yOnScale2 += ratio * ratio;
            ratio = yDot0[j] / scale[j];
            yDotOnScale2 += ratio * ratio;
        }

        double h = yOnScale2 >= 1E-010D && yDotOnScale2 >= 1E-010D ? 0.01D * FastMath.sqrt(yOnScale2 / yDotOnScale2) : 9.9999999999999995E-007D;
        if(!forward)
            h = -h;
        for(int j = 0; j < y0.length; j++)
            y1[j] = y0[j] + h * yDot0[j];

        computeDerivatives(t0 + h, y1, yDot1);
        double yDDotOnScale = 0.0D;
        for(int j = 0; j < scale.length; j++)
        {
            double ratio = (yDot1[j] - yDot0[j]) / scale[j];
            yDDotOnScale += ratio * ratio;
        }

        yDDotOnScale = FastMath.sqrt(yDDotOnScale) / h;
        double maxInv2 = FastMath.max(FastMath.sqrt(yDotOnScale2), yDDotOnScale);
        double h1 = maxInv2 >= 1.0000000000000001E-015D ? FastMath.pow(0.01D / maxInv2, 1.0D / (double)order) : FastMath.max(9.9999999999999995E-007D, 0.001D * FastMath.abs(h));
        h = FastMath.min(100D * FastMath.abs(h), h1);
        h = FastMath.max(h, 9.9999999999999998E-013D * FastMath.abs(t0));
        if(h < getMinStep())
            h = getMinStep();
        if(h > getMaxStep())
            h = getMaxStep();
        if(!forward)
            h = -h;
        return h;
    }

    protected double filterStep(double h, boolean forward, boolean acceptSmall)
        throws NumberIsTooSmallException
    {
        double filteredH = h;
        if(FastMath.abs(h) < minStep)
            if(acceptSmall)
                filteredH = forward ? minStep : -minStep;
            else
                throw new NumberIsTooSmallException(LocalizedFormats.MINIMAL_STEPSIZE_REACHED_DURING_INTEGRATION, Double.valueOf(FastMath.abs(h)), Double.valueOf(minStep), true);
        if(filteredH > maxStep)
            filteredH = maxStep;
        else
        if(filteredH < -maxStep)
            filteredH = -maxStep;
        return filteredH;
    }

    public abstract void integrate(ExpandableStatefulODE expandablestatefulode, double d)
        throws NumberIsTooSmallException, DimensionMismatchException, MaxCountExceededException, NoBracketingException;

    public double getCurrentStepStart()
    {
        return stepStart;
    }

    protected void resetInternalState()
    {
        stepStart = (0.0D / 0.0D);
        stepSize = FastMath.sqrt(minStep * maxStep);
    }

    public double getMinStep()
    {
        return minStep;
    }

    public double getMaxStep()
    {
        return maxStep;
    }

    protected double scalAbsoluteTolerance;
    protected double scalRelativeTolerance;
    protected double vecAbsoluteTolerance[];
    protected double vecRelativeTolerance[];
    protected int mainSetDimension;
    private double initialStep;
    private double minStep;
    private double maxStep;
}
