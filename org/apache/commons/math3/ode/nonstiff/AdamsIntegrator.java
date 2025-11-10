// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdamsIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.ode.ExpandableStatefulODE;
import org.apache.commons.math3.ode.MultistepIntegrator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            AdamsNordsieckTransformer

public abstract class AdamsIntegrator extends MultistepIntegrator
{

    public AdamsIntegrator(String name, int nSteps, int order, double minStep, double maxStep, 
            double scalAbsoluteTolerance, double scalRelativeTolerance)
        throws NumberIsTooSmallException
    {
        super(name, nSteps, order, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
        transformer = AdamsNordsieckTransformer.getInstance(nSteps);
    }

    public AdamsIntegrator(String name, int nSteps, int order, double minStep, double maxStep, 
            double vecAbsoluteTolerance[], double vecRelativeTolerance[])
        throws IllegalArgumentException
    {
        super(name, nSteps, order, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
        transformer = AdamsNordsieckTransformer.getInstance(nSteps);
    }

    public abstract void integrate(ExpandableStatefulODE expandablestatefulode, double d)
        throws NumberIsTooSmallException, DimensionMismatchException, MaxCountExceededException, NoBracketingException;

    protected Array2DRowRealMatrix initializeHighOrderDerivatives(double h, double t[], double y[][], double yDot[][])
    {
        return transformer.initializeHighOrderDerivatives(h, t, y, yDot);
    }

    public Array2DRowRealMatrix updateHighOrderDerivativesPhase1(Array2DRowRealMatrix highOrder)
    {
        return transformer.updateHighOrderDerivativesPhase1(highOrder);
    }

    public void updateHighOrderDerivativesPhase2(double start[], double end[], Array2DRowRealMatrix highOrder)
    {
        transformer.updateHighOrderDerivativesPhase2(start, end, highOrder);
    }

    private final AdamsNordsieckTransformer transformer;
}
