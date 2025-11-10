// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearOptimizer.java

package org.apache.commons.math3.optim.linear;

import java.util.Collection;
import java.util.Collections;
import org.apache.commons.math3.exception.TooManyIterationsException;
import org.apache.commons.math3.optim.OptimizationData;
import org.apache.commons.math3.optim.PointValuePair;
import org.apache.commons.math3.optim.nonlinear.scalar.MultivariateOptimizer;

// Referenced classes of package org.apache.commons.math3.optim.linear:
//            LinearObjectiveFunction, LinearConstraintSet, NonNegativeConstraint

public abstract class LinearOptimizer extends MultivariateOptimizer
{

    protected LinearOptimizer()
    {
        super(null);
    }

    protected boolean isRestrictedToNonNegative()
    {
        return nonNegative;
    }

    protected LinearObjectiveFunction getFunction()
    {
        return function;
    }

    protected Collection getConstraints()
    {
        return Collections.unmodifiableCollection(linearConstraints);
    }

    public transient PointValuePair optimize(OptimizationData optData[])
        throws TooManyIterationsException
    {
        return super.optimize(optData);
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof LinearObjectiveFunction)
            {
                function = (LinearObjectiveFunction)data;
                continue;
            }
            if(data instanceof LinearConstraintSet)
            {
                linearConstraints = ((LinearConstraintSet)data).getConstraints();
                continue;
            }
            if(data instanceof NonNegativeConstraint)
                nonNegative = ((NonNegativeConstraint)data).isRestrictedToNonNegative();
        }

    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    private LinearObjectiveFunction function;
    private Collection linearConstraints;
    private boolean nonNegative;
}
