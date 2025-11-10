// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterJacobianWrapper.java

package org.apache.commons.math3.ode;

import java.util.*;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MaxCountExceededException;

// Referenced classes of package org.apache.commons.math3.ode:
//            ParameterJacobianProvider, ParameterConfiguration, ParameterizedODE, FirstOrderDifferentialEquations

class ParameterJacobianWrapper
    implements ParameterJacobianProvider
{

    public ParameterJacobianWrapper(FirstOrderDifferentialEquations fode, ParameterizedODE pode, ParameterConfiguration paramsAndSteps[])
    {
        this.fode = fode;
        this.pode = pode;
        ParameterConfiguration arr$[] = paramsAndSteps;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            ParameterConfiguration param = arr$[i$];
            String name = param.getParameterName();
            if(pode.isSupported(name))
                hParam.put(name, Double.valueOf(param.getHP()));
        }

    }

    public Collection getParametersNames()
    {
        return pode.getParametersNames();
    }

    public boolean isSupported(String name)
    {
        return pode.isSupported(name);
    }

    public void computeParameterJacobian(double t, double y[], double yDot[], String paramName, double dFdP[])
        throws DimensionMismatchException, MaxCountExceededException
    {
        int n = fode.getDimension();
        if(pode.isSupported(paramName))
        {
            double tmpDot[] = new double[n];
            double p = pode.getParameter(paramName);
            double hP = ((Double)hParam.get(paramName)).doubleValue();
            pode.setParameter(paramName, p + hP);
            fode.computeDerivatives(t, y, tmpDot);
            for(int i = 0; i < n; i++)
                dFdP[i] = (tmpDot[i] - yDot[i]) / hP;

            pode.setParameter(paramName, p);
        } else
        {
            Arrays.fill(dFdP, 0, n, 0.0D);
        }
    }

    private final FirstOrderDifferentialEquations fode;
    private final ParameterizedODE pode;
    private final Map hParam = new HashMap();
}
