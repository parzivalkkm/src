// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearConstraint.java

package org.apache.commons.math3.optimization.linear;

import java.io.*;
import org.apache.commons.math3.linear.*;

// Referenced classes of package org.apache.commons.math3.optimization.linear:
//            Relationship

/**
 * @deprecated Class LinearConstraint is deprecated
 */

public class LinearConstraint
    implements Serializable
{

    public LinearConstraint(double coefficients[], Relationship relationship, double value)
    {
        this(((RealVector) (new ArrayRealVector(coefficients))), relationship, value);
    }

    public LinearConstraint(RealVector coefficients, Relationship relationship, double value)
    {
        this.coefficients = coefficients;
        this.relationship = relationship;
        this.value = value;
    }

    public LinearConstraint(double lhsCoefficients[], double lhsConstant, Relationship relationship, double rhsCoefficients[], double rhsConstant)
    {
        double sub[] = new double[lhsCoefficients.length];
        for(int i = 0; i < sub.length; i++)
            sub[i] = lhsCoefficients[i] - rhsCoefficients[i];

        coefficients = new ArrayRealVector(sub, false);
        this.relationship = relationship;
        value = rhsConstant - lhsConstant;
    }

    public LinearConstraint(RealVector lhsCoefficients, double lhsConstant, Relationship relationship, RealVector rhsCoefficients, double rhsConstant)
    {
        coefficients = lhsCoefficients.subtract(rhsCoefficients);
        this.relationship = relationship;
        value = rhsConstant - lhsConstant;
    }

    public RealVector getCoefficients()
    {
        return coefficients;
    }

    public Relationship getRelationship()
    {
        return relationship;
    }

    public double getValue()
    {
        return value;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof LinearConstraint)
        {
            LinearConstraint rhs = (LinearConstraint)other;
            return relationship == rhs.relationship && value == rhs.value && coefficients.equals(rhs.coefficients);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return relationship.hashCode() ^ Double.valueOf(value).hashCode() ^ coefficients.hashCode();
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

    private static final long serialVersionUID = 0xf5637a86680bec94L;
    private final transient RealVector coefficients;
    private final Relationship relationship;
    private final double value;
}
