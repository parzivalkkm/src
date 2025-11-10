// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CurveFitter.java

package org.apache.commons.math3.fitting;

import java.util.*;
import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.optim.*;
import org.apache.commons.math3.optim.nonlinear.vector.*;

// Referenced classes of package org.apache.commons.math3.fitting:
//            WeightedObservedPoint

/**
 * @deprecated Class CurveFitter is deprecated
 */

public class CurveFitter
{
    private class TheoreticalValuesFunction
    {

        public ModelFunction getModelFunction()
        {
            return new ModelFunction(new MultivariateVectorFunction() {

                public double[] value(double point[])
                {
                    double values[] = new double[observations.size()];
                    int i = 0;
                    for(Iterator i$ = observations.iterator(); i$.hasNext();)
                    {
                        WeightedObservedPoint observed = (WeightedObservedPoint)i$.next();
                        values[i++] = f.value(observed.getX(), point);
                    }

                    return values;
                }

                final TheoreticalValuesFunction this$1;

                
                {
                    this$1 = TheoreticalValuesFunction.this;
                    super();
                }
            }
);
        }

        public ModelFunctionJacobian getModelFunctionJacobian()
        {
            return new ModelFunctionJacobian(new MultivariateMatrixFunction() {

                public double[][] value(double point[])
                {
                    double jacobian[][] = new double[observations.size()][];
                    int i = 0;
                    for(Iterator i$ = observations.iterator(); i$.hasNext();)
                    {
                        WeightedObservedPoint observed = (WeightedObservedPoint)i$.next();
                        jacobian[i++] = f.gradient(observed.getX(), point);
                    }

                    return jacobian;
                }

                final TheoreticalValuesFunction this$1;

                
                {
                    this$1 = TheoreticalValuesFunction.this;
                    super();
                }
            }
);
        }

        private final ParametricUnivariateFunction f;
        final CurveFitter this$0;


        public TheoreticalValuesFunction(ParametricUnivariateFunction f)
        {
            this$0 = CurveFitter.this;
            super();
            this.f = f;
        }
    }


    public CurveFitter(MultivariateVectorOptimizer optimizer)
    {
        this.optimizer = optimizer;
    }

    public void addObservedPoint(double x, double y)
    {
        addObservedPoint(1.0D, x, y);
    }

    public void addObservedPoint(double weight, double x, double y)
    {
        observations.add(new WeightedObservedPoint(weight, x, y));
    }

    public void addObservedPoint(WeightedObservedPoint observed)
    {
        observations.add(observed);
    }

    public WeightedObservedPoint[] getObservations()
    {
        return (WeightedObservedPoint[])observations.toArray(new WeightedObservedPoint[observations.size()]);
    }

    public void clearObservations()
    {
        observations.clear();
    }

    public double[] fit(ParametricUnivariateFunction f, double initialGuess[])
    {
        return fit(0x7fffffff, f, initialGuess);
    }

    public double[] fit(int maxEval, ParametricUnivariateFunction f, double initialGuess[])
    {
        double target[] = new double[observations.size()];
        double weights[] = new double[observations.size()];
        int i = 0;
        for(Iterator i$ = observations.iterator(); i$.hasNext();)
        {
            WeightedObservedPoint point = (WeightedObservedPoint)i$.next();
            target[i] = point.getY();
            weights[i] = point.getWeight();
            i++;
        }

        TheoreticalValuesFunction model = new TheoreticalValuesFunction(f);
        PointVectorValuePair optimum = optimizer.optimize(new OptimizationData[] {
            new MaxEval(maxEval), model.getModelFunction(), model.getModelFunctionJacobian(), new Target(target), new Weight(weights), new InitialGuess(initialGuess)
        });
        return optimum.getPointRef();
    }

    private final MultivariateVectorOptimizer optimizer;
    private final List observations = new ArrayList();

}
