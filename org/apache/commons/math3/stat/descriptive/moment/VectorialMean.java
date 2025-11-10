// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorialMean.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.exception.DimensionMismatchException;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            Mean

public class VectorialMean
    implements Serializable
{

    public VectorialMean(int dimension)
    {
        means = new Mean[dimension];
        for(int i = 0; i < dimension; i++)
            means[i] = new Mean();

    }

    public void increment(double v[])
        throws DimensionMismatchException
    {
        if(v.length != means.length)
            throw new DimensionMismatchException(v.length, means.length);
        for(int i = 0; i < v.length; i++)
            means[i].increment(v[i]);

    }

    public double[] getResult()
    {
        double result[] = new double[means.length];
        for(int i = 0; i < result.length; i++)
            result[i] = means[i].getResult();

        return result;
    }

    public long getN()
    {
        return means.length != 0 ? means[0].getN() : 0L;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + Arrays.hashCode(means);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof VectorialMean))
            return false;
        VectorialMean other = (VectorialMean)obj;
        return Arrays.equals(means, other.means);
    }

    private static final long serialVersionUID = 0x721dff326082812cL;
    private final Mean means[];
}
