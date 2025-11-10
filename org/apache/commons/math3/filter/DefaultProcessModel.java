// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultProcessModel.java

package org.apache.commons.math3.filter;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.*;

// Referenced classes of package org.apache.commons.math3.filter:
//            ProcessModel

public class DefaultProcessModel
    implements ProcessModel
{

    public DefaultProcessModel(double stateTransition[][], double control[][], double processNoise[][], double initialStateEstimate[], double initialErrorCovariance[][])
        throws NullArgumentException, NoDataException, DimensionMismatchException
    {
        this(((RealMatrix) (new Array2DRowRealMatrix(stateTransition))), ((RealMatrix) (new Array2DRowRealMatrix(control))), ((RealMatrix) (new Array2DRowRealMatrix(processNoise))), ((RealVector) (new ArrayRealVector(initialStateEstimate))), ((RealMatrix) (new Array2DRowRealMatrix(initialErrorCovariance))));
    }

    public DefaultProcessModel(double stateTransition[][], double control[][], double processNoise[][])
        throws NullArgumentException, NoDataException, DimensionMismatchException
    {
        this(((RealMatrix) (new Array2DRowRealMatrix(stateTransition))), ((RealMatrix) (new Array2DRowRealMatrix(control))), ((RealMatrix) (new Array2DRowRealMatrix(processNoise))), ((RealVector) (null)), ((RealMatrix) (null)));
    }

    public DefaultProcessModel(RealMatrix stateTransition, RealMatrix control, RealMatrix processNoise, RealVector initialStateEstimate, RealMatrix initialErrorCovariance)
    {
        stateTransitionMatrix = stateTransition;
        controlMatrix = control;
        processNoiseCovMatrix = processNoise;
        initialStateEstimateVector = initialStateEstimate;
        initialErrorCovMatrix = initialErrorCovariance;
    }

    public RealMatrix getStateTransitionMatrix()
    {
        return stateTransitionMatrix;
    }

    public RealMatrix getControlMatrix()
    {
        return controlMatrix;
    }

    public RealMatrix getProcessNoise()
    {
        return processNoiseCovMatrix;
    }

    public RealVector getInitialStateEstimate()
    {
        return initialStateEstimateVector;
    }

    public RealMatrix getInitialErrorCovariance()
    {
        return initialErrorCovMatrix;
    }

    private RealMatrix stateTransitionMatrix;
    private RealMatrix controlMatrix;
    private RealMatrix processNoiseCovMatrix;
    private RealVector initialStateEstimateVector;
    private RealMatrix initialErrorCovMatrix;
}
