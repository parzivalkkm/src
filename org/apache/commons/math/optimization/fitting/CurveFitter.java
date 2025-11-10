// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CurveFitter.java

package org.apache.commons.math.optimization.fitting;

import java.util.*;
import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.analysis.DifferentiableMultivariateVectorialFunction;
import org.apache.commons.math.analysis.MultivariateMatrixFunction;
import org.apache.commons.math.optimization.*;

// Referenced classes of package org.apache.commons.math.optimization.fitting:
//            WeightedObservedPoint, ParametricRealFunction

public class CurveFitter
{
    private class TheoreticalValuesFunction
        implements DifferentiableMultivariateVectorialFunction
    {

        public MultivariateMatrixFunction jacobian()
        {
            return new MultivariateMatrixFunction() {

                public double[][] value(double point[])
                    throws FunctionEvaluationException, IllegalArgumentException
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
;
        }

        public double[] value(double point[])
            throws FunctionEvaluationException, IllegalArgumentException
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

        private final ParametricRealFunction f;
        final CurveFitter this$0;


        public TheoreticalValuesFunction(ParametricRealFunction f)
        {
            this$0 = CurveFitter.this;
            super();
            this.f = f;
        }
    }


    public CurveFitter(DifferentiableMultivariateVectorialOptimizer optimizer)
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

    public double[] fit(ParametricRealFunction f, double initialGuess[])
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException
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

        VectorialPointValuePair optimum = optimizer.optimize(new TheoreticalValuesFunction(f), target, weights, initialGuess);
        return optimum.getPointRef();
    }

    private final DifferentiableMultivariateVectorialOptimizer optimizer;
    private final List observations = new ArrayList();

}
