// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Weight.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.linear.*;

// Referenced classes of package org.apache.commons.math3.optimization:
//            OptimizationData

/**
 * @deprecated Class Weight is deprecated
 */

public class Weight
    implements OptimizationData
{

    public Weight(double weight[])
    {
        weightMatrix = new DiagonalMatrix(weight);
    }

    public Weight(RealMatrix weight)
    {
        if(weight.getColumnDimension() != weight.getRowDimension())
        {
            throw new NonSquareMatrixException(weight.getColumnDimension(), weight.getRowDimension());
        } else
        {
            weightMatrix = weight.copy();
            return;
        }
    }

    public RealMatrix getWeight()
    {
        return weightMatrix.copy();
    }

    private final RealMatrix weightMatrix;
}
