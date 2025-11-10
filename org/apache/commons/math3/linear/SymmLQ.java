// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SymmLQ.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.linear:
//            PreconditionedIterativeLinearSolver, ArrayRealVector, DefaultIterativeLinearSolverEvent, NonSquareOperatorException, 
//            NonSelfAdjointOperatorException, NonPositiveDefiniteOperatorException, IllConditionedOperatorException, RealLinearOperator, 
//            RealVector, SingularOperatorException

public class SymmLQ extends PreconditionedIterativeLinearSolver
{
    private static class State
    {

        private static void checkSymmetry(RealLinearOperator l, RealVector x, RealVector y, RealVector z)
            throws NonSelfAdjointOperatorException
        {
            double s = y.dotProduct(y);
            double t = x.dotProduct(z);
            double epsa = (s + MACH_PREC) * CBRT_MACH_PREC;
            if(FastMath.abs(s - t) > epsa)
            {
                NonSelfAdjointOperatorException e = new NonSelfAdjointOperatorException();
                ExceptionContext context = e.getContext();
                context.setValue("operator", l);
                context.setValue("vector1", x);
                context.setValue("vector2", y);
                context.setValue("threshold", Double.valueOf(epsa));
                throw e;
            } else
            {
                return;
            }
        }

        private static void throwNPDLOException(RealLinearOperator l, RealVector v)
            throws NonPositiveDefiniteOperatorException
        {
            NonPositiveDefiniteOperatorException e = new NonPositiveDefiniteOperatorException();
            ExceptionContext context = e.getContext();
            context.setValue("operator", l);
            context.setValue("vector", v);
            throw e;
        }

        private static void daxpy(double a, RealVector x, RealVector y)
        {
            int n = x.getDimension();
            for(int i = 0; i < n; i++)
                y.setEntry(i, a * x.getEntry(i) + y.getEntry(i));

        }

        private static void daxpbypz(double a, RealVector x, double b, RealVector y, RealVector z)
        {
            int n = z.getDimension();
            for(int i = 0; i < n; i++)
            {
                double zi = a * x.getEntry(i) + b * y.getEntry(i) + z.getEntry(i);
                z.setEntry(i, zi);
            }

        }

        void refineSolution(RealVector x)
        {
            int n = xL.getDimension();
            if(lqnorm < cgnorm)
            {
                if(!goodb)
                {
                    x.setSubVector(0, xL);
                } else
                {
                    double step = bstep / beta1;
                    for(int i = 0; i < n; i++)
                    {
                        double bi = mb.getEntry(i);
                        double xi = xL.getEntry(i);
                        x.setEntry(i, xi + step * bi);
                    }

                }
            } else
            {
                double anorm = FastMath.sqrt(tnorm);
                double diag = gbar != 0.0D ? gbar : anorm * MACH_PREC;
                double zbar = gammaZeta / diag;
                double step = (bstep + snprod * zbar) / beta1;
                if(!goodb)
                {
                    for(int i = 0; i < n; i++)
                    {
                        double xi = xL.getEntry(i);
                        double wi = wbar.getEntry(i);
                        x.setEntry(i, xi + zbar * wi);
                    }

                } else
                {
                    for(int i = 0; i < n; i++)
                    {
                        double xi = xL.getEntry(i);
                        double wi = wbar.getEntry(i);
                        double bi = mb.getEntry(i);
                        x.setEntry(i, xi + zbar * wi + step * bi);
                    }

                }
            }
        }

        void init()
        {
            xL.set(0.0D);
            r1 = b.copy();
            y = m != null ? m.operate(r1) : b.copy();
            if(m != null && check)
                checkSymmetry(m, r1, y, m.operate(y));
            beta1 = r1.dotProduct(y);
            if(beta1 < 0.0D)
                throwNPDLOException(m, y);
            if(beta1 == 0.0D)
            {
                bIsNull = true;
                return;
            }
            bIsNull = false;
            beta1 = FastMath.sqrt(beta1);
            RealVector v = y.mapMultiply(1.0D / beta1);
            y = a.operate(v);
            if(check)
                checkSymmetry(a, v, y, a.operate(y));
            daxpy(-shift, v, y);
            double alpha = v.dotProduct(y);
            daxpy(-alpha / beta1, r1, y);
            double vty = v.dotProduct(y);
            double vtv = v.dotProduct(v);
            daxpy(-vty / vtv, v, y);
            r2 = y.copy();
            if(m != null)
                y = m.operate(r2);
            oldb = beta1;
            beta = r2.dotProduct(y);
            if(beta < 0.0D)
                throwNPDLOException(m, y);
            beta = FastMath.sqrt(beta);
            cgnorm = beta1;
            gbar = alpha;
            dbar = beta;
            gammaZeta = beta1;
            minusEpsZeta = 0.0D;
            bstep = 0.0D;
            snprod = 1.0D;
            tnorm = alpha * alpha + beta * beta;
            ynorm2 = 0.0D;
            gmax = FastMath.abs(alpha) + MACH_PREC;
            gmin = gmax;
            if(goodb)
            {
                wbar = new ArrayRealVector(a.getRowDimension());
                wbar.set(0.0D);
            } else
            {
                wbar = v;
            }
            updateNorms();
        }

