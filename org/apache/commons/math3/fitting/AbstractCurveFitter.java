// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCurveFitter.java

package org.apache.commons.math3.fitting;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresOptimizer;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresProblem;
import org.apache.commons.math3.fitting.leastsquares.LevenbergMarquardtOptimizer;
import org.apache.commons.math3.linear.RealVector;

// Referenced classes of package org.apache.commons.math3.fitting:
//            WeightedObservedPoint

public abstract class AbstractCurveFitter
{
    protected static class TheoreticalValuesFunction
    {

        public MultivariateVectorFunction getModelFunction()
        {
            return new MultivariateVectorFunction() {

                public double[] value(double p[])
                {
                    int len = points.length;
                    double values[] = new double[len];
                    for(int i = 0; i < len; i++)
                        values[i] = f.value(points[i], p);

                    return values;
                }

                final TheoreticalValuesFunction this$0;

                
                {
                    this$0 = TheoreticalValuesFunction.this;
                    super();
                }
            }
;
        }

        public MultivariateMatrixFunction getModelFunctionJacobian()
        {
            return new MultivariateMatrixFunction() {

                public double[][] value(double p[])
                {
                    int len = points.length;
                    double jacobian[][] = new double[len][];
                    for(int i = 0; i < len; i++)
                        jacobian[i] = f.gradient(points[i], p);

                    return jacobian;
                }

                final TheoreticalValuesFunction this$0;

                
                {
                    this$0 = TheoreticalValuesFunction.this;
                    super();
                }
            }
;
        }

        private final ParametricUnivariateFunction f;
        private final double points[];



        public TheoreticalValuesFunction(ParametricUnivariateFunction f, Collection observations)
        {
            this.f = f;
            int len = observations.size();
            points = new double[len];
            int i = 0;
            for(Iterator i$ = observations.iterator(); i$.hasNext();)
            {
                WeightedObservedPoint obs = (WeightedObservedPoint)i$.next();
                points[i++] = obs.getX();
            }

        }
    }


    public AbstractCurveFitter()
    {
    }

    public double[] fit(Collection points)
    {
        return getOptimizer().optimize(getProblem(points)).getPoint().toArray();
    }

    protected LeastSquaresOptimizer getOptimizer()
    {
        return new LevenbergMarquardtOptimizer();
    }

    protected abstract LeastSquaresProblem getProblem(Collection collection);
}
