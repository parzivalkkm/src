// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JacobianFunction.java

package org.apache.commons.math3.analysis.differentiation;

import org.apache.commons.math3.analysis.MultivariateMatrixFunction;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            DerivativeStructure, MultivariateDifferentiableVectorFunction

public class JacobianFunction
    implements MultivariateMatrixFunction
{

    public JacobianFunction(MultivariateDifferentiableVectorFunction f)
    {
        this.f = f;
    }

    public double[][] value(double point[])
    {
        DerivativeStructure dsX[] = new DerivativeStructure[point.length];
        for(int i = 0; i < point.length; i++)
            dsX[i] = new DerivativeStructure(point.length, 1, i, point[i]);

        DerivativeStructure dsY[] = f.value(dsX);
        double y[][] = new double[dsY.length][point.length];
        int orders[] = new int[point.length];
        for(int i = 0; i < dsY.length; i++)
        {
            for(int j = 0; j < point.length; j++)
            {
                orders[j] = 1;
                y[i][j] = dsY[i].getPartialDerivative(orders);
                orders[j] = 0;
            }

        }

        return y;
    }

    private final MultivariateDifferentiableVectorFunction f;
}
