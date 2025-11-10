// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraggBulirschStoerStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import java.io.*;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.ode.sampling.AbstractStepInterpolator;
import org.apache.commons.math3.ode.sampling.StepInterpolator;
import org.apache.commons.math3.util.FastMath;

class GraggBulirschStoerStepInterpolator extends AbstractStepInterpolator
{

    public GraggBulirschStoerStepInterpolator()
    {
        y0Dot = null;
        y1 = null;
        y1Dot = null;
        yMidDots = (double[][])null;
        resetTables(-1);
    }

    public GraggBulirschStoerStepInterpolator(double y[], double y0Dot[], double y1[], double y1Dot[], double yMidDots[][], boolean forward, EquationsMapper primaryMapper, 
            EquationsMapper secondaryMappers[])
    {
        super(y, forward, primaryMapper, secondaryMappers);
        this.y0Dot = y0Dot;
        this.y1 = y1;
        this.y1Dot = y1Dot;
        this.yMidDots = yMidDots;
        resetTables(yMidDots.length + 4);
    }

    public GraggBulirschStoerStepInterpolator(GraggBulirschStoerStepInterpolator interpolator)
    {
        super(interpolator);
        int dimension = currentState.length;
        y0Dot = null;
        y1 = null;
        y1Dot = null;
        yMidDots = (double[][])null;
        if(interpolator.polynomials == null)
        {
            polynomials = (double[][])null;
            currentDegree = -1;
        } else
        {
            resetTables(interpolator.currentDegree);
            for(int i = 0; i < polynomials.length; i++)
            {
                polynomials[i] = new double[dimension];
                System.arraycopy(interpolator.polynomials[i], 0, polynomials[i], 0, dimension);
            }

            currentDegree = interpolator.currentDegree;
        }
    }

    private void resetTables(int maxDegree)
    {
        if(maxDegree < 0)
        {
            polynomials = (double[][])null;
            errfac = null;
            currentDegree = -1;
        } else
        {
            double newPols[][] = new double[maxDegree + 1][];
            if(polynomials != null)
            {
                System.arraycopy(polynomials, 0, newPols, 0, polynomials.length);
                for(int i = polynomials.length; i < newPols.length; i++)
                    newPols[i] = new double[currentState.length];

            } else
            {
                for(int i = 0; i < newPols.length; i++)
                    newPols[i] = new double[currentState.length];

            }
            polynomials = newPols;
            if(maxDegree <= 4)
            {
                errfac = null;
            } else
            {
                errfac = new double[maxDegree - 4];
                for(int i = 0; i < errfac.length; i++)
                {
                    int ip5 = i + 5;
                    errfac[i] = 1.0D / (double)(ip5 * ip5);
                    double e = 0.5D * FastMath.sqrt((double)(i + 1) / (double)ip5);
                    for(int j = 0; j <= i; j++)
                        errfac[i] *= e / (double)(j + 1);

                }

            }
            currentDegree = 0;
        }
    }

    protected StepInterpolator doCopy()
    {
        return new GraggBulirschStoerStepInterpolator(this);
    }

