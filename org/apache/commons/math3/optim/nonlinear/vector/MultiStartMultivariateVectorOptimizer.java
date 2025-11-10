// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiStartMultivariateVectorOptimizer.java

package org.apache.commons.math3.optim.nonlinear.vector;

import java.util.*;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.BaseMultiStartMultivariateOptimizer;
import org.apache.commons.math3.optim.PointVectorValuePair;
import org.apache.commons.math3.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.vector:
//            MultivariateVectorOptimizer

/**
 * @deprecated Class MultiStartMultivariateVectorOptimizer is deprecated
 */

public class MultiStartMultivariateVectorOptimizer extends BaseMultiStartMultivariateOptimizer
{

    public MultiStartMultivariateVectorOptimizer(MultivariateVectorOptimizer optimizer, int starts, RandomVectorGenerator generator)
        throws NullArgumentException, NotStrictlyPositiveException
    {
        super(optimizer, starts, generator);
        this.optimizer = optimizer;
    }

    public PointVectorValuePair[] getOptima()
    {
        Collections.sort(optima, getPairComparator());
        return (PointVectorValuePair[])optima.toArray(new PointVectorValuePair[0]);
    }

    protected void store(PointVectorValuePair optimum)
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

            public int compare(PointVectorValuePair o1, PointVectorValuePair o2)
            {
                if(o1 == null)
                    return o2 != null ? 1 : 0;
                if(o2 == null)
                    return -1;
                else
                    return Double.compare(weightedResidual(o1), weightedResidual(o2));
            }

            private double weightedResidual(PointVectorValuePair pv)
            {
                RealVector v = new ArrayRealVector(pv.getValueRef(), false);
                RealVector r = target.subtract(v);
                return r.dotProduct(weight.operate(r));
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((PointVectorValuePair)x0, (PointVectorValuePair)x1);
            }

            private final RealVector target;
            private final RealMatrix weight;
            final MultiStartMultivariateVectorOptimizer this$0;

            
            {
                this$0 = MultiStartMultivariateVectorOptimizer.this;
                super();
                target = new ArrayRealVector(optimizer.getTarget(), false);
                weight = optimizer.getWeight();
            }
        }
;
    }

    protected volatile void store(Object x0)
    {
        store((PointVectorValuePair)x0);
    }

    public volatile Object[] getOptima()
    {
        return getOptima();
    }

    private final MultivariateVectorOptimizer optimizer;
    private final List optima = new ArrayList();

}
