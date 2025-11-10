// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseSecantSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.MathInternalError;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver, BracketedUnivariateSolver, AllowedSolution

public abstract class BaseSecantSolver extends AbstractUnivariateSolver
    implements BracketedUnivariateSolver
{
    protected static final class Method extends Enum
    {

        public static Method[] values()
        {
            return (Method[])$VALUES.clone();
        }

        public static Method valueOf(String name)
        {
            return (Method)Enum.valueOf(org/apache/commons/math3/analysis/solvers/BaseSecantSolver$Method, name);
        }

        public static final Method REGULA_FALSI;
        public static final Method ILLINOIS;
        public static final Method PEGASUS;
        private static final Method $VALUES[];

        static 
        {
            REGULA_FALSI = new Method("REGULA_FALSI", 0);
            ILLINOIS = new Method("ILLINOIS", 1);
            PEGASUS = new Method("PEGASUS", 2);
            $VALUES = (new Method[] {
                REGULA_FALSI, ILLINOIS, PEGASUS
            });
        }

        private Method(String s, int i)
        {
            super(s, i);
        }
    }


    protected BaseSecantSolver(double absoluteAccuracy, Method method)
    {
        super(absoluteAccuracy);
        allowed = AllowedSolution.ANY_SIDE;
        this.method = method;
    }

    protected BaseSecantSolver(double relativeAccuracy, double absoluteAccuracy, Method method)
    {
        super(relativeAccuracy, absoluteAccuracy);
        allowed = AllowedSolution.ANY_SIDE;
        this.method = method;
    }

    protected BaseSecantSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy, Method method)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
        allowed = AllowedSolution.ANY_SIDE;
        this.method = method;
    }

    public double solve(int maxEval, UnivariateFunction f, double min, double max, AllowedSolution allowedSolution)
    {
        return solve(maxEval, f, min, max, min + 0.5D * (max - min), allowedSolution);
    }

    public double solve(int maxEval, UnivariateFunction f, double min, double max, double startValue, AllowedSolution allowedSolution)
    {
        allowed = allowedSolution;
        return super.solve(maxEval, f, min, max, startValue);
    }

    public double solve(int maxEval, UnivariateFunction f, double min, double max, double startValue)
    {
        return solve(maxEval, f, min, max, startValue, AllowedSolution.ANY_SIDE);
    }

    protected final double doSolve()
        throws ConvergenceException
    {
        double x0 = getMin();
        double x1 = getMax();
        double f0 = computeObjectiveValue(x0);
        double f1 = computeObjectiveValue(x1);
        if(f0 == 0.0D)
            return x0;
        if(f1 == 0.0D)
            return x1;
        verifyBracketing(x0, x1);
        double ftol = getFunctionValueAccuracy();
        double atol = getAbsoluteAccuracy();
        double rtol = getRelativeAccuracy();
        boolean inverted = false;
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$analysis$solvers$BaseSecantSolver$Method[];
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
                $SwitchMap$org$apache$commons$math3$analysis$solvers$BaseSecantSolver$Method = new int[Method.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$analysis$solvers$BaseSecantSolver$Method[Method.ILLINOIS.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$analysis$solvers$BaseSecantSolver$Method[Method.PEGASUS.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$analysis$solvers$BaseSecantSolver$Method[Method.REGULA_FALSI.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        do
        {
            double x = x1 - (f1 * (x1 - x0)) / (f1 - f0);
            double fx = computeObjectiveValue(x);
            if(fx == 0.0D)
                return x;
            if(f1 * fx < 0.0D)
            {
                x0 = x1;
                f0 = f1;
                inverted = !inverted;
            } else
            {
                switch(_cls1..SwitchMap.org.apache.commons.math3.analysis.solvers.BaseSecantSolver.Method[method.ordinal()])
                {
                case 1: // '\001'
                    f0 *= 0.5D;
                    break;

                case 2: // '\002'
                    f0 *= f1 / (f1 + fx);
                    break;

                case 3: // '\003'
                    if(x == x1)
                        throw new ConvergenceException();
                    break;

                default:
                    throw new MathInternalError();
                }
            }
            x1 = x;
            f1 = fx;
            if(FastMath.abs(f1) <= ftol)
                switch(_cls1..SwitchMap.org.apache.commons.math3.analysis.solvers.AllowedSolution[allowed.ordinal()])
                {
                case 1: // '\001'
                    return x1;

                case 2: // '\002'
                    if(inverted)
                        return x1;
                    break;

                case 3: // '\003'
                    if(!inverted)
                        return x1;
                    break;

                case 4: // '\004'
                    if(f1 <= 0.0D)
                        return x1;
                    break;

                case 5: // '\005'
                    if(f1 >= 0.0D)
                        return x1;
                    break;

                default:
                    throw new MathInternalError();
                }
        } while(FastMath.abs(x1 - x0) >= FastMath.max(rtol * FastMath.abs(x1), atol));
        switch(_cls1..SwitchMap.org.apache.commons.math3.analysis.solvers.AllowedSolution[allowed.ordinal()])
        {
        case 1: // '\001'
            return x1;

        case 2: // '\002'
            return inverted ? x1 : x0;

        case 3: // '\003'
            return inverted ? x0 : x1;

        case 4: // '\004'
            return f1 > 0.0D ? x0 : x1;

        case 5: // '\005'
            return f1 < 0.0D ? x0 : x1;
        }
        throw new MathInternalError();
    }

    protected static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
    private AllowedSolution allowed;
    private final Method method;
}
