// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeastSquaresProblem.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.optim.OptimizationProblem;

public interface LeastSquaresProblem
    extends OptimizationProblem
{
    public static interface Evaluation
    {

        public abstract RealMatrix getCovariances(double d);

        public abstract RealVector getSigma(double d);

        public abstract double getRMS();

        public abstract RealMatrix getJacobian();

        public abstract double getCost();

        public abstract RealVector getResiduals();

        public abstract RealVector getPoint();
    }


    public abstract RealVector getStart();

    public abstract int getObservationSize();

    public abstract int getParameterSize();

    public abstract Evaluation evaluate(RealVector realvector);
}