        void update()
        {
            RealVector v = y.mapMultiply(1.0D / beta);
            y = a.operate(v);
            daxpbypz(-shift, v, -beta / oldb, r1, y);
            double alpha = v.dotProduct(y);
            daxpy(-alpha / beta, r2, y);
            r1 = r2;
            r2 = y;
            if(m != null)
                y = m.operate(r2);
            oldb = beta;
            beta = r2.dotProduct(y);
            if(beta < 0.0D)
                throwNPDLOException(m, y);
            beta = FastMath.sqrt(beta);
            tnorm += alpha * alpha + oldb * oldb + beta * beta;
            double gamma = FastMath.sqrt(gbar * gbar + oldb * oldb);
            double c = gbar / gamma;
            double s = oldb / gamma;
            double deltak = c * dbar + s * alpha;
            gbar = s * dbar - c * alpha;
            double eps = s * beta;
            dbar = -c * beta;
            double zeta = gammaZeta / gamma;
            double zetaC = zeta * c;
            double zetaS = zeta * s;
            int n = xL.getDimension();
            for(int i = 0; i < n; i++)
            {
                double xi = xL.getEntry(i);
                double vi = v.getEntry(i);
                double wi = wbar.getEntry(i);
                xL.setEntry(i, xi + wi * zetaC + vi * zetaS);
                wbar.setEntry(i, wi * s - vi * c);
            }

            bstep += snprod * c * zeta;
            snprod *= s;
            gmax = FastMath.max(gmax, gamma);
            gmin = FastMath.min(gmin, gamma);
            ynorm2 += zeta * zeta;
            gammaZeta = minusEpsZeta - deltak * zeta;
            minusEpsZeta = -eps * zeta;
            updateNorms();
        }

        private void updateNorms()
        {
            double anorm = FastMath.sqrt(tnorm);
            double ynorm = FastMath.sqrt(ynorm2);
            double epsa = anorm * MACH_PREC;
            double epsx = anorm * ynorm * MACH_PREC;
            double epsr = anorm * ynorm * delta;
            double diag = gbar != 0.0D ? gbar : epsa;
            lqnorm = FastMath.sqrt(gammaZeta * gammaZeta + minusEpsZeta * minusEpsZeta);
            double qrnorm = snprod * beta1;
            cgnorm = (qrnorm * beta) / FastMath.abs(diag);
            double acond;
            if(lqnorm <= cgnorm)
                acond = gmax / gmin;
            else
                acond = gmax / FastMath.min(gmin, FastMath.abs(diag));
            if(acond * MACH_PREC >= 0.10000000000000001D)
                throw new IllConditionedOperatorException(acond);
            if(beta1 <= epsx)
            {
                throw new SingularOperatorException();
            } else
            {
                rnorm = FastMath.min(cgnorm, lqnorm);
                hasConverged = cgnorm <= epsx || cgnorm <= epsr;
                return;
            }
        }

        boolean hasConverged()
        {
            return hasConverged;
        }

        boolean bEqualsNullVector()
        {
            return bIsNull;
        }

        boolean betaEqualsZero()
        {
            return beta < MACH_PREC;
        }

        double getNormOfResidual()
        {
            return rnorm;
        }

        static final double CBRT_MACH_PREC;
        static final double MACH_PREC;
        private final RealLinearOperator a;
        private final RealVector b;
        private final boolean check;
        private final double delta;
        private double beta;
        private double beta1;
        private double bstep;
        private double cgnorm;
        private double dbar;
        private double gammaZeta;
        private double gbar;
        private double gmax;
        private double gmin;
        private final boolean goodb;
        private boolean hasConverged;
        private double lqnorm;
        private final RealLinearOperator m;
        private double minusEpsZeta;
        private final RealVector mb;
        private double oldb;
        private RealVector r1;
        private RealVector r2;
        private double rnorm;
        private final double shift;
        private double snprod;
        private double tnorm;
        private RealVector wbar;
        private final RealVector xL;
        private RealVector y;
        private double ynorm2;
        private boolean bIsNull;

        static 
        {
            MACH_PREC = FastMath.ulp(1.0D);
            CBRT_MACH_PREC = FastMath.cbrt(MACH_PREC);
        }

        public State(RealLinearOperator a, RealLinearOperator m, RealVector b, boolean goodb, double shift, double delta, boolean check)
        {
            this.a = a;
            this.m = m;
            this.b = b;
            xL = new ArrayRealVector(b.getDimension());
            this.goodb = goodb;
            this.shift = shift;
            mb = m != null ? m.operate(b) : b;
            hasConverged = false;
            this.check = check;
            this.delta = delta;
        }
    }


    public SymmLQ(int maxIterations, double delta, boolean check)
    {
        super(maxIterations);
        this.delta = delta;
        this.check = check;
    }

