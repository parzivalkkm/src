// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearObjectiveFunction.java

package org.apache.commons.math3.optimization.linear;

import java.io.*;
import org.apache.commons.math3.linear.*;

/**
 * @deprecated Class LinearObjectiveFunction is deprecated
 */

public class LinearObjectiveFunction
    implements Serializable
{

    public LinearObjectiveFunction(double coefficients[], double constantTerm)
    {
        this(((RealVector) (new ArrayRealVector(coefficients))), constantTerm);
    }

    public LinearObjectiveFunction(RealVector coefficients, double constantTerm)
    {
        this.coefficients = coefficients;
        this.constantTerm = constantTerm;
    }

    public RealVector getCoefficients()
    {
        return coefficients;
    }

    public double getConstantTerm()
    {
        return constantTerm;
    }

    public double getValue(double point[])
    {
        return coefficients.dotProduct(new ArrayRealVector(point, false)) + constantTerm;
    }

    public double getValue(RealVector point)
    {
        return coefficients.dotProduct(point) + constantTerm;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof LinearObjectiveFunction)
        {
            LinearObjectiveFunction rhs = (LinearObjectiveFunction)other;
            return constantTerm == rhs.constantTerm && coefficients.equals(rhs.coefficients);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Double.valueOf(constantTerm).hashCode() ^ coefficients.hashCode();
    }

    private void writeObject(ObjectOutputStream oos)
        throws IOException
    {
        oos.defaultWriteObject();
        MatrixUtils.serializeRealVector(coefficients, oos);
    }

    private void readObject(ObjectInputStream ois)
        throws ClassNotFoundException, IOException
    {
        ois.defaultReadObject();
        MatrixUtils.deserializeRealVector(this, "coefficients", ois);
    }

    private static final long serialVersionUID = 0xc11bc1ce73c778c6L;
    private final transient RealVector coefficients;
    private final double constantTerm;
}
