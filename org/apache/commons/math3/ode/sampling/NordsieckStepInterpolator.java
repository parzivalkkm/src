// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NordsieckStepInterpolator.java

package org.apache.commons.math3.ode.sampling;

import java.io.*;
import java.util.Arrays;
import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.sampling:
//            AbstractStepInterpolator, StepInterpolator

public class NordsieckStepInterpolator extends AbstractStepInterpolator
{

    public NordsieckStepInterpolator()
    {
    }

    public NordsieckStepInterpolator(NordsieckStepInterpolator interpolator)
    {
        super(interpolator);
        scalingH = interpolator.scalingH;
        referenceTime = interpolator.referenceTime;
        if(interpolator.scaled != null)
            scaled = (double[])interpolator.scaled.clone();
        if(interpolator.nordsieck != null)
            nordsieck = new Array2DRowRealMatrix(interpolator.nordsieck.getDataRef(), true);
        if(interpolator.stateVariation != null)
            stateVariation = (double[])interpolator.stateVariation.clone();
    }

    protected StepInterpolator doCopy()
    {
        return new NordsieckStepInterpolator(this);
    }

    public void reinitialize(double y[], boolean forward, EquationsMapper primaryMapper, EquationsMapper secondaryMappers[])
    {
        super.reinitialize(y, forward, primaryMapper, secondaryMappers);
        stateVariation = new double[y.length];
    }

    public void reinitialize(double time, double stepSize, double scaledDerivative[], Array2DRowRealMatrix nordsieckVector)
    {
        referenceTime = time;
        scalingH = stepSize;
        scaled = scaledDerivative;
        nordsieck = nordsieckVector;
        setInterpolatedTime(getInterpolatedTime());
    }

    public void rescale(double stepSize)
    {
        double ratio = stepSize / scalingH;
        for(int i = 0; i < scaled.length; i++)
            scaled[i] *= ratio;

        double nData[][] = nordsieck.getDataRef();
        double power = ratio;
        for(int i = 0; i < nData.length; i++)
        {
            power *= ratio;
            double nDataI[] = nData[i];
            for(int j = 0; j < nDataI.length; j++)
                nDataI[j] *= power;

        }

        scalingH = stepSize;
    }

    public double[] getInterpolatedStateVariation()
        throws MaxCountExceededException
    {
        getInterpolatedState();
        return stateVariation;
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        double x = interpolatedTime - referenceTime;
        double normalizedAbscissa = x / scalingH;
        Arrays.fill(stateVariation, 0.0D);
        Arrays.fill(interpolatedDerivatives, 0.0D);
        double nData[][] = nordsieck.getDataRef();
        for(int i = nData.length - 1; i >= 0; i--)
        {
            int order = i + 2;
            double nDataI[] = nData[i];
            double power = FastMath.pow(normalizedAbscissa, order);
            for(int j = 0; j < nDataI.length; j++)
            {
                double d = nDataI[j] * power;
                stateVariation[j] += d;
                interpolatedDerivatives[j] += (double)order * d;
            }

        }

        for(int j = 0; j < currentState.length; j++)
        {
            stateVariation[j] += scaled[j] * normalizedAbscissa;
            interpolatedState[j] = currentState[j] + stateVariation[j];
            interpolatedDerivatives[j] = (interpolatedDerivatives[j] + scaled[j] * normalizedAbscissa) / x;
        }

    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        writeBaseExternal(out);
        out.writeDouble(scalingH);
        out.writeDouble(referenceTime);
        int n = currentState != null ? currentState.length : -1;
        if(scaled == null)
        {
            out.writeBoolean(false);
        } else
        {
            out.writeBoolean(true);
            for(int j = 0; j < n; j++)
                out.writeDouble(scaled[j]);

        }
        if(nordsieck == null)
        {
            out.writeBoolean(false);
        } else
        {
            out.writeBoolean(true);
            out.writeObject(nordsieck);
        }
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        double t = readBaseExternal(in);
        scalingH = in.readDouble();
        referenceTime = in.readDouble();
        int n = currentState != null ? currentState.length : -1;
        boolean hasScaled = in.readBoolean();
        if(hasScaled)
        {
            scaled = new double[n];
            for(int j = 0; j < n; j++)
                scaled[j] = in.readDouble();

        } else
        {
            scaled = null;
        }
        boolean hasNordsieck = in.readBoolean();
        if(hasNordsieck)
            nordsieck = (Array2DRowRealMatrix)in.readObject();
        else
            nordsieck = null;
        if(hasScaled && hasNordsieck)
        {
            stateVariation = new double[n];
            setInterpolatedTime(t);
        } else
        {
            stateVariation = null;
        }
    }

    private static final long serialVersionUID = 0x9c5c01d1e3f1f7d0L;
    protected double stateVariation[];
    private double scalingH;
    private double referenceTime;
    private double scaled[];
    private Array2DRowRealMatrix nordsieck;
}
