// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BracketingNthOrderBrentSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver, BracketedUnivariateSolver, AllowedSolution

public class BracketingNthOrderBrentSolver extends AbstractUnivariateSolver
    implements BracketedUnivariateSolver
{

    public BracketingNthOrderBrentSolver()
    {
        this(9.9999999999999995E-007D, 5);
    }

    public BracketingNthOrderBrentSolver(double absoluteAccuracy, int maximalOrder)
        throws NumberIsTooSmallException
    {
        super(absoluteAccuracy);
        if(maximalOrder < 2)
        {
            throw new NumberIsTooSmallException(Integer.valueOf(maximalOrder), Integer.valueOf(2), true);
        } else
        {
            this.maximalOrder = maximalOrder;
            allowed = AllowedSolution.ANY_SIDE;
            return;
        }
    }

    public BracketingNthOrderBrentSolver(double relativeAccuracy, double absoluteAccuracy, int maximalOrder)
        throws NumberIsTooSmallException
    {
        super(relativeAccuracy, absoluteAccuracy);
        if(maximalOrder < 2)
        {
            throw new NumberIsTooSmallException(Integer.valueOf(maximalOrder), Integer.valueOf(2), true);
        } else
        {
            this.maximalOrder = maximalOrder;
            allowed = AllowedSolution.ANY_SIDE;
            return;
        }
    }

    public BracketingNthOrderBrentSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy, int maximalOrder)
        throws NumberIsTooSmallException
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
        if(maximalOrder < 2)
        {
            throw new NumberIsTooSmallException(Integer.valueOf(maximalOrder), Integer.valueOf(2), true);
        } else
        {
            this.maximalOrder = maximalOrder;
            allowed = AllowedSolution.ANY_SIDE;
            return;
        }
    }

    public int getMaximalOrder()
    {
        return maximalOrder;
    }

    protected double doSolve()
        throws TooManyEvaluationsException, NumberIsTooLargeException, NoBracketingException
    {
        double x[] = new double[maximalOrder + 1];
        double y[] = new double[maximalOrder + 1];
        x[0] = getMin();
        x[1] = getStartValue();
        x[2] = getMax();
        verifySequence(x[0], x[1], x[2]);
        y[1] = computeObjectiveValue(x[1]);
        if(Precision.equals(y[1], 0.0D, 1))
            return x[1];
        y[0] = computeObjectiveValue(x[0]);
        if(Precision.equals(y[0], 0.0D, 1))
            return x[0];
        int nbPoints;
        int signChangeIndex;
        if(y[0] * y[1] < 0.0D)
        {
            nbPoints = 2;
            signChangeIndex = 1;
        } else
        {
            y[2] = computeObjectiveValue(x[2]);
            if(Precision.equals(y[2], 0.0D, 1))
                return x[2];
            if(y[1] * y[2] < 0.0D)
            {
                nbPoints = 3;
                signChangeIndex = 2;
            } else
            {
                throw new NoBracketingException(x[0], x[2], y[0], y[2]);
            }
        }
        double tmpX[] = new double[x.length];
        double xA = x[signChangeIndex - 1];
        double yA = y[signChangeIndex - 1];
        double absYA = FastMath.abs(yA);
        int agingA = 0;
        double xB = x[signChangeIndex];
        double yB = y[signChangeIndex];
        double absYB = FastMath.abs(yB);
        int agingB = 0;
        do
        {
            double xTol = getAbsoluteAccuracy() + getRelativeAccuracy() * FastMath.max(FastMath.abs(xA), FastMath.abs(xB));
            if(xB - xA <= xTol || FastMath.max(absYA, absYB) < getFunctionValueAccuracy())
            {
                static class _cls1
                {

                    static final int $SwitchMap$org$apache$commons$math3$analysis$solvers$AllowedSolution[];

                    static 
                    {
                        $SwitchMap$org$apache$commons$math3$analysis$solvers$AllowedSolution = new int[AllowedSolution.values().length];
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$analysis$solvers$AllowedSolution[AllowedSolution.ANY_SIDE.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$analysis$solvers$AllowedSolution[AllowedSolution.LEFT_SIDE.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$analysis$solvers$AllowedSolution[AllowedSolution.RIGHT_SIDE.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$analysis$solvers$AllowedSolution[AllowedSolution.BELOW_SIDE.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$analysis$solvers$AllowedSolution[AllowedSolution.ABOVE_SIDE.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError ex) { }
                    }
                }

                switch(_cls1..SwitchMap.org.apache.commons.math3.analysis.solvers.AllowedSolution[allowed.ordinal()])
                {
                case 1: // '\001'
                    return absYA >= absYB ? xB : xA;

                case 2: // '\002'
                    return xA;

                case 3: // '\003'
                    return xB;

                case 4: // '\004'
                    return yA > 0.0D ? xB : xA;

                case 5: // '\005'
                    return yA >= 0.0D ? xA : xB;
                }
                throw new MathInternalError();
            }
            double targetY;
            if(agingA >= 2)
            {
                int p = agingA - 2;
                double weightA = (1 << p) - 1;
                double weightB = p + 1;
                targetY = (weightA * yA - weightB * 0.0625D * yB) / (weightA + weightB);
            } else
            if(agingB >= 2)
            {
                int p = agingB - 2;
                double weightA = p + 1;
                double weightB = (1 << p) - 1;
                targetY = (weightB * yB - weightA * 0.0625D * yA) / (weightA + weightB);
            } else
            {
                targetY = 0.0D;
            }
            int start = 0;
            int end = nbPoints;
            double nextX;
            do
            {
                System.arraycopy(x, start, tmpX, start, end - start);
                nextX = guessX(targetY, tmpX, y, start, end);
                if(nextX <= xA || nextX >= xB)
                {
                    if(signChangeIndex - start >= end - signChangeIndex)
                        start++;
                    else
                        end--;
                    nextX = (0.0D / 0.0D);
                }
            } while(Double.isNaN(nextX) && end - start > 1);
            if(Double.isNaN(nextX))
            {
                nextX = xA + 0.5D * (xB - xA);
                start = signChangeIndex - 1;
                end = signChangeIndex;
            }
            double nextY = computeObjectiveValue(nextX);
            if(Precision.equals(nextY, 0.0D, 1))
                return nextX;
            if(nbPoints > 2 && end - start != nbPoints)
            {
                nbPoints = end - start;
                System.arraycopy(x, start, x, 0, nbPoints);
                System.arraycopy(y, start, y, 0, nbPoints);
                signChangeIndex -= start;
            } else
            if(nbPoints == x.length)
            {
                nbPoints--;
                if(signChangeIndex >= (x.length + 1) / 2)
                {
                    System.arraycopy(x, 1, x, 0, nbPoints);
                    System.arraycopy(y, 1, y, 0, nbPoints);
                    signChangeIndex--;
                }
            }
            System.arraycopy(x, signChangeIndex, x, signChangeIndex + 1, nbPoints - signChangeIndex);
            x[signChangeIndex] = nextX;
            System.arraycopy(y, signChangeIndex, y, signChangeIndex + 1, nbPoints - signChangeIndex);
            y[signChangeIndex] = nextY;
            nbPoints++;
            if(nextY * yA <= 0.0D)
            {
                xB = nextX;
                yB = nextY;
                absYB = FastMath.abs(yB);
                agingA++;
                agingB = 0;
            } else
            {
                xA = nextX;
                yA = nextY;
                absYA = FastMath.abs(yA);
                agingA = 0;
                agingB++;
                signChangeIndex++;
            }
        } while(true);
    }

    private double guessX(double targetY, double x[], double y[], int start, int end)
    {
        for(int i = start; i < end - 1; i++)
        {
            int delta = (i + 1) - start;
            for(int j = end - 1; j > i; j--)
                x[j] = (x[j] - x[j - 1]) / (y[j] - y[j - delta]);

        }

        double x0 = 0.0D;
        for(int j = end - 1; j >= start; j--)
            x0 = x[j] + x0 * (targetY - y[j]);

        return x0;
    }

    public double solve(int maxEval, UnivariateFunction f, double min, double max, AllowedSolution allowedSolution)
        throws TooManyEvaluationsException, NumberIsTooLargeException, NoBracketingException
    {
        allowed = allowedSolution;
        return super.solve(maxEval, f, min, max);
    }

    public double solve(int maxEval, UnivariateFunction f, double min, double max, double startValue, AllowedSolution allowedSolution)
        throws TooManyEvaluationsException, NumberIsTooLargeException, NoBracketingException
    {
        allowed = allowedSolution;
        return super.solve(maxEval, f, min, max, startValue);
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
    private static final int DEFAULT_MAXIMAL_ORDER = 5;
    private static final int MAXIMAL_AGING = 2;
    private static final double REDUCTION_FACTOR = 0.0625D;
    private final int maximalOrder;
    private AllowedSolution allowed;
}