    public SymmLQ(IterationManager manager, double delta, boolean check)
    {
        super(manager);
        this.delta = delta;
        this.check = check;
    }

    public final boolean getCheck()
    {
        return check;
    }

    public RealVector solve(RealLinearOperator a, RealLinearOperator m, RealVector b)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException, NonSelfAdjointOperatorException, NonPositiveDefiniteOperatorException, IllConditionedOperatorException
    {
        MathUtils.checkNotNull(a);
        RealVector x = new ArrayRealVector(a.getColumnDimension());
        return solveInPlace(a, m, b, x, false, 0.0D);
    }

    public RealVector solve(RealLinearOperator a, RealLinearOperator m, RealVector b, boolean goodb, double shift)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException, NonSelfAdjointOperatorException, NonPositiveDefiniteOperatorException, IllConditionedOperatorException
    {
        MathUtils.checkNotNull(a);
        RealVector x = new ArrayRealVector(a.getColumnDimension());
        return solveInPlace(a, m, b, x, goodb, shift);
    }

    public RealVector solve(RealLinearOperator a, RealLinearOperator m, RealVector b, RealVector x)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, NonSelfAdjointOperatorException, NonPositiveDefiniteOperatorException, IllConditionedOperatorException, MaxCountExceededException
    {
        MathUtils.checkNotNull(x);
        return solveInPlace(a, m, b, x.copy(), false, 0.0D);
    }

    public RealVector solve(RealLinearOperator a, RealVector b)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, NonSelfAdjointOperatorException, IllConditionedOperatorException, MaxCountExceededException
    {
        MathUtils.checkNotNull(a);
        RealVector x = new ArrayRealVector(a.getColumnDimension());
        x.set(0.0D);
        return solveInPlace(a, null, b, x, false, 0.0D);
    }

    public RealVector solve(RealLinearOperator a, RealVector b, boolean goodb, double shift)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, NonSelfAdjointOperatorException, IllConditionedOperatorException, MaxCountExceededException
    {
        MathUtils.checkNotNull(a);
        RealVector x = new ArrayRealVector(a.getColumnDimension());
        return solveInPlace(a, null, b, x, goodb, shift);
    }

    public RealVector solve(RealLinearOperator a, RealVector b, RealVector x)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, NonSelfAdjointOperatorException, IllConditionedOperatorException, MaxCountExceededException
    {
        MathUtils.checkNotNull(x);
        return solveInPlace(a, null, b, x.copy(), false, 0.0D);
    }

    public RealVector solveInPlace(RealLinearOperator a, RealLinearOperator m, RealVector b, RealVector x)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, NonSelfAdjointOperatorException, NonPositiveDefiniteOperatorException, IllConditionedOperatorException, MaxCountExceededException
    {
        return solveInPlace(a, m, b, x, false, 0.0D);
    }

    public RealVector solveInPlace(RealLinearOperator a, RealLinearOperator m, RealVector b, RealVector x, boolean goodb, double shift)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, NonSelfAdjointOperatorException, NonPositiveDefiniteOperatorException, IllConditionedOperatorException, MaxCountExceededException
    {
        checkParameters(a, m, b, x);
        IterationManager manager = getIterationManager();
        manager.resetIterationCount();
        manager.incrementIterationCount();
        State state = new State(a, m, b, goodb, shift, delta, check);
        state.init();
        state.refineSolution(x);
        IterativeLinearSolverEvent event = new DefaultIterativeLinearSolverEvent(this, manager.getIterations(), x, b, state.getNormOfResidual());
        if(state.bEqualsNullVector())
        {
            manager.fireTerminationEvent(event);
            return x;
        }
        boolean earlyStop = state.betaEqualsZero() || state.hasConverged();
        manager.fireInitializationEvent(event);
        if(!earlyStop)
            do
            {
                manager.incrementIterationCount();
                event = new DefaultIterativeLinearSolverEvent(this, manager.getIterations(), x, b, state.getNormOfResidual());
                manager.fireIterationStartedEvent(event);
                state.update();
                state.refineSolution(x);
                event = new DefaultIterativeLinearSolverEvent(this, manager.getIterations(), x, b, state.getNormOfResidual());
                manager.fireIterationPerformedEvent(event);
            } while(!state.hasConverged());
        event = new DefaultIterativeLinearSolverEvent(this, manager.getIterations(), x, b, state.getNormOfResidual());
        manager.fireTerminationEvent(event);
        return x;
    }

    public RealVector solveInPlace(RealLinearOperator a, RealVector b, RealVector x)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, NonSelfAdjointOperatorException, IllConditionedOperatorException, MaxCountExceededException
    {
        return solveInPlace(a, null, b, x, false, 0.0D);
    }

    private static final String OPERATOR = "operator";
    private static final String THRESHOLD = "threshold";
    private static final String VECTOR = "vector";
    private static final String VECTOR1 = "vector1";
    private static final String VECTOR2 = "vector2";
    private final boolean check;
    private final double delta;
}
