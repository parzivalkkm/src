// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussNewtonOptimizer.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.ConvergenceChecker;
import org.apache.commons.math3.util.Incrementor;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            OptimumImpl, LeastSquaresOptimizer, LeastSquaresProblem

public class GaussNewtonOptimizer
    implements LeastSquaresOptimizer
{
    public static abstract class Decomposition extends Enum
    {

        public static Decomposition[] values()
        {
            return (Decomposition[])$VALUES.clone();
        }

        public static Decomposition valueOf(String name)
        {
            return (Decomposition)Enum.valueOf(org/apache/commons/math3/fitting/leastsquares/GaussNewtonOptimizer$Decomposition, name);
        }

        protected abstract RealVector solve(RealMatrix realmatrix, RealVector realvector);

        public static final Decomposition LU;
        public static final Decomposition QR;
        public static final Decomposition CHOLESKY;
        public static final Decomposition SVD;
        private static final Decomposition $VALUES[];

        static 
        {
            LU = new Decomposition("LU", 0) {

                protected RealVector solve(RealMatrix jacobian, RealVector residuals)
                {
                    try
                    {
                        Pair normalEquation = GaussNewtonOptimizer.computeNormalMatrix(jacobian, residuals);
                        RealMatrix normal = (RealMatrix)normalEquation.getFirst();
                        RealVector jTr = (RealVector)normalEquation.getSecond();
                        return (new LUDecomposition(normal, 9.9999999999999994E-012D)).getSolver().solve(jTr);
                    }
                    catch(SingularMatrixException e)
                    {
                        throw new ConvergenceException(LocalizedFormats.UNABLE_TO_SOLVE_SINGULAR_PROBLEM, new Object[] {
                            e
                        });
                    }
                }

            }
;
            QR = new Decomposition("QR", 1) {

                protected RealVector solve(RealMatrix jacobian, RealVector residuals)
                {
                    try
                    {
                        return (new QRDecomposition(jacobian, 9.9999999999999994E-012D)).getSolver().solve(residuals);
                    }
                    catch(SingularMatrixException e)
                    {
                        throw new ConvergenceException(LocalizedFormats.UNABLE_TO_SOLVE_SINGULAR_PROBLEM, new Object[] {
                            e
                        });
                    }
                }

            }
;
            CHOLESKY = new Decomposition("CHOLESKY", 2) {

                protected RealVector solve(RealMatrix jacobian, RealVector residuals)
                {
                    try
                    {
                        Pair normalEquation = GaussNewtonOptimizer.computeNormalMatrix(jacobian, residuals);
                        RealMatrix normal = (RealMatrix)normalEquation.getFirst();
                        RealVector jTr = (RealVector)normalEquation.getSecond();
                        return (new CholeskyDecomposition(normal, 9.9999999999999994E-012D, 9.9999999999999994E-012D)).getSolver().solve(jTr);
                    }
                    catch(NonPositiveDefiniteMatrixException e)
                    {
                        throw new ConvergenceException(LocalizedFormats.UNABLE_TO_SOLVE_SINGULAR_PROBLEM, new Object[] {
                            e
                        });
                    }
                }

            }
;
            SVD = new Decomposition("SVD", 3) {

                protected RealVector solve(RealMatrix jacobian, RealVector residuals)
                {
                    return (new SingularValueDecomposition(jacobian)).getSolver().solve(residuals);
                }

            }
;
            $VALUES = (new Decomposition[] {
                LU, QR, CHOLESKY, SVD
            });
        }

        private Decomposition(String s, int i)
        {
            super(s, i);
        }

    }


    public GaussNewtonOptimizer()
    {
        this(Decomposition.QR);
    }

    public GaussNewtonOptimizer(Decomposition decomposition)
    {
        this.decomposition = decomposition;
    }

    public Decomposition getDecomposition()
    {
        return decomposition;
    }

    public GaussNewtonOptimizer withDecomposition(Decomposition newDecomposition)
    {
        return new GaussNewtonOptimizer(newDecomposition);
    }

    public LeastSquaresOptimizer.Optimum optimize(LeastSquaresProblem lsp)
    {
        Incrementor evaluationCounter = lsp.getEvaluationCounter();
        Incrementor iterationCounter = lsp.getIterationCounter();
        ConvergenceChecker checker = lsp.getConvergenceChecker();
        if(checker == null)
            throw new NullArgumentException();
        RealVector currentPoint = lsp.getStart();
        LeastSquaresProblem.Evaluation current = null;
        do
        {
            iterationCounter.incrementCount();
            LeastSquaresProblem.Evaluation previous = current;
            evaluationCounter.incrementCount();
            current = lsp.evaluate(currentPoint);
            RealVector currentResiduals = current.getResiduals();
            RealMatrix weightedJacobian = current.getJacobian();
            currentPoint = current.getPoint();
            if(previous != null && checker.converged(iterationCounter.getCount(), previous, current))
                return new OptimumImpl(current, evaluationCounter.getCount(), iterationCounter.getCount());
            RealVector dX = decomposition.solve(weightedJacobian, currentResiduals);
            currentPoint = currentPoint.add(dX);
        } while(true);
    }

    public String toString()
    {
        return (new StringBuilder()).append("GaussNewtonOptimizer{decomposition=").append(decomposition).append('}').toString();
    }

    private static Pair computeNormalMatrix(RealMatrix jacobian, RealVector residuals)
    {
        int nR = jacobian.getRowDimension();
        int nC = jacobian.getColumnDimension();
        RealMatrix normal = MatrixUtils.createRealMatrix(nC, nC);
        RealVector jTr = new ArrayRealVector(nC);
        for(int i = 0; i < nR; i++)
        {
            for(int j = 0; j < nC; j++)
                jTr.setEntry(j, jTr.getEntry(j) + residuals.getEntry(i) * jacobian.getEntry(i, j));

            for(int k = 0; k < nC; k++)
            {
                for(int l = k; l < nC; l++)
                    normal.setEntry(k, l, normal.getEntry(k, l) + jacobian.getEntry(i, k) * jacobian.getEntry(i, l));

            }

        }

        for(int i = 0; i < nC; i++)
        {
            for(int j = 0; j < i; j++)
                normal.setEntry(i, j, normal.getEntry(j, i));

        }

        return new Pair(normal, jTr);
    }

    private static final double SINGULARITY_THRESHOLD = 9.9999999999999994E-012D;
    private final Decomposition decomposition;

}
