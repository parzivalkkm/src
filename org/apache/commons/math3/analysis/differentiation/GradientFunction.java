// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientFunction.java

package org.apache.commons.math3.analysis.differentiation;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            DerivativeStructure, MultivariateDifferentiableFunction

public class GradientFunction
    implements MultivariateVectorFunction
{

    public GradientFunction(MultivariateDifferentiableFunction f)
    {
        this.f = f;
    }

    public double[] value(double point[])
    {
        DerivativeStructure dsX[] = new DerivativeStructure[point.length];
        for(int i = 0; i < point.length; i++)
            dsX[i] = new DerivativeStructure(point.length, 1, i, point[i]);

        DerivativeStructure dsY = f.value(dsX);
        double y[] = new double[point.length];
        int orders[] = new int[point.length];
        for(int i = 0; i < point.length; i++)
        {
            orders[i] = 1;
            y[i] = dsY.getPartialDerivative(orders);
            orders[i] = 0;
        }

        return y;
    }

    private final MultivariateDifferentiableFunction f;
}
