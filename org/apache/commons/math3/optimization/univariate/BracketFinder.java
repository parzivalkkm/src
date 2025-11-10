// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BracketFinder.java

package org.apache.commons.math3.optimization.univariate;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

/**
 * @deprecated Class BracketFinder is deprecated
 */

public class BracketFinder
{

    public BracketFinder()
    {
        this(100D, 50);
    }

    public BracketFinder(double growLimit, int maxEvaluations)
    {
        evaluations = new Incrementor();
        if(growLimit <= 0.0D)
            throw new NotStrictlyPositiveException(Double.valueOf(growLimit));
        if(maxEvaluations <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(maxEvaluations));
        } else
        {
            this.growLimit = growLimit;
            evaluations.setMaximalCount(maxEvaluations);
            return;
        }
    }

    public void search(UnivariateFunction func, GoalType goal, double xA, double xB)
    {
        evaluations.resetCount();
        boolean isMinim = goal == GoalType.MINIMIZE;
        double fA = eval(func, xA);
        double fB = eval(func, xB);
        if(isMinim ? fA < fB : fA > fB)
        {
            double tmp = xA;
            xA = xB;
            xB = tmp;
            tmp = fA;
            fA = fB;
            fB = tmp;
        }
        double xC = xB + 1.618034D * (xB - xA);
        double fC = eval(func, xC);
        while(isMinim ? fC >= fB : fC <= fB) 
        {
            double tmp1 = (xB - xA) * (fB - fC);
            double tmp2 = (xB - xC) * (fB - fA);
            double val = tmp2 - tmp1;
            double denom = FastMath.abs(val) >= 9.9999999999999991E-022D ? 2D * val : 1.9999999999999998E-021D;
            double w = xB - ((xB - xC) * tmp2 - (xB - xA) * tmp1) / denom;
            double wLim = xB + growLimit * (xC - xB);
            double fW;
            if((w - xC) * (xB - w) > 0.0D)
            {
                fW = eval(func, w);
                if(isMinim ? fW < fC : fW > fC)
                {
                    xA = xB;
                    xB = w;
                    fA = fB;
                    fB = fW;
                    break;
                }
                if(isMinim ? fW > fB : fW < fB)
                {
                    xC = w;
                    fC = fW;
                    break;
                }
                w = xC + 1.618034D * (xC - xB);
                fW = eval(func, w);
            } else
            if((w - wLim) * (wLim - xC) >= 0.0D)
            {
                w = wLim;
                fW = eval(func, w);
            } else
            if((w - wLim) * (xC - w) > 0.0D)
            {
                fW = eval(func, w);
                if(isMinim ? fW < fC : fW > fC)
                {
                    xB = xC;
                    xC = w;
                    w = xC + 1.618034D * (xC - xB);
                    fB = fC;
                    fC = fW;
                    fW = eval(func, w);
                }
            } else
            {
                w = xC + 1.618034D * (xC - xB);
                fW = eval(func, w);
            }
            xA = xB;
            fA = fB;
            xB = xC;
            fB = fC;
            xC = w;
            fC = fW;
        }
        lo = xA;
        fLo = fA;
        mid = xB;
        fMid = fB;
        hi = xC;
        fHi = fC;
        if(lo > hi)
        {
            double tmp = lo;
            lo = hi;
            hi = tmp;
            tmp = fLo;
            fLo = fHi;
            fHi = tmp;
        }
    }

    public int getMaxEvaluations()
    {
        return evaluations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    public double getLo()
    {
        return lo;
    }

    public double getFLo()
    {
        return fLo;
    }

    public double getHi()
    {
        return hi;
    }

    public double getFHi()
    {
        return fHi;
    }

    public double getMid()
    {
        return mid;
    }

    public double getFMid()
    {
        return fMid;
    }

    private double eval(UnivariateFunction f, double x)
    {
        try
        {
            evaluations.incrementCount();
        }
        catch(MaxCountExceededException e)
        {
            throw new TooManyEvaluationsException(e.getMax());
        }
        return f.value(x);
    }

    private static final double EPS_MIN = 9.9999999999999991E-022D;
    private static final double GOLD = 1.618034D;
    private final double growLimit;
    private final Incrementor evaluations;
    private double lo;
    private double hi;
    private double mid;
    private double fLo;
    private double fHi;
    private double fMid;
}
