// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Quaternion.java

package org.apache.commons.math3.complex;

import java.io.Serializable;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.ZeroException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.*;

public final class Quaternion
    implements Serializable
{

    public Quaternion(double a, double b, double c, double d)
    {
        q0 = a;
        q1 = b;
        q2 = c;
        q3 = d;
    }

    public Quaternion(double scalar, double v[])
        throws DimensionMismatchException
    {
        if(v.length != 3)
        {
            throw new DimensionMismatchException(v.length, 3);
        } else
        {
            q0 = scalar;
            q1 = v[0];
            q2 = v[1];
            q3 = v[2];
            return;
        }
    }

    public Quaternion(double v[])
    {
        this(0.0D, v);
    }

    public Quaternion getConjugate()
    {
        return new Quaternion(q0, -q1, -q2, -q3);
    }

    public static Quaternion multiply(Quaternion q1, Quaternion q2)
    {
        double q1a = q1.getQ0();
        double q1b = q1.getQ1();
        double q1c = q1.getQ2();
        double q1d = q1.getQ3();
        double q2a = q2.getQ0();
        double q2b = q2.getQ1();
        double q2c = q2.getQ2();
        double q2d = q2.getQ3();
        double w = q1a * q2a - q1b * q2b - q1c * q2c - q1d * q2d;
        double x = (q1a * q2b + q1b * q2a + q1c * q2d) - q1d * q2c;
        double y = (q1a * q2c - q1b * q2d) + q1c * q2a + q1d * q2b;
        double z = ((q1a * q2d + q1b * q2c) - q1c * q2b) + q1d * q2a;
        return new Quaternion(w, x, y, z);
    }

    public Quaternion multiply(Quaternion q)
    {
        return multiply(this, q);
    }

    public static Quaternion add(Quaternion q1, Quaternion q2)
    {
        return new Quaternion(q1.getQ0() + q2.getQ0(), q1.getQ1() + q2.getQ1(), q1.getQ2() + q2.getQ2(), q1.getQ3() + q2.getQ3());
    }

    public Quaternion add(Quaternion q)
    {
        return add(this, q);
    }

    public static Quaternion subtract(Quaternion q1, Quaternion q2)
    {
        return new Quaternion(q1.getQ0() - q2.getQ0(), q1.getQ1() - q2.getQ1(), q1.getQ2() - q2.getQ2(), q1.getQ3() - q2.getQ3());
    }

    public Quaternion subtract(Quaternion q)
    {
        return subtract(this, q);
    }

    public static double dotProduct(Quaternion q1, Quaternion q2)
    {
        return q1.getQ0() * q2.getQ0() + q1.getQ1() * q2.getQ1() + q1.getQ2() * q2.getQ2() + q1.getQ3() * q2.getQ3();
    }

    public double dotProduct(Quaternion q)
    {
        return dotProduct(this, q);
    }

    public double getNorm()
    {
        return FastMath.sqrt(q0 * q0 + q1 * q1 + q2 * q2 + q3 * q3);
    }

    public Quaternion normalize()
    {
        double norm = getNorm();
        if(norm < Precision.SAFE_MIN)
            throw new ZeroException(LocalizedFormats.NORM, new Object[] {
                Double.valueOf(norm)
            });
        else
            return new Quaternion(q0 / norm, q1 / norm, q2 / norm, q3 / norm);
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof Quaternion)
        {
            Quaternion q = (Quaternion)other;
            return q0 == q.getQ0() && q1 == q.getQ1() && q2 == q.getQ2() && q3 == q.getQ3();
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        int result = 17;
        double arr$[] = {
            q0, q1, q2, q3
        };
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double comp = arr$[i$];
            int c = MathUtils.hash(comp);
            result = 31 * result + c;
        }

        return result;
    }

    public boolean equals(Quaternion q, double eps)
    {
        return Precision.equals(q0, q.getQ0(), eps) && Precision.equals(q1, q.getQ1(), eps) && Precision.equals(q2, q.getQ2(), eps) && Precision.equals(q3, q.getQ3(), eps);
    }

    public boolean isUnitQuaternion(double eps)
    {
        return Precision.equals(getNorm(), 1.0D, eps);
    }

    public boolean isPureQuaternion(double eps)
    {
        return FastMath.abs(getQ0()) <= eps;
    }

    public Quaternion getPositivePolarForm()
    {
        if(getQ0() < 0.0D)
        {
            Quaternion unitQ = normalize();
            return new Quaternion(-unitQ.getQ0(), -unitQ.getQ1(), -unitQ.getQ2(), -unitQ.getQ3());
        } else
        {
            return normalize();
        }
    }

    public Quaternion getInverse()
    {
        double squareNorm = q0 * q0 + q1 * q1 + q2 * q2 + q3 * q3;
        if(squareNorm < Precision.SAFE_MIN)
            throw new ZeroException(LocalizedFormats.NORM, new Object[] {
                Double.valueOf(squareNorm)
            });
        else
            return new Quaternion(q0 / squareNorm, -q1 / squareNorm, -q2 / squareNorm, -q3 / squareNorm);
    }

    public double getQ0()
    {
        return q0;
    }

    public double getQ1()
    {
        return q1;
    }

    public double getQ2()
    {
        return q2;
    }

    public double getQ3()
    {
        return q3;
    }

    public double getScalarPart()
    {
        return getQ0();
    }

    public double[] getVectorPart()
    {
        return (new double[] {
            getQ1(), getQ2(), getQ3()
        });
    }

    public Quaternion multiply(double alpha)
    {
        return new Quaternion(alpha * q0, alpha * q1, alpha * q2, alpha * q3);
    }

    public String toString()
    {
        String sp = " ";
        StringBuilder s = new StringBuilder();
        s.append("[").append(q0).append(" ").append(q1).append(" ").append(q2).append(" ").append(q3).append("]");
        return s.toString();
    }

    public static final Quaternion IDENTITY = new Quaternion(1.0D, 0.0D, 0.0D, 0.0D);
    public static final Quaternion ZERO = new Quaternion(0.0D, 0.0D, 0.0D, 0.0D);
    public static final Quaternion I = new Quaternion(0.0D, 1.0D, 0.0D, 0.0D);
    public static final Quaternion J = new Quaternion(0.0D, 0.0D, 1.0D, 0.0D);
    public static final Quaternion K = new Quaternion(0.0D, 0.0D, 0.0D, 1.0D);
    private static final long serialVersionUID = 0x132946cL;
    private final double q0;
    private final double q1;
    private final double q2;
    private final double q3;

}
