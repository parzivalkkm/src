// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiStartMultivariateOptimizer.java

package org.apache.commons.math3.optim.nonlinear.scalar;

import java.util.*;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.optim.BaseMultiStartMultivariateOptimizer;
import org.apache.commons.math3.optim.PointValuePair;
import org.apache.commons.math3.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.scalar:
//            MultivariateOptimizer, GoalType

public class MultiStartMultivariateOptimizer extends BaseMultiStartMultivariateOptimizer
{

    public MultiStartMultivariateOptimizer(MultivariateOptimizer optimizer, int starts, RandomVectorGenerator generator)
        throws NullArgumentException, NotStrictlyPositiveException
    {
        super(optimizer, starts, generator);
        this.optimizer = optimizer;
    }

    public PointValuePair[] getOptima()
    {
        Collections.sort(optima, getPairComparator());
        return (PointValuePair[])optima.toArray(new PointValuePair[0]);
    }

    protected void store(PointValuePair optimum)
    {
        optima.add(optimum);
    }

    protected void clear()
    {
        optima.clear();
    }

    private Comparator getPairComparator()
    {
        return new Comparator() {

            public int compare(PointValuePair o1, PointValuePair o2)
            {
                if(o1 == null)
                    return o2 != null ? 1 : 0;
                if(o2 == null)
                {
                    return -1;
                } else
                {
                    double v1 = ((Double)o1.getValue()).doubleValue();
                    double v2 = ((Double)o2.getValue()).doubleValue();
                    return optimizer.getGoalType() != GoalType.MINIMIZE ? Double.compare(v2, v1) : Double.compare(v1, v2);
                }
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((PointValuePair)x0, (PointValuePair)x1);
            }

            final MultiStartMultivariateOptimizer this$0;

            
            {
                this$0 = MultiStartMultivariateOptimizer.this;
                super();
            }
        }
;
    }

    protected volatile void store(Object x0)
    {
        store((PointValuePair)x0);
    }

    public volatile Object[] getOptima()
    {
        return getOptima();
    }

    private final MultivariateOptimizer optimizer;
    private final List optima = new ArrayList();

}
