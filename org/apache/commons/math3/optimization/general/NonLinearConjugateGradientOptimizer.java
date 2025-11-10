// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonLinearConjugateGradientOptimizer.java

package org.apache.commons.math3.optimization.general;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.solvers.BrentSolver;
import org.apache.commons.math3.analysis.solvers.UnivariateSolver;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.optimization.general:
//            AbstractScalarDifferentiableOptimizer, Preconditioner, ConjugateGradientFormula

/**
 * @deprecated Class NonLinearConjugateGradientOptimizer is deprecated
 */

public class NonLinearConjugateGradientOptimizer extends AbstractScalarDifferentiableOptimizer
{
    private class LineSearchFunction
        implements UnivariateFunction
    {

        public double value(double x)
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

    public static class IdentityPreconditioner
        implements Preconditioner
    {

        public double[] precondition(double variables[], double r[])
        {
            return (double[])r.clone();
        }

        public IdentityPreconditioner()
        {
        }
    }


    /**
     * @deprecated Method NonLinearConjugateGradientOptimizer is deprecated
     */

    public NonLinearConjugateGradientOptimizer(ConjugateGradientFormula updateFormula)
    {
        this(updateFormula, ((ConvergenceChecker) (new SimpleValueChecker())));
    }

    public NonLinearConjugateGradientOptimizer(ConjugateGradientFormula updateFormula, ConvergenceChecker checker)
    {
        this(updateFormula, checker, ((UnivariateSolver) (new BrentSolver())), ((Preconditioner) (new IdentityPreconditioner())));
    }

    public NonLinearConjugateGradientOptimizer(ConjugateGradientFormula updateFormula, ConvergenceChecker checker, UnivariateSolver lineSearchSolver)
    {
        this(updateFormula, checker, lineSearchSolver, ((Preconditioner) (new IdentityPreconditioner())));
    }

    public NonLinearConjugateGradientOptimizer(ConjugateGradientFormula updateFormula, ConvergenceChecker checker, UnivariateSolver lineSearchSolver, Preconditioner preconditioner)
    {
        super(checker);
        this.updateFormula = updateFormula;
        solver = lineSearchSolver;
        this.preconditioner = preconditioner;
        initialStep = 1.0D;
    }

    public void setInitialStep(double initialStep)
    {
        if(initialStep <= 0.0D)
            this.initialStep = 1.0D;
        else
            this.initialStep = initialStep;
    }

    protected PointValuePair doOptimize()
    {
        ConvergenceChecker checker = getConvergenceChecker();
        point = getStartPoint();
        GoalType goal = getGoalType();
        int n = point.length;
        double r[] = computeObjectiveGradient(point);
        if(goal == GoalType.MINIMIZE)
        {
            for(int i = 0; i < n; i++)
                r[i] = -r[i];

        }
        double steepestDescent[] = preconditioner.precondition(point, r);
        double searchDirection[] = (double[])steepestDescent.clone();
        double delta = 0.0D;
        for(int i = 0; i < n; i++)
            delta += r[i] * searchDirection[i];

        PointValuePair current = null;
        int iter = 0;
        int maxEval = getMaxEvaluations();
        do
        {
            double beta;
            do
            {
                iter++;
                double objective = computeObjectiveValue(point);
                PointValuePair previous = current;
                current = new PointValuePair(point, objective);
                if(previous != null && checker.converged(iter, previous, current))
                    return current;
                UnivariateFunction lsf = new LineSearchFunction(searchDirection);
                double uB = findUpperBound(lsf, 0.0D, initialStep);
                double step = solver.solve(maxEval, lsf, 0.0D, uB, 1.0000000000000001E-015D);
                maxEval -= solver.getEvaluations();
                for(int i = 0; i < point.length; i++)
                    point[i] += step * searchDirection[i];

                r = computeObjectiveGradient(point);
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
                if(iter % n != 0 && beta >= 0.0D)
                    break;
                searchDirection = (double[])steepestDescent.clone();
            } while(true);
            int i = 0;
            while(i < n) 
            {
                searchDirection[i] = steepestDescent[i] + beta * searchDirection[i];
                i++;
            }
        } while(true);
    }

    private double findUpperBound(UnivariateFunction f, double a, double h)
    {
        double yA = f.value(a);
        double yB = yA;
        for(double step = h; step < 1.7976931348623157E+308D; step *= FastMath.max(2D, yA / yB))
        {
            double b = a + step;
            yB = f.value(b);
            if(yA * yB <= 0.0D)
                return b;
        }

        throw new MathIllegalStateException(LocalizedFormats.UNABLE_TO_BRACKET_OPTIMUM_IN_LINE_SEARCH, new Object[0]);
    }

    private final ConjugateGradientFormula updateFormula;
    private final Preconditioner preconditioner;
    private final UnivariateSolver solver;
    private double initialStep;
    private double point[];

}
