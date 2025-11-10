// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KalmanFilter.java

package org.apache.commons.math3.filter;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.filter:
//            ProcessModel, MeasurementModel

public class KalmanFilter
{

    public KalmanFilter(ProcessModel process, MeasurementModel measurement)
        throws NullArgumentException, NonSquareMatrixException, DimensionMismatchException, MatrixDimensionMismatchException
    {
        MathUtils.checkNotNull(process);
        MathUtils.checkNotNull(measurement);
        processModel = process;
        measurementModel = measurement;
        transitionMatrix = processModel.getStateTransitionMatrix();
        MathUtils.checkNotNull(transitionMatrix);
        transitionMatrixT = transitionMatrix.transpose();
        if(processModel.getControlMatrix() == null)
            controlMatrix = new Array2DRowRealMatrix();
        else
            controlMatrix = processModel.getControlMatrix();
        measurementMatrix = measurementModel.getMeasurementMatrix();
        MathUtils.checkNotNull(measurementMatrix);
        measurementMatrixT = measurementMatrix.transpose();
        RealMatrix processNoise = processModel.getProcessNoise();
        MathUtils.checkNotNull(processNoise);
        RealMatrix measNoise = measurementModel.getMeasurementNoise();
        MathUtils.checkNotNull(measNoise);
        if(processModel.getInitialStateEstimate() == null)
            stateEstimation = new ArrayRealVector(transitionMatrix.getColumnDimension());
        else
            stateEstimation = processModel.getInitialStateEstimate();
        if(transitionMatrix.getColumnDimension() != stateEstimation.getDimension())
            throw new DimensionMismatchException(transitionMatrix.getColumnDimension(), stateEstimation.getDimension());
        if(processModel.getInitialErrorCovariance() == null)
            errorCovariance = processNoise.copy();
        else
            errorCovariance = processModel.getInitialErrorCovariance();
        if(!transitionMatrix.isSquare())
            throw new NonSquareMatrixException(transitionMatrix.getRowDimension(), transitionMatrix.getColumnDimension());
        if(controlMatrix != null && controlMatrix.getRowDimension() > 0 && controlMatrix.getColumnDimension() > 0 && controlMatrix.getRowDimension() != transitionMatrix.getRowDimension())
            throw new MatrixDimensionMismatchException(controlMatrix.getRowDimension(), controlMatrix.getColumnDimension(), transitionMatrix.getRowDimension(), controlMatrix.getColumnDimension());
        MatrixUtils.checkAdditionCompatible(transitionMatrix, processNoise);
        if(measurementMatrix.getColumnDimension() != transitionMatrix.getRowDimension())
            throw new MatrixDimensionMismatchException(measurementMatrix.getRowDimension(), measurementMatrix.getColumnDimension(), measurementMatrix.getRowDimension(), transitionMatrix.getRowDimension());
        if(measNoise.getRowDimension() != measurementMatrix.getRowDimension())
            throw new MatrixDimensionMismatchException(measNoise.getRowDimension(), measNoise.getColumnDimension(), measurementMatrix.getRowDimension(), measNoise.getColumnDimension());
        else
            return;
    }

    public int getStateDimension()
    {
        return stateEstimation.getDimension();
    }

    public int getMeasurementDimension()
    {
        return measurementMatrix.getRowDimension();
    }

    public double[] getStateEstimation()
    {
        return stateEstimation.toArray();
    }

    public RealVector getStateEstimationVector()
    {
        return stateEstimation.copy();
    }

    public double[][] getErrorCovariance()
    {
        return errorCovariance.getData();
    }

    public RealMatrix getErrorCovarianceMatrix()
    {
        return errorCovariance.copy();
    }

    public void predict()
    {
        predict((RealVector)null);
    }

    public void predict(double u[])
        throws DimensionMismatchException
    {
        predict(((RealVector) (new ArrayRealVector(u, false))));
    }

    public void predict(RealVector u)
        throws DimensionMismatchException
    {
        if(u != null && u.getDimension() != controlMatrix.getColumnDimension())
            throw new DimensionMismatchException(u.getDimension(), controlMatrix.getColumnDimension());
        stateEstimation = transitionMatrix.operate(stateEstimation);
        if(u != null)
            stateEstimation = stateEstimation.add(controlMatrix.operate(u));
        errorCovariance = transitionMatrix.multiply(errorCovariance).multiply(transitionMatrixT).add(processModel.getProcessNoise());
    }

    public void correct(double z[])
        throws NullArgumentException, DimensionMismatchException, SingularMatrixException
    {
        correct(((RealVector) (new ArrayRealVector(z, false))));
    }

    public void correct(RealVector z)
        throws NullArgumentException, DimensionMismatchException, SingularMatrixException
    {
        MathUtils.checkNotNull(z);
        if(z.getDimension() != measurementMatrix.getRowDimension())
        {
            throw new DimensionMismatchException(z.getDimension(), measurementMatrix.getRowDimension());
        } else
        {
            RealMatrix s = measurementMatrix.multiply(errorCovariance).multiply(measurementMatrixT).add(measurementModel.getMeasurementNoise());
            RealVector innovation = z.subtract(measurementMatrix.operate(stateEstimation));
            RealMatrix kalmanGain = (new CholeskyDecomposition(s)).getSolver().solve(measurementMatrix.multiply(errorCovariance.transpose())).transpose();
            stateEstimation = stateEstimation.add(kalmanGain.operate(innovation));
            RealMatrix identity = MatrixUtils.createRealIdentityMatrix(kalmanGain.getRowDimension());
            errorCovariance = identity.subtract(kalmanGain.multiply(measurementMatrix)).multiply(errorCovariance);
            return;
        }
    }

    private final ProcessModel processModel;
    private final MeasurementModel measurementModel;
    private RealMatrix transitionMatrix;
    private RealMatrix transitionMatrixT;
    private RealMatrix controlMatrix;
    private RealMatrix measurementMatrix;
    private RealMatrix measurementMatrixT;
    private RealVector stateEstimation;
    private RealMatrix errorCovariance;
}
