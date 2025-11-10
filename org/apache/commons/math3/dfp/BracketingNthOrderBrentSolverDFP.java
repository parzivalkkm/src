// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BracketingNthOrderBrentSolverDFP.java

package org.apache.commons.math3.dfp;

import org.apache.commons.math3.analysis.solvers.AllowedSolution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.Incrementor;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.dfp:
//            Dfp, UnivariateDfpFunction

public class BracketingNthOrderBrentSolverDFP
{

    public BracketingNthOrderBrentSolverDFP(Dfp relativeAccuracy, Dfp absoluteAccuracy, Dfp functionValueAccuracy, int maximalOrder)
        throws NumberIsTooSmallException
    {
        if(maximalOrder < 2)
        {
            throw new NumberIsTooSmallException(Integer.valueOf(maximalOrder), Integer.valueOf(2), true);
        } else
        {
            this.maximalOrder = maximalOrder;
            this.absoluteAccuracy = absoluteAccuracy;
            this.relativeAccuracy = relativeAccuracy;
            this.functionValueAccuracy = functionValueAccuracy;
            return;
        }
    }

    public int getMaximalOrder()
    {
        return maximalOrder;
    }

    public int getMaxEvaluations()
    {
        return evaluations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    public Dfp getAbsoluteAccuracy()
    {
        return absoluteAccuracy;
    }

    public Dfp getRelativeAccuracy()
    {
        return relativeAccuracy;
    }

    public Dfp getFunctionValueAccuracy()
    {
        return functionValueAccuracy;
    }

    public Dfp solve(int maxEval, UnivariateDfpFunction f, Dfp min, Dfp max, AllowedSolution allowedSolution)
        throws NullArgumentException, NoBracketingException
    {
        return solve(maxEval, f, min, max, min.add(max).divide(2), allowedSolution);
    }

    public Dfp solve(int maxEval, UnivariateDfpFunction f, Dfp min, Dfp max, Dfp startValue, AllowedSolution allowedSolution)
        throws NullArgumentException, NoBracketingException
    {
        MathUtils.checkNotNull(f);
        evaluations.setMaximalCount(maxEval);
        evaluations.resetCount();
        Dfp zero = startValue.getZero();
        Dfp nan = zero.newInstance((byte)1, (byte)3);
        Dfp x[] = new Dfp[maximalOrder + 1];
        Dfp y[] = new Dfp[maximalOrder + 1];
        x[0] = min;
        x[1] = startValue;
        x[2] = max;
        evaluations.incrementCount();
        y[1] = f.value(x[1]);
        if(y[1].isZero())
            return x[1];
        evaluations.incrementCount();
        y[0] = f.value(x[0]);
        if(y[0].isZero())
            return x[0];
        int nbPoints;
        int signChangeIndex;
        if(y[0].multiply(y[1]).negativeOrNull())
        {
            nbPoints = 2;
            signChangeIndex = 1;
        } else
        {
            evaluations.incrementCount();
            y[2] = f.value(x[2]);
            if(y[2].isZero())
                return x[2];
            if(y[1].multiply(y[2]).negativeOrNull())
            {
                nbPoints = 3;
                signChangeIndex = 2;
            } else
            {
                throw new NoBracketingException(x[0].toDouble(), x[2].toDouble(), y[0].toDouble(), y[2].toDouble());
            }
        }
        Dfp tmpX[] = new Dfp[x.length];
        Dfp xA = x[signChangeIndex - 1];
        Dfp yA = y[signChangeIndex - 1];
        Dfp absXA = xA.abs();
        Dfp absYA = yA.abs();
        int agingA = 0;
        Dfp xB = x[signChangeIndex];
        Dfp yB = y[signChangeIndex];
        Dfp absXB = xB.abs();
        Dfp absYB = yB.abs();
        int agingB = 0;
        do
        {
            Dfp maxX = absXA.lessThan(absXB) ? absXB : absXA;
            Dfp maxY = absYA.lessThan(absYB) ? absYB : absYA;
            Dfp xTol = absoluteAccuracy.add(relativeAccuracy.multiply(maxX));
            if(xB.subtract(xA).subtract(xTol).negativeOrNull() || maxY.lessThan(functionValueAccuracy))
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

                switch(_cls1..SwitchMap.org.apache.commons.math3.analysis.solvers.AllowedSolution[allowedSolution.ordinal()])
                {
                case 1: // '\001'
                    return absYA.lessThan(absYB) ? xA : xB;

                case 2: // '\002'
                    return xA;

                case 3: // '\003'
                    return xB;

                case 4: // '\004'
                    return yA.lessThan(zero) ? xA : xB;

                case 5: // '\005'
                    return yA.lessThan(zero) ? xB : xA;
                }
                throw new MathInternalError(null);
            }
            Dfp targetY;
            if(agingA >= 2)
                targetY = yB.divide(16).negate();
            else
            if(agingB >= 2)
                targetY = yA.divide(16).negate();
            else
                targetY = zero;
            int start = 0;
            int end = nbPoints;
            Dfp nextX;
            do
            {
                System.arraycopy(x, start, tmpX, start, end - start);
                nextX = guessX(targetY, tmpX, y, start, end);
                if(!nextX.greaterThan(xA) || !nextX.lessThan(xB))
                {
                    if(signChangeIndex - start >= end - signChangeIndex)
                        start++;
                    else
                        end--;
                    nextX = nan;
                }
            } while(nextX.isNaN() && end - start > 1);
            if(nextX.isNaN())
            {
                nextX = xA.add(xB.subtract(xA).divide(2));
                start = signChangeIndex - 1;
                end = signChangeIndex;
            }
            evaluations.incrementCount();
            Dfp nextY = f.value(nextX);
            if(nextY.isZero())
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
            if(nextY.multiply(yA).negativeOrNull())
            {
                xB = nextX;
                yB = nextY;
                absYB = yB.abs();
                agingA++;
                agingB = 0;
            } else
            {
                xA = nextX;
                yA = nextY;
                absYA = yA.abs();
                agingA = 0;
                agingB++;
                signChangeIndex++;
            }
        } while(true);
    }

    private Dfp guessX(Dfp targetY, Dfp x[], Dfp y[], int start, int end)
    {
        for(int i = start; i < end - 1; i++)
        {
            int delta = (i + 1) - start;
            for(int j = end - 1; j > i; j--)
                x[j] = x[j].subtract(x[j - 1]).divide(y[j].subtract(y[j - delta]));

        }

        Dfp x0 = targetY.getZero();
        for(int j = end - 1; j >= start; j--)
            x0 = x[j].add(x0.multiply(targetY.subtract(y[j])));

        return x0;
    }

    private static final int MAXIMAL_AGING = 2;
    private final int maximalOrder;
    private final Dfp functionValueAccuracy;
    private final Dfp absoluteAccuracy;
    private final Dfp relativeAccuracy;
    private final Incrementor evaluations = new Incrementor();
}
