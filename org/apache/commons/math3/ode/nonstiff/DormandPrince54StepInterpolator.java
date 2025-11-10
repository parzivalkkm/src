// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DormandPrince54StepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.AbstractIntegrator;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class DormandPrince54StepInterpolator extends RungeKuttaStepInterpolator
{

    public DormandPrince54StepInterpolator()
    {
        v1 = null;
        v2 = null;
        v3 = null;
        v4 = null;
        vectorsInitialized = false;
    }

    public DormandPrince54StepInterpolator(DormandPrince54StepInterpolator interpolator)
    {
        super(interpolator);
        if(interpolator.v1 == null)
        {
            v1 = null;
            v2 = null;
            v3 = null;
            v4 = null;
            vectorsInitialized = false;
        } else
        {
            v1 = (double[])interpolator.v1.clone();
            v2 = (double[])interpolator.v2.clone();
            v3 = (double[])interpolator.v3.clone();
            v4 = (double[])interpolator.v4.clone();
            vectorsInitialized = interpolator.vectorsInitialized;
        }
    }

    protected StepInterpolator doCopy()
    {
        return new DormandPrince54StepInterpolator(this);
    }

    public void reinitialize(AbstractIntegrator integrator, double y[], double yDotK[][], boolean forward, EquationsMapper primaryMapper, EquationsMapper secondaryMappers[])
    {
        super.reinitialize(integrator, y, yDotK, forward, primaryMapper, secondaryMappers);
        v1 = null;
        v2 = null;
        v3 = null;
        v4 = null;
        vectorsInitialized = false;
    }

    public void storeTime(double t)
    {
        super.storeTime(t);
        vectorsInitialized = false;
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        if(!vectorsInitialized)
        {
            if(v1 == null)
            {
                v1 = new double[interpolatedState.length];
                v2 = new double[interpolatedState.length];
                v3 = new double[interpolatedState.length];
                v4 = new double[interpolatedState.length];
            }
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot0 = yDotK[0][i];
                double yDot2 = yDotK[2][i];
                double yDot3 = yDotK[3][i];
                double yDot4 = yDotK[4][i];
                double yDot5 = yDotK[5][i];
                double yDot6 = yDotK[6][i];
                v1[i] = 0.091145833333333329D * yDot0 + 0.44923629829290207D * yDot2 + 0.65104166666666663D * yDot3 + -0.322376179245283D * yDot4 + 0.13095238095238096D * yDot5;
                v2[i] = yDot0 - v1[i];
                v3[i] = v1[i] - v2[i] - yDot6;
                v4[i] = -1.1270175653862835D * yDot0 + 2.675424484351598D * yDot2 + -5.6855269615885042D * yDot3 + 3.5219323679207912D * yDot4 + -1.7672812570757455D * yDot5 + 2.3824689317781438D * yDot6;
            }

            vectorsInitialized = true;
        }
        double eta = 1.0D - theta;
        double twoTheta = 2D * theta;
        double dot2 = 1.0D - twoTheta;
        double dot3 = theta * (2D - 3D * theta);
        double dot4 = twoTheta * (1.0D + theta * (twoTheta - 3D));
        if(previousState != null && theta <= 0.5D)
        {
            for(int i = 0; i < interpolatedState.length; i++)
            {
                interpolatedState[i] = previousState[i] + theta * h * (v1[i] + eta * (v2[i] + theta * (v3[i] + eta * v4[i])));
                interpolatedDerivatives[i] = v1[i] + dot2 * v2[i] + dot3 * v3[i] + dot4 * v4[i];
            }

        } else
        {
            for(int i = 0; i < interpolatedState.length; i++)
            {
                interpolatedState[i] = currentState[i] - oneMinusThetaH * (v1[i] - theta * (v2[i] + theta * (v3[i] + eta * v4[i])));
                interpolatedDerivatives[i] = v1[i] + dot2 * v2[i] + dot3 * v3[i] + dot4 * v4[i];
            }

        }
    }

    private static final double A70 = 0.091145833333333329D;
    private static final double A72 = 0.44923629829290207D;
    private static final double A73 = 0.65104166666666663D;
    private static final double A74 = -0.322376179245283D;
    private static final double A75 = 0.13095238095238096D;
    private static final double D0 = -1.1270175653862835D;
    private static final double D2 = 2.675424484351598D;
    private static final double D3 = -5.6855269615885042D;
    private static final double D4 = 3.5219323679207912D;
    private static final double D5 = -1.7672812570757455D;
    private static final double D6 = 2.3824689317781438D;
    private static final long serialVersionUID = 0x132df10L;
    private double v1[];
    private double v2[];
    private double v3[];
    private double v4[];
    private boolean vectorsInitialized;
}
