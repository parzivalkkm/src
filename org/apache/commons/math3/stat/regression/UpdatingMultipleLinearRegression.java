// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UpdatingMultipleLinearRegression.java

package org.apache.commons.math3.stat.regression;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NoDataException;

// Referenced classes of package org.apache.commons.math3.stat.regression:
//            ModelSpecificationException, RegressionResults

public interface UpdatingMultipleLinearRegression
{

    public abstract boolean hasIntercept();

    public abstract long getN();

    public abstract void addObservation(double ad[], double d)
        throws ModelSpecificationException;

    public abstract void addObservations(double ad[][], double ad1[])
        throws ModelSpecificationException;

    public abstract void clear();

    public abstract RegressionResults regress()
        throws ModelSpecificationException, NoDataException;

    public abstract RegressionResults regress(int ai[])
        throws ModelSpecificationException, MathIllegalArgumentException;
}
