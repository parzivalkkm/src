// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CurveFitter.java

package org.apache.commons.math3.optimization.fitting;

import java.util.*;
import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableVectorFunction;
import org.apache.commons.math3.optimization.*;

// Referenced classes of package org.apache.commons.math3.optimization.fitting:
//            WeightedObservedPoint

/**
 * @deprecated Class CurveFitter is deprecated
 */

public class CurveFitter
{
    private class TheoreticalValuesFunction
        implements MultivariateDifferentiableVectorFunction
    {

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

        public DerivativeStructure[] value(DerivativeStructure point[])
        {
            double parameters[] = new double[point.length];
            for(int k = 0; k < point.length; k++)
                parameters[k] = point[k].getValue();

            DerivativeStructure values[] = new DerivativeStructure[observations.size()];
            int i = 0;
            for(Iterator i$ = observations.iterator(); i$.hasNext();)
            {
                WeightedObservedPoint observed = (WeightedObservedPoint)i$.next();
                DerivativeStructure vi = new DerivativeStructure(point.length, 1, f.value(observed.getX(), parameters));
                for(int k = 0; k < point.length; k++)
                    vi = vi.add(new DerivativeStructure(point.length, 1, k, 0.0D));

                values[i++] = vi;
            }

            return values;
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

    /**
     * @deprecated Class OldTheoreticalValuesFunction is deprecated
     */

    private class OldTheoreticalValuesFunction
        implements DifferentiableMultivariateVectorFunction
    {

        public MultivariateMatrixFunction jacobian()
        {
            return new MultivariateMatrixFunction() {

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

                final OldTheoreticalValuesFunction this$1;

                
                {
                    this$1 = OldTheoreticalValuesFunction.this;
                    super();
                }
            }
;
        }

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

        private final ParametricUnivariateFunction f;
        final CurveFitter this$0;


        public OldTheoreticalValuesFunction(ParametricUnivariateFunction f)
        {
            this$0 = CurveFitter.this;
            super();
            this.f = f;
        }
    }


    /**
     * @deprecated Method CurveFitter is deprecated
     */

    public CurveFitter(DifferentiableMultivariateVectorOptimizer optimizer)
    {
        oldOptimizer = optimizer;
        this.optimizer = null;
        observations = new ArrayList();
    }

    public CurveFitter(MultivariateDifferentiableVectorOptimizer optimizer)
    {
        oldOptimizer = null;
        this.optimizer = optimizer;
        observations = new ArrayList();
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

        PointVectorValuePair optimum;
        if(optimizer == null)
            optimum = oldOptimizer.optimize(maxEval, new OldTheoreticalValuesFunction(f), target, weights, initialGuess);
        else
            optimum = optimizer.optimize(maxEval, new TheoreticalValuesFunction(f), target, weights, initialGuess);
        return optimum.getPointRef();
    }

    /**
     * @deprecated Field oldOptimizer is deprecated
     */
    private final DifferentiableMultivariateVectorOptimizer oldOptimizer;
    private final MultivariateDifferentiableVectorOptimizer optimizer;
    private final List observations;

}
