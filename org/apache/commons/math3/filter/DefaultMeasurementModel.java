// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMeasurementModel.java

package org.apache.commons.math3.filter;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;

// Referenced classes of package org.apache.commons.math3.filter:
//            MeasurementModel

public class DefaultMeasurementModel
    implements MeasurementModel
{

    public DefaultMeasurementModel(double measMatrix[][], double measNoise[][])
        throws NullArgumentException, NoDataException, DimensionMismatchException
    {
        this(((RealMatrix) (new Array2DRowRealMatrix(measMatrix))), ((RealMatrix) (new Array2DRowRealMatrix(measNoise))));
    }

    public DefaultMeasurementModel(RealMatrix measMatrix, RealMatrix measNoise)
    {
        measurementMatrix = measMatrix;
        measurementNoise = measNoise;
    }

    public RealMatrix getMeasurementMatrix()
    {
        return measurementMatrix;
    }

    public RealMatrix getMeasurementNoise()
    {
        return measurementNoise;
    }

    private RealMatrix measurementMatrix;
    private RealMatrix measurementNoise;
}
