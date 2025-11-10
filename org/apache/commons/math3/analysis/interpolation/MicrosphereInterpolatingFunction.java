// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MicrosphereInterpolatingFunction.java

package org.apache.commons.math3.analysis.interpolation;

import java.util.*;
import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.ArrayRealVector;
import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.random.UnitSphereRandomVectorGenerator;
import org.apache.commons.math3.util.FastMath;

public class MicrosphereInterpolatingFunction
    implements MultivariateFunction
{
    private static class MicrosphereSurfaceElement
    {

        RealVector normal()
        {
            return normal;
        }

        void reset()
        {
            brightestIllumination = 0.0D;
            brightestSample = null;
        }

        void store(double illuminationFromSample, java.util.Map.Entry sample)
        {
            if(illuminationFromSample > brightestIllumination)
            {
                brightestIllumination = illuminationFromSample;
                brightestSample = sample;
            }
        }

        double illumination()
        {
            return brightestIllumination;
        }

        java.util.Map.Entry sample()
        {
            return brightestSample;
        }

        private final RealVector normal;
        private double brightestIllumination;
        private java.util.Map.Entry brightestSample;

        MicrosphereSurfaceElement(double n[])
        {
            normal = new ArrayRealVector(n);
        }
    }


    public MicrosphereInterpolatingFunction(double xval[][], double yval[], int brightnessExponent, int microsphereElements, UnitSphereRandomVectorGenerator rand)
        throws DimensionMismatchException, NoDataException, NullArgumentException
    {
        if(xval == null || yval == null)
            throw new NullArgumentException();
        if(xval.length == 0)
            throw new NoDataException();
        if(xval.length != yval.length)
            throw new DimensionMismatchException(xval.length, yval.length);
        if(xval[0] == null)
            throw new NullArgumentException();
        dimension = xval[0].length;
        this.brightnessExponent = brightnessExponent;
        samples = new HashMap(yval.length);
        for(int i = 0; i < xval.length; i++)
        {
            double xvalI[] = xval[i];
            if(xvalI == null)
                throw new NullArgumentException();
            if(xvalI.length != dimension)
                throw new DimensionMismatchException(xvalI.length, dimension);
            samples.put(new ArrayRealVector(xvalI), Double.valueOf(yval[i]));
        }

        microsphere = new ArrayList(microsphereElements);
        for(int i = 0; i < microsphereElements; i++)
            microsphere.add(new MicrosphereSurfaceElement(rand.nextVector()));

    }

    public double value(double point[])
        throws DimensionMismatchException
    {
        RealVector p = new ArrayRealVector(point);
        MicrosphereSurfaceElement md;
        for(Iterator i$ = microsphere.iterator(); i$.hasNext(); md.reset())
            md = (MicrosphereSurfaceElement)i$.next();

        for(Iterator i$ = samples.entrySet().iterator(); i$.hasNext();)
        {
            java.util.Map.Entry sd = (java.util.Map.Entry)i$.next();
            RealVector diff = ((RealVector)sd.getKey()).subtract(p);
            double diffNorm = diff.getNorm();
            if(FastMath.abs(diffNorm) < FastMath.ulp(1.0D))
                return ((Double)sd.getValue()).doubleValue();
            Iterator i$ = microsphere.iterator();
            while(i$.hasNext()) 
            {
                MicrosphereSurfaceElement md = (MicrosphereSurfaceElement)i$.next();
                double w = FastMath.pow(diffNorm, -brightnessExponent);
                md.store(cosAngle(diff, md.normal()) * w, sd);
            }
        }

        double value = 0.0D;
        double totalWeight = 0.0D;
        Iterator i$ = microsphere.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            MicrosphereSurfaceElement md = (MicrosphereSurfaceElement)i$.next();
            double iV = md.illumination();
            java.util.Map.Entry sd = md.sample();
            if(sd != null)
            {
                value += iV * ((Double)sd.getValue()).doubleValue();
                totalWeight += iV;
            }
        } while(true);
        return value / totalWeight;
    }

    private double cosAngle(RealVector v, RealVector w)
    {
        return v.dotProduct(w) / (v.getNorm() * w.getNorm());
    }

    private final int dimension;
    private final List microsphere;
    private final double brightnessExponent;
    private final Map samples;
}
