// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeastSquaresFactory.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.analysis.MultivariateMatrixFunction;
import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.*;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            LeastSquaresProblem, MultivariateJacobianFunction, ParameterValidator, ValueAndJacobianFunction, 
//            LeastSquaresAdapter, DenseWeightedEvaluation, AbstractEvaluation

public class LeastSquaresFactory
{
    private static class LocalLeastSquaresProblem extends AbstractOptimizationProblem
        implements LeastSquaresProblem
    {
        private static class LazyUnweightedEvaluation extends AbstractEvaluation
        {

            public RealMatrix getJacobian()
            {
                return model.computeJacobian(point.toArray());
            }

            public RealVector getPoint()
            {
                return point;
            }

            public RealVector getResiduals()
            {
                return target.subtract(model.computeValue(point.toArray()));
            }

            private final RealVector point;
            private final ValueAndJacobianFunction model;
            private final RealVector target;

            private LazyUnweightedEvaluation(ValueAndJacobianFunction model, RealVector target, RealVector point)
            {
                super(target.getDimension());
                this.model = model;
                this.point = point;
                this.target = target;
            }

        }

        private static class UnweightedEvaluation extends AbstractEvaluation
        {

            public RealMatrix getJacobian()
            {
                return jacobian;
            }

            public RealVector getPoint()
            {
                return point;
            }

            public RealVector getResiduals()
            {
                return residuals;
            }

            private final RealVector point;
            private final RealMatrix jacobian;
            private final RealVector residuals;

            private UnweightedEvaluation(RealVector values, RealMatrix jacobian, RealVector target, RealVector point)
            {
                super(target.getDimension());
                this.jacobian = jacobian;
                this.point = point;
                residuals = target.subtract(values);
            }

        }


        public int getObservationSize()
        {
            return target.getDimension();
        }

        public int getParameterSize()
        {
            return start.getDimension();
        }

        public RealVector getStart()
        {
            return start != null ? start.copy() : null;
        }

        public LeastSquaresProblem.Evaluation evaluate(RealVector point)
        {
            RealVector p = paramValidator != null ? paramValidator.validate(point.copy()) : point.copy();
            if(lazyEvaluation)
            {
                return new LazyUnweightedEvaluation((ValueAndJacobianFunction)model, target, p);
            } else
            {
                Pair value = model.value(p);
                return new UnweightedEvaluation((RealVector)value.getFirst(), (RealMatrix)value.getSecond(), target, p);
            }
        }

        private final RealVector target;
        private final MultivariateJacobianFunction model;
        private final RealVector start;
        private final boolean lazyEvaluation;
        private final ParameterValidator paramValidator;

        LocalLeastSquaresProblem(MultivariateJacobianFunction model, RealVector target, RealVector start, ConvergenceChecker checker, int maxEvaluations, int maxIterations, boolean lazyEvaluation, 
                ParameterValidator paramValidator)
        {
            super(maxEvaluations, maxIterations, checker);
            this.target = target;
            this.model = model;
            this.start = start;
            this.lazyEvaluation = lazyEvaluation;
            this.paramValidator = paramValidator;
            if(lazyEvaluation && !(model instanceof ValueAndJacobianFunction))
                throw new MathIllegalStateException(LocalizedFormats.INVALID_IMPLEMENTATION, new Object[] {
                    model.getClass().getName()
                });
            else
                return;
        }
    }

    private static class LocalValueAndJacobianFunction
        implements ValueAndJacobianFunction
    {

        public Pair value(RealVector point)
        {
            double p[] = point.toArray();
            return new Pair(computeValue(p), computeJacobian(p));
        }

        public RealVector computeValue(double params[])
        {
            return new ArrayRealVector(value.value(params), false);
        }

        public RealMatrix computeJacobian(double params[])
        {
            return new Array2DRowRealMatrix(jacobian.value(params), false);
        }

        private final MultivariateVectorFunction value;
        private final MultivariateMatrixFunction jacobian;

        LocalValueAndJacobianFunction(MultivariateVectorFunction value, MultivariateMatrixFunction jacobian)
        {
            this.value = value;
            this.jacobian = jacobian;
        }
    }


    private LeastSquaresFactory()
    {
    }