    public void computeCoefficients(int mu, double h)
    {
        if(polynomials == null || polynomials.length <= mu + 4)
            resetTables(mu + 4);
        currentDegree = mu + 4;
        for(int i = 0; i < currentState.length; i++)
        {
            double yp0 = h * y0Dot[i];
            double yp1 = h * y1Dot[i];
            double ydiff = y1[i] - currentState[i];
            double aspl = ydiff - yp1;
            double bspl = yp0 - ydiff;
            polynomials[0][i] = currentState[i];
            polynomials[1][i] = ydiff;
            polynomials[2][i] = aspl;
            polynomials[3][i] = bspl;
            if(mu < 0)
                return;
            double ph0 = 0.5D * (currentState[i] + y1[i]) + 0.125D * (aspl + bspl);
            polynomials[4][i] = 16D * (yMidDots[0][i] - ph0);
            if(mu <= 0)
                continue;
            double ph1 = ydiff + 0.25D * (aspl - bspl);
            polynomials[5][i] = 16D * (yMidDots[1][i] - ph1);
            if(mu <= 1)
                continue;
            double ph2 = yp1 - yp0;
            polynomials[6][i] = 16D * ((yMidDots[2][i] - ph2) + polynomials[4][i]);
            if(mu <= 2)
                continue;
            double ph3 = 6D * (bspl - aspl);
            polynomials[7][i] = 16D * ((yMidDots[3][i] - ph3) + 3D * polynomials[5][i]);
            for(int j = 4; j <= mu; j++)
            {
                double fac1 = 0.5D * (double)j * (double)(j - 1);
                double fac2 = 2D * fac1 * (double)(j - 2) * (double)(j - 3);
                polynomials[j + 4][i] = 16D * ((yMidDots[j][i] + fac1 * polynomials[j + 2][i]) - fac2 * polynomials[j][i]);
            }

        }

    }

    public double estimateError(double scale[])
    {
        double error = 0.0D;
        if(currentDegree >= 5)
        {
            for(int i = 0; i < scale.length; i++)
            {
                double e = polynomials[currentDegree][i] / scale[i];
                error += e * e;
            }

            error = FastMath.sqrt(error / (double)scale.length) * errfac[currentDegree - 5];
        }
        return error;
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        int dimension = currentState.length;
        double oneMinusTheta = 1.0D - theta;
        double theta05 = theta - 0.5D;
        double tOmT = theta * oneMinusTheta;
        double t4 = tOmT * tOmT;
        double t4Dot = 2D * tOmT * (1.0D - 2D * theta);
        double dot1 = 1.0D / h;
        double dot2 = (theta * (2D - 3D * theta)) / h;
        double dot3 = ((3D * theta - 4D) * theta + 1.0D) / h;
        for(int i = 0; i < dimension; i++)
        {
            double p0 = polynomials[0][i];
            double p1 = polynomials[1][i];
            double p2 = polynomials[2][i];
            double p3 = polynomials[3][i];
            interpolatedState[i] = p0 + theta * (p1 + oneMinusTheta * (p2 * theta + p3 * oneMinusTheta));
            interpolatedDerivatives[i] = dot1 * p1 + dot2 * p2 + dot3 * p3;
            if(currentDegree <= 3)
                continue;
            double cDot = 0.0D;
            double c = polynomials[currentDegree][i];
            for(int j = currentDegree - 1; j > 3; j--)
            {
                double d = 1.0D / (double)(j - 3);
                cDot = d * (theta05 * cDot + c);
                c = polynomials[j][i] + c * d * theta05;
            }

            interpolatedState[i] += t4 * c;
            interpolatedDerivatives[i] += (t4 * cDot + t4Dot * c) / h;
        }

        if(h == 0.0D)
            System.arraycopy(yMidDots[1], 0, interpolatedDerivatives, 0, dimension);
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        int dimension = currentState != null ? currentState.length : -1;
        writeBaseExternal(out);
        out.writeInt(currentDegree);
        for(int k = 0; k <= currentDegree; k++)
        {
            for(int l = 0; l < dimension; l++)
                out.writeDouble(polynomials[k][l]);

        }

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        double t = readBaseExternal(in);
        int dimension = currentState != null ? currentState.length : -1;
        int degree = in.readInt();
        resetTables(degree);
        currentDegree = degree;
        for(int k = 0; k <= currentDegree; k++)
        {
            for(int l = 0; l < dimension; l++)
                polynomials[k][l] = in.readDouble();

        }

        setInterpolatedTime(t);
    }

    private static final long serialVersionUID = 0x132de50L;
    private double y0Dot[];
    private double y1[];
    private double y1Dot[];
    private double yMidDots[][];
    private double polynomials[][];
    private double errfac[];
    private int currentDegree;
}
