// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealVector.java

package org.apache.commons.math.linear;

import java.util.Iterator;
import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.linear:
//            MatrixIndexException, RealMatrix

public interface RealVector
{
    public static abstract class Entry
    {

        public abstract double getValue();

        public abstract void setValue(double d);

        public int getIndex()
        {
            return index;
        }

        public void setIndex(int index)
        {
            this.index = index;
        }

        private int index;

        public Entry()
        {
        }
    }


    public abstract RealVector mapToSelf(UnivariateRealFunction univariaterealfunction)
        throws FunctionEvaluationException;

    public abstract RealVector map(UnivariateRealFunction univariaterealfunction)
        throws FunctionEvaluationException;

    public abstract Iterator iterator();

    public abstract Iterator sparseIterator();

    public abstract RealVector copy();

    public abstract RealVector add(RealVector realvector)
        throws IllegalArgumentException;

    public abstract RealVector add(double ad[])
        throws IllegalArgumentException;

    public abstract RealVector subtract(RealVector realvector)
        throws IllegalArgumentException;

    public abstract RealVector subtract(double ad[])
        throws IllegalArgumentException;

    public abstract RealVector mapAdd(double d);

    public abstract RealVector mapAddToSelf(double d);

    public abstract RealVector mapSubtract(double d);

    public abstract RealVector mapSubtractToSelf(double d);

    public abstract RealVector mapMultiply(double d);

    public abstract RealVector mapMultiplyToSelf(double d);

    public abstract RealVector mapDivide(double d);

    public abstract RealVector mapDivideToSelf(double d);

    public abstract RealVector mapPow(double d);

    public abstract RealVector mapPowToSelf(double d);

    public abstract RealVector mapExp();

    public abstract RealVector mapExpToSelf();

    public abstract RealVector mapExpm1();

    public abstract RealVector mapExpm1ToSelf();

    public abstract RealVector mapLog();

    public abstract RealVector mapLogToSelf();

    public abstract RealVector mapLog10();

    public abstract RealVector mapLog10ToSelf();

    public abstract RealVector mapLog1p();

    public abstract RealVector mapLog1pToSelf();

    public abstract RealVector mapCosh();

    public abstract RealVector mapCoshToSelf();

    public abstract RealVector mapSinh();

    public abstract RealVector mapSinhToSelf();

    public abstract RealVector mapTanh();

    public abstract RealVector mapTanhToSelf();

    public abstract RealVector mapCos();

    public abstract RealVector mapCosToSelf();

    public abstract RealVector mapSin();

    public abstract RealVector mapSinToSelf();

    public abstract RealVector mapTan();

    public abstract RealVector mapTanToSelf();

    public abstract RealVector mapAcos();

    public abstract RealVector mapAcosToSelf();

    public abstract RealVector mapAsin();

    public abstract RealVector mapAsinToSelf();

    public abstract RealVector mapAtan();

    public abstract RealVector mapAtanToSelf();

    public abstract RealVector mapInv();

    public abstract RealVector mapInvToSelf();

    public abstract RealVector mapAbs();

    public abstract RealVector mapAbsToSelf();

    public abstract RealVector mapSqrt();

    public abstract RealVector mapSqrtToSelf();

    public abstract RealVector mapCbrt();

    public abstract RealVector mapCbrtToSelf();

    public abstract RealVector mapCeil();

    public abstract RealVector mapCeilToSelf();

    public abstract RealVector mapFloor();

    public abstract RealVector mapFloorToSelf();

    public abstract RealVector mapRint();

    public abstract RealVector mapRintToSelf();

    public abstract RealVector mapSignum();

    public abstract RealVector mapSignumToSelf();

    public abstract RealVector mapUlp();

    public abstract RealVector mapUlpToSelf();

    public abstract RealVector ebeMultiply(RealVector realvector)
        throws IllegalArgumentException;

    public abstract RealVector ebeMultiply(double ad[])
        throws IllegalArgumentException;

    public abstract RealVector ebeDivide(RealVector realvector)
        throws IllegalArgumentException;

    public abstract RealVector ebeDivide(double ad[])
        throws IllegalArgumentException;

    public abstract double[] getData();

    public abstract double dotProduct(RealVector realvector)
        throws IllegalArgumentException;

    public abstract double dotProduct(double ad[])
        throws IllegalArgumentException;

    public abstract double getNorm();

    public abstract double getL1Norm();

    public abstract double getLInfNorm();

    public abstract double getDistance(RealVector realvector)
        throws IllegalArgumentException;

    public abstract double getDistance(double ad[])
        throws IllegalArgumentException;

    public abstract double getL1Distance(RealVector realvector)
        throws IllegalArgumentException;

    public abstract double getL1Distance(double ad[])
        throws IllegalArgumentException;

    public abstract double getLInfDistance(RealVector realvector)
        throws IllegalArgumentException;

    public abstract double getLInfDistance(double ad[])
        throws IllegalArgumentException;

    public abstract RealVector unitVector();

    public abstract void unitize();

    public abstract RealVector projection(RealVector realvector)
        throws IllegalArgumentException;

    public abstract RealVector projection(double ad[])
        throws IllegalArgumentException;

    public abstract RealMatrix outerProduct(RealVector realvector)
        throws IllegalArgumentException;

    public abstract RealMatrix outerProduct(double ad[])
        throws IllegalArgumentException;

    public abstract double getEntry(int i)
        throws MatrixIndexException;

    public abstract void setEntry(int i, double d)
        throws MatrixIndexException;

    public abstract int getDimension();

    public abstract RealVector append(RealVector realvector);

    public abstract RealVector append(double d);

    public abstract RealVector append(double ad[]);

    public abstract RealVector getSubVector(int i, int j)
        throws MatrixIndexException;

    public abstract void setSubVector(int i, RealVector realvector)
        throws MatrixIndexException;

    public abstract void setSubVector(int i, double ad[])
        throws MatrixIndexException;

    public abstract void set(double d);

    public abstract double[] toArray();

    public abstract boolean isNaN();

    public abstract boolean isInfinite();
}
