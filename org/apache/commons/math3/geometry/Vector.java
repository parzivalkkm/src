// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector.java

package org.apache.commons.math3.geometry;

import java.text.NumberFormat;
import org.apache.commons.math3.exception.MathArithmeticException;

// Referenced classes of package org.apache.commons.math3.geometry:
//            Point

public interface Vector
    extends Point
{

    public abstract Vector getZero();

    public abstract double getNorm1();

    public abstract double getNorm();

    public abstract double getNormSq();

    public abstract double getNormInf();

    public abstract Vector add(Vector vector);

    public abstract Vector add(double d, Vector vector);

    public abstract Vector subtract(Vector vector);

    public abstract Vector subtract(double d, Vector vector);

    public abstract Vector negate();

    public abstract Vector normalize()
        throws MathArithmeticException;

    public abstract Vector scalarMultiply(double d);

    public abstract boolean isInfinite();

    public abstract double distance1(Vector vector);

    public abstract double distance(Vector vector);

    public abstract double distanceInf(Vector vector);

    public abstract double distanceSq(Vector vector);

    public abstract double dotProduct(Vector vector);

    public abstract String toString(NumberFormat numberformat);
}
