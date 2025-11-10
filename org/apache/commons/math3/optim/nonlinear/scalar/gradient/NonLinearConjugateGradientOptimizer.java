// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonLinearConjugateGradientOptimizer.java

package org.apache.commons.math3.optim.nonlinear.scalar.gradient;

import org.apache.commons.math3.analysis.solvers.UnivariateSolver;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.optim.*;
import org.apache.commons.math3.optim.nonlinear.scalar.*;
import org.apache.commons.math3.optim.univariate.UnivariatePointValuePair;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.scalar.gradient:
//            Preconditioner

public class NonLinearConjugateGradientOptimizer extends GradientMultivariateOptimizer
{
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
     * @deprecated Class BracketingStep is deprecated
     */

    public static class BracketingStep
        implements OptimizationData
    {

        public double getBracketingStep()
        {
            return initialStep;
        }

        private final double initialStep;

        public BracketingStep(double step)
        {
            initialStep = step;
        }
    }

    public static final class Formula extends Enum
    {

        public static Formula[] values()
        {
            return (Formula[])$VALUES.clone();
        }

        public static Formula valueOf(String name)
        {
            return (Formula)Enum.valueOf(org/apache/commons/math3/optim/nonlinear/scalar/gradient/NonLinearConjugateGradientOptimizer$Formula, name);
        }

        public static final Formula FLETCHER_REEVES;
        public static final Formula POLAK_RIBIERE;
        private static final Formula $VALUES[];

        static 
        {
            FLETCHER_REEVES = new Formula("FLETCHER_REEVES", 0);
            POLAK_RIBIERE = new Formula("POLAK_RIBIERE", 1);
            $VALUES = (new Formula[] {
                FLETCHER_REEVES, POLAK_RIBIERE
            });
        }

        private Formula(String s, int i)
        {
            super(s, i);
        }
    }


    public NonLinearConjugateGradientOptimizer(Formula updateFormula, ConvergenceChecker checker)
    {
        this(updateFormula, checker, 1E-008D, 1E-008D, 1E-008D, ((Preconditioner) (new IdentityPreconditioner())));
    }

    /**
     * @deprecated Method NonLinearConjugateGradientOptimizer is deprecated
     */

    public NonLinearConjugateGradientOptimizer(Formula updateFormula, ConvergenceChecker checker, UnivariateSolver lineSearchSolver)
    {
        this(updateFormula, checker, lineSearchSolver, ((Preconditioner) (new IdentityPreconditioner())));
    }

    public NonLinearConjugateGradientOptimizer(Formula updateFormula, ConvergenceChecker checker, double relativeTolerance, double absoluteTolerance, double initialBracketingRange)
    {
        this(updateFormula, checker, relativeTolerance, absoluteTolerance, initialBracketingRange, ((Preconditioner) (new IdentityPreconditioner())));
    }

    /**
     * @deprecated Method NonLinearConjugateGradientOptimizer is deprecated
     */

    public NonLinearConjugateGradientOptimizer(Formula updateFormula, ConvergenceChecker checker, UnivariateSolver lineSearchSolver, Preconditioner preconditioner)
    {
        this(updateFormula, checker, lineSearchSolver.getRelativeAccuracy(), lineSearchSolver.getAbsoluteAccuracy(), lineSearchSolver.getAbsoluteAccuracy(), preconditioner);
    }

    public NonLinearConjugateGradientOptimizer(Formula updateFormula, ConvergenceChecker checker, double relativeTolerance, double absoluteTolerance, double initialBracketingRange, Preconditioner preconditioner)
    {
        super(checker);
        this.updateFormula = updateFormula;
        this.preconditioner = preconditioner;
        line = new LineSearch(this, relativeTolerance, absoluteTolerance, initialBracketingRange);
    }

    public transient PointValuePair optimize(OptimizationData optData[])
        throws TooManyEvaluationsException
    {
        return super.optimize(optData);
    }

    protected PointValuePair doOptimize()
    {
        ConvergenceChecker checker = getConvergenceChecker();
        double point[] = getStartPoint();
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
        do
        {
            double beta;
            do
            {
                incrementIterationCount();
                double objective = computeObjectiveValue(point);
                PointValuePair previous = current;
                current = new PointValuePair(point, objective);
                if(previous != null && checker.converged(getIterations(), previous, current))
                    return current;
                double step = line.search(point, searchDirection).getPoint();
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

                static class _cls1
                {

                    static final int $SwitchMap$org$apache$commons$math3$optim$nonlinear$scalar$gradient$NonLinearConjugateGradientOptimizer$Formula[];

                    static 
                    {
                        $SwitchMap$org$apache$commons$math3$optim$nonlinear$scalar$gradient$NonLinearConjugateGradientOptimizer$Formula = new int[Formula.values().length];
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$optim$nonlinear$scalar$gradient$NonLinearConjugateGradientOptimizer$Formula[Formula.FLETCHER_REEVES.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$optim$nonlinear$scalar$gradient$NonLinearConjugateGradientOptimizer$Formula[Formula.POLAK_RIBIERE.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError ex) { }
                    }
                }

                switch(_cls1..SwitchMap.org.apache.commons.math3.optim.nonlinear.scalar.gradient.NonLinearConjugateGradientOptimizer.Formula[updateFormula.ordinal()])
                {
                case 1: // '\001'
                    beta = delta / deltaOld;
                    break;

                case 2: // '\002'
                    double deltaMid = 0.0D;
                    for(int i = 0; i < r.length; i++)
                        deltaMid += r[i] * steepestDescent[i];

                    beta = (delta - deltaMid) / deltaOld;
                    break;

                default:
                    throw new MathInternalError();
                }
                steepestDescent = newSteepestDescent;
                if(getIterations() % n != 0 && beta >= 0.0D)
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

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        checkParameters();
    }

    private void checkParameters()
    {
        if(getLowerBound() != null || getUpperBound() != null)
            throw new MathUnsupportedOperationException(LocalizedFormats.CONSTRAINT, new Object[0]);
        else
            return;
    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    protected volatile Object doOptimize()
    {
        return doOptimize();
    }

    private final Formula updateFormula;
    private final Preconditioner preconditioner;
    private final LineSearch line;
}