    public static LeastSquaresProblem create(MultivariateJacobianFunction model, RealVector observed, RealVector start, RealMatrix weight, ConvergenceChecker checker, int maxEvaluations, int maxIterations, boolean lazyEvaluation, 
            ParameterValidator paramValidator)
    {
        LeastSquaresProblem p = new LocalLeastSquaresProblem(model, observed, start, checker, maxEvaluations, maxIterations, lazyEvaluation, paramValidator);
        if(weight != null)
            return weightMatrix(p, weight);
        else
            return p;
    }

    public static LeastSquaresProblem create(MultivariateJacobianFunction model, RealVector observed, RealVector start, ConvergenceChecker checker, int maxEvaluations, int maxIterations)
    {
        return create(model, observed, start, null, checker, maxEvaluations, maxIterations, false, null);
    }

    public static LeastSquaresProblem create(MultivariateJacobianFunction model, RealVector observed, RealVector start, RealMatrix weight, ConvergenceChecker checker, int maxEvaluations, int maxIterations)
    {
        return weightMatrix(create(model, observed, start, checker, maxEvaluations, maxIterations), weight);
    }

    public static LeastSquaresProblem create(MultivariateVectorFunction model, MultivariateMatrixFunction jacobian, double observed[], double start[], RealMatrix weight, ConvergenceChecker checker, int maxEvaluations, int maxIterations)
    {
        return create(model(model, jacobian), ((RealVector) (new ArrayRealVector(observed, false))), ((RealVector) (new ArrayRealVector(start, false))), weight, checker, maxEvaluations, maxIterations);
    }

    public static LeastSquaresProblem weightMatrix(LeastSquaresProblem problem, RealMatrix weights)
    {
        RealMatrix weightSquareRoot = squareRoot(weights);
        return new LeastSquaresAdapter(problem, weightSquareRoot) {

            public LeastSquaresProblem.Evaluation evaluate(RealVector point)
            {
                return new DenseWeightedEvaluation(super.evaluate(point), weightSquareRoot);
            }

            final RealMatrix val$weightSquareRoot;

            
            {
                weightSquareRoot = realmatrix;
                super(x0);
            }
        }
;
    }

    public static LeastSquaresProblem weightDiagonal(LeastSquaresProblem problem, RealVector weights)
    {
        return weightMatrix(problem, new DiagonalMatrix(weights.toArray()));
    }

    public static LeastSquaresProblem countEvaluations(LeastSquaresProblem problem, Incrementor counter)
    {
        return new LeastSquaresAdapter(problem, counter) {

            public LeastSquaresProblem.Evaluation evaluate(RealVector point)
            {
                counter.incrementCount();
                return super.evaluate(point);
            }

            final Incrementor val$counter;

            
            {
                counter = incrementor;
                super(x0);
            }
        }
;
    }

    public static ConvergenceChecker evaluationChecker(ConvergenceChecker checker)
    {
        return new ConvergenceChecker(checker) {

            public boolean converged(int iteration, LeastSquaresProblem.Evaluation previous, LeastSquaresProblem.Evaluation current)
            {
                return checker.converged(iteration, new PointVectorValuePair(previous.getPoint().toArray(), previous.getResiduals().toArray(), false), new PointVectorValuePair(current.getPoint().toArray(), current.getResiduals().toArray(), false));
            }

            public volatile boolean converged(int x0, Object x1, Object x2)
            {
                return converged(x0, (LeastSquaresProblem.Evaluation)x1, (LeastSquaresProblem.Evaluation)x2);
            }

            final ConvergenceChecker val$checker;

            
            {
                checker = convergencechecker;
                super();
            }
        }
;
    }

    private static RealMatrix squareRoot(RealMatrix m)
    {
        if(m instanceof DiagonalMatrix)
        {
            int dim = m.getRowDimension();
            RealMatrix sqrtM = new DiagonalMatrix(dim);
            for(int i = 0; i < dim; i++)
                sqrtM.setEntry(i, i, FastMath.sqrt(m.getEntry(i, i)));

            return sqrtM;
        } else
        {
            EigenDecomposition dec = new EigenDecomposition(m);
            return dec.getSquareRoot();
        }
    }

    public static MultivariateJacobianFunction model(MultivariateVectorFunction value, MultivariateMatrixFunction jacobian)
    {
        return new LocalValueAndJacobianFunction(value, jacobian);
    }
}
