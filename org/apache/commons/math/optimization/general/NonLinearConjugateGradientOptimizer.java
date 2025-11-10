// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonLinearConjugateGradientOptimizer.java

package org.apache.commons.math.optimization.general;

import org.apache.commons.math.ConvergenceException;
import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.analysis.UnivariateRealFunction;
import org.apache.commons.math.analysis.solvers.BrentSolver;
import org.apache.commons.math.analysis.solvers.UnivariateRealSolver;
import org.apache.commons.math.optimization.*;

// Referenced classes of package org.apache.commons.math.optimization.general:
//            AbstractScalarDifferentiableOptimizer, Preconditioner, ConjugateGradientFormula

public class NonLinearConjugateGradientOptimizer extends AbstractScalarDifferentiableOptimizer
    implements DifferentiableMultivariateRealOptimizer
{
    private class LineSearchFunction
        implements UnivariateRealFunction
    {

        public double value(double x)
            throws FunctionEvaluationException
        {
            double shiftedPoint[] = (double[])point.clone();
            for(int i = 0; i < shiftedPoint.length; i++)
                shiftedPoint[i] += x * searchDirection[i];

            double gradient[] = computeObjectiveGradient(shiftedPoint);
            double dotProduct = 0.0D;
            for(int i = 0; i < gradient.length; i++)
                dotProduct += gradient[i] * searchDirection[i];

            return dotProduct;
        }

        private final double searchDirection[];
        final NonLinearConjugateGradientOptimizer this$0;

        public LineSearchFunction(double searchDirection[])
        {
            this$0 = NonLinearConjugateGradientOptimizer.this;
            super();
            this.searchDirection = searchDirection;
        }
    }

    private static class IdentityPreconditioner
        implements Preconditioner
    {

        public double[] precondition(double variables[], double r[])
        {
            return (double[])r.clone();
        }

        private IdentityPreconditioner()
        {
        }

    }


    public NonLinearConjugateGradientOptimizer(ConjugateGradientFormula updateFormula)
    {
        this.updateFormula = updateFormula;
        preconditioner = null;
        solver = null;
        initialStep = 1.0D;
    }

    public void setPreconditioner(Preconditioner preconditioner)
    {
        this.preconditioner = preconditioner;
    }

    public void setLineSearchSolver(UnivariateRealSolver lineSearchSolver)
    {
        solver = lineSearchSolver;
    }

    public void setInitialStep(double initialStep)
    {
        if(initialStep <= 0.0D)
            this.initialStep = 1.0D;
        else
            this.initialStep = initialStep;
    }

    protected RealPointValuePair doOptimize()
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException
    {
        int n;
        double steepestDescent[];
        double searchDirection[];
        double delta;
        RealPointValuePair current;
        if(preconditioner == null)
            preconditioner = new IdentityPreconditioner();
        if(solver == null)
            solver = new BrentSolver();
        n = point.length;
        double r[] = computeObjectiveGradient(point);
        if(goal == GoalType.MINIMIZE)
        {
            for(int i = 0; i < n; i++)
                r[i] = -r[i];

        }
        steepestDescent = preconditioner.precondition(point, r);
        searchDirection = (double[])steepestDescent.clone();
        delta = 0.0D;
        for(int i = 0; i < n; i++)
            delta += r[i] * searchDirection[i];

        current = null;
_L1:
        double objective = computeObjectiveValue(point);
        RealPointValuePair previous = current;
        current = new RealPointValuePair(point, objective);
        if(previous != null && checker.converged(getIterations(), previous, current))
            return current;
        try
        {
            incrementIterationsCounter();
            double dTd = 0.0D;
            double arr$[] = searchDirection;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                double di = arr$[i$];
                dTd += di * di;
            }

            UnivariateRealFunction lsf = new LineSearchFunction(searchDirection);
            double step = solver.solve(lsf, 0.0D, findUpperBound(lsf, 0.0D, initialStep));
            for(int i = 0; i < point.length; i++)
                point[i] += step * searchDirection[i];

            double r[] = computeObjectiveGradient(point);
            if(goal == GoalType.MINIMIZE)
            {
                for(int i = 0; i < n; i++)
                    r[i] = -r[i];

            }
            double deltaOld = delta;
            double newSteepestDescent[] = preconditioner.precondition(point, r);
            delta = 0.0D;
            for(int i = 0; i < n; i++)
                delta += r[i] * newSteepestDescent[i];

            double beta;
            if(updateFormula == ConjugateGradientFormula.FLETCHER_REEVES)
            {
                beta = delta / deltaOld;
            } else
            {
                double deltaMid = 0.0D;
                for(int i = 0; i < r.length; i++)
                    deltaMid += r[i] * steepestDescent[i];

                beta = (delta - deltaMid) / deltaOld;
            }
            steepestDescent = newSteepestDescent;
            if(getIterations() % n == 0 || beta < 0.0D)
            {
                searchDirection = (double[])steepestDescent.clone();
            } else
            {
                int i = 0;
                while(i < n) 
                {
                    searchDirection[i] = steepestDescent[i] + beta * searchDirection[i];
                    i++;
                }
            }
        }
        catch(ConvergenceException ce)
        {
            throw new OptimizationException(ce);
        }
          goto _L1
    }

    private double findUpperBound(UnivariateRealFunction f, double a, double h)
        throws FunctionEvaluationException, OptimizationException
    {
        double yA = f.value(a);
        double yB = yA;
        for(double step = h; step < 1.7976931348623157E+308D; step *= Math.max(2D, yA / yB))
        {
            double b = a + step;
            yB = f.value(b);
            if(yA * yB <= 0.0D)
                return b;
        }

        throw new OptimizationException("unable to bracket optimum in line search", new Object[0]);
    }

    private final ConjugateGradientFormula updateFormula;
    private Preconditioner preconditioner;
    private UnivariateRealSolver solver;
    private double initialStep;
}
