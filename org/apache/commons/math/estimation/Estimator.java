// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Estimator.java

package org.apache.commons.math.estimation;


// Referenced classes of package org.apache.commons.math.estimation:
//            EstimationException, EstimationProblem

/**
 * @deprecated Interface Estimator is deprecated
 */

public interface Estimator
{

    public abstract void estimate(EstimationProblem estimationproblem)
        throws EstimationException;

    public abstract double getRMS(EstimationProblem estimationproblem);

    public abstract double[][] getCovariances(EstimationProblem estimationproblem)
        throws EstimationException;

    public abstract double[] guessParametersErrors(EstimationProblem estimationproblem)
        throws EstimationException;
}
