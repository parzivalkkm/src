// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LevenbergMarquardtOptimizer.java

package org.apache.commons.math3.fitting.leastsquares;

import java.util.Arrays;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.ConvergenceChecker;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            OptimumImpl, LeastSquaresOptimizer, LeastSquaresProblem

public class LevenbergMarquardtOptimizer
    implements LeastSquaresOptimizer
{
    private static class InternalData
    {

        private final double weightedJacobian[][];
        private final int permutation[];
        private final int rank;
        private final double diagR[];
        private final double jacNorm[];
        private final double beta[];







        InternalData(double weightedJacobian[][], int permutation[], int rank, double diagR[], double jacNorm[], double beta[])
        {
            this.weightedJacobian = weightedJacobian;
            this.permutation = permutation;
            this.rank = rank;
            this.diagR = diagR;
            this.jacNorm = jacNorm;
            this.beta = beta;
        }
    }


    public LevenbergMarquardtOptimizer()
    {
        this(100D, 1E-010D, 1E-010D, 1E-010D, Precision.SAFE_MIN);
    }

    public LevenbergMarquardtOptimizer(double initialStepBoundFactor, double costRelativeTolerance, double parRelativeTolerance, double orthoTolerance, double qrRankingThreshold)
    {
        this.initialStepBoundFactor = initialStepBoundFactor;
        this.costRelativeTolerance = costRelativeTolerance;
        this.parRelativeTolerance = parRelativeTolerance;
        this.orthoTolerance = orthoTolerance;
        this.qrRankingThreshold = qrRankingThreshold;
    }

    public LevenbergMarquardtOptimizer withInitialStepBoundFactor(double newInitialStepBoundFactor)
    {
        return new LevenbergMarquardtOptimizer(newInitialStepBoundFactor, costRelativeTolerance, parRelativeTolerance, orthoTolerance, qrRankingThreshold);
    }

    public LevenbergMarquardtOptimizer withCostRelativeTolerance(double newCostRelativeTolerance)
    {
        return new LevenbergMarquardtOptimizer(initialStepBoundFactor, newCostRelativeTolerance, parRelativeTolerance, orthoTolerance, qrRankingThreshold);
    }

    public LevenbergMarquardtOptimizer withParameterRelativeTolerance(double newParRelativeTolerance)
    {
        return new LevenbergMarquardtOptimizer(initialStepBoundFactor, costRelativeTolerance, newParRelativeTolerance, orthoTolerance, qrRankingThreshold);
    }

    public LevenbergMarquardtOptimizer withOrthoTolerance(double newOrthoTolerance)
    {
        return new LevenbergMarquardtOptimizer(initialStepBoundFactor, costRelativeTolerance, parRelativeTolerance, newOrthoTolerance, qrRankingThreshold);
    }

    public LevenbergMarquardtOptimizer withRankingThreshold(double newQRRankingThreshold)
    {
        return new LevenbergMarquardtOptimizer(initialStepBoundFactor, costRelativeTolerance, parRelativeTolerance, orthoTolerance, newQRRankingThreshold);
    }

    public double getInitialStepBoundFactor()
    {
        return initialStepBoundFactor;
    }

    public double getCostRelativeTolerance()
    {
        return costRelativeTolerance;
    }

    public double getParameterRelativeTolerance()
    {
        return parRelativeTolerance;
    }

    public double getOrthoTolerance()
    {
        return orthoTolerance;
    }

    public double getRankingThreshold()
    {
        return qrRankingThreshold;
    }

    public LeastSquaresOptimizer.Optimum optimize(LeastSquaresProblem problem)
    {
        int nR = problem.getObservationSize();
        int nC = problem.getParameterSize();
        Incrementor iterationCounter = problem.getIterationCounter();
        Incrementor evaluationCounter = problem.getEvaluationCounter();
        ConvergenceChecker checker = problem.getConvergenceChecker();
        int solvedCols = FastMath.min(nR, nC);
        double lmDir[] = new double[nC];
        double lmPar = 0.0D;
        double delta = 0.0D;
        double xNorm = 0.0D;
        double diag[] = new double[nC];
        double oldX[] = new double[nC];
        double oldRes[] = new double[nR];
        double qtf[] = new double[nR];
        double work1[] = new double[nC];
        double work2[] = new double[nC];
        double work3[] = new double[nC];
        evaluationCounter.incrementCount();
        LeastSquaresProblem.Evaluation current = problem.evaluate(problem.getStart());
        double currentResiduals[] = current.getResiduals().toArray();
        double currentCost = current.getCost();
        double currentPoint[] = current.getPoint().toArray();
        boolean firstIteration = true;
label0:
        do
        {
            iterationCounter.incrementCount();
            LeastSquaresProblem.Evaluation previous = current;
            InternalData internalData = qrDecomposition(current.getJacobian(), solvedCols);
            double weightedJacobian[][] = internalData.weightedJacobian;
            int permutation[] = internalData.permutation;
            double diagR[] = internalData.diagR;
            double jacNorm[] = internalData.jacNorm;
            double weightedResidual[] = currentResiduals;
            for(int i = 0; i < nR; i++)
                qtf[i] = weightedResidual[i];

            qTy(qtf, internalData);
            for(int k = 0; k < solvedCols; k++)
            {
                int pk = permutation[k];
                weightedJacobian[k][pk] = diagR[pk];
            }

            if(firstIteration)
            {
                xNorm = 0.0D;
                for(int k = 0; k < nC; k++)
                {
                    double dk = jacNorm[k];
                    if(dk == 0.0D)
                        dk = 1.0D;
                    double xk = dk * currentPoint[k];
                    xNorm += xk * xk;
                    diag[k] = dk;
                }

                xNorm = FastMath.sqrt(xNorm);
                delta = xNorm != 0.0D ? initialStepBoundFactor * xNorm : initialStepBoundFactor;
            }
            double maxCosine = 0.0D;
            if(currentCost != 0.0D)
            {
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    double s = jacNorm[pj];
                    if(s == 0.0D)
                        continue;
                    double sum = 0.0D;
                    for(int i = 0; i <= j; i++)
                        sum += weightedJacobian[i][pj] * qtf[i];

                    maxCosine = FastMath.max(maxCosine, FastMath.abs(sum) / (s * currentCost));
                }

            }
            if(maxCosine <= orthoTolerance)
                return new OptimumImpl(current, evaluationCounter.getCount(), iterationCounter.getCount());
            for(int j = 0; j < nC; j++)
                diag[j] = FastMath.max(diag[j], jacNorm[j]);

            double ratio = 0.0D;
            do
            {
                if(ratio >= 0.0001D)
                    continue label0;
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    oldX[pj] = currentPoint[pj];
                }

                double previousCost = currentCost;
                double tmpVec[] = weightedResidual;
                weightedResidual = oldRes;
                oldRes = tmpVec;
                lmPar = determineLMParameter(qtf, delta, diag, internalData, solvedCols, work1, work2, work3, lmDir, lmPar);
                double lmNorm = 0.0D;
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    lmDir[pj] = -lmDir[pj];
                    currentPoint[pj] = oldX[pj] + lmDir[pj];
                    double s = diag[pj] * lmDir[pj];
                    lmNorm += s * s;
                }

                lmNorm = FastMath.sqrt(lmNorm);
                if(firstIteration)
                    delta = FastMath.min(delta, lmNorm);
                evaluationCounter.incrementCount();
                current = problem.evaluate(new ArrayRealVector(currentPoint));
                currentResiduals = current.getResiduals().toArray();
                currentCost = current.getCost();
                currentPoint = current.getPoint().toArray();
                double actRed = -1D;
                if(0.10000000000000001D * currentCost < previousCost)
                {
                    double r = currentCost / previousCost;
                    actRed = 1.0D - r * r;
                }
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    double dirJ = lmDir[pj];
                    work1[j] = 0.0D;
                    for(int i = 0; i <= j; i++)
                        work1[i] += weightedJacobian[i][pj] * dirJ;

                }

                double coeff1 = 0.0D;
                for(int j = 0; j < solvedCols; j++)
                    coeff1 += work1[j] * work1[j];

                double pc2 = previousCost * previousCost;
                coeff1 /= pc2;
                double coeff2 = (lmPar * lmNorm * lmNorm) / pc2;
                double preRed = coeff1 + 2D * coeff2;
                double dirDer = -(coeff1 + coeff2);
                ratio = preRed != 0.0D ? actRed / preRed : 0.0D;
                if(ratio <= 0.25D)
                {
                    double tmp = actRed >= 0.0D ? 0.5D : (0.5D * dirDer) / (dirDer + 0.5D * actRed);
                    if(0.10000000000000001D * currentCost >= previousCost || tmp < 0.10000000000000001D)
                        tmp = 0.10000000000000001D;
                    delta = tmp * FastMath.min(delta, 10D * lmNorm);
                    lmPar /= tmp;
                } else
                if(lmPar == 0.0D || ratio >= 0.75D)
                {
                    delta = 2D * lmNorm;
                    lmPar *= 0.5D;
                }
                if(ratio >= 0.0001D)
                {
                    firstIteration = false;
                    xNorm = 0.0D;
                    for(int k = 0; k < nC; k++)
                    {
                        double xK = diag[k] * currentPoint[k];
                        xNorm += xK * xK;
                    }

                    xNorm = FastMath.sqrt(xNorm);
                    if(checker != null && checker.converged(iterationCounter.getCount(), previous, current))
                        return new OptimumImpl(current, evaluationCounter.getCount(), iterationCounter.getCount());
                } else
                {
                    currentCost = previousCost;
                    for(int j = 0; j < solvedCols; j++)
                    {
                        int pj = permutation[j];
                        currentPoint[pj] = oldX[pj];
                    }

                    tmpVec = weightedResidual;
                    weightedResidual = oldRes;
                    oldRes = tmpVec;
                    current = previous;
                }
                if(FastMath.abs(actRed) <= costRelativeTolerance && preRed <= costRelativeTolerance && ratio <= 2D || delta <= parRelativeTolerance * xNorm)
                    return new OptimumImpl(current, evaluationCounter.getCount(), iterationCounter.getCount());
                if(FastMath.abs(actRed) <= TWO_EPS && preRed <= TWO_EPS && ratio <= 2D)
                    throw new ConvergenceException(LocalizedFormats.TOO_SMALL_COST_RELATIVE_TOLERANCE, new Object[] {
                        Double.valueOf(costRelativeTolerance)
                    });
                if(delta <= TWO_EPS * xNorm)
                    throw new ConvergenceException(LocalizedFormats.TOO_SMALL_PARAMETERS_RELATIVE_TOLERANCE, new Object[] {
                        Double.valueOf(parRelativeTolerance)
                    });
            } while(maxCosine > TWO_EPS);
            break;
        } while(true);
        throw new ConvergenceException(LocalizedFormats.TOO_SMALL_ORTHOGONALITY_TOLERANCE, new Object[] {
            Double.valueOf(orthoTolerance)
        });
    }

    private double determineLMParameter(double qy[], double delta, double diag[], InternalData internalData, int solvedCols, double work1[], 
            double work2[], double work3[], double lmDir[], double lmPar)
    {
        double weightedJacobian[][] = internalData.weightedJacobian;
        int permutation[] = internalData.permutation;
        int rank = internalData.rank;
        double diagR[] = internalData.diagR;
        int nC = weightedJacobian[0].length;
        for(int j = 0; j < rank; j++)
            lmDir[permutation[j]] = qy[j];

        for(int j = rank; j < nC; j++)
            lmDir[permutation[j]] = 0.0D;

        for(int k = rank - 1; k >= 0; k--)
        {
            int pk = permutation[k];
            double ypk = lmDir[pk] / diagR[pk];
            for(int i = 0; i < k; i++)
                lmDir[permutation[i]] -= ypk * weightedJacobian[i][pk];

            lmDir[pk] = ypk;
        }

        double dxNorm = 0.0D;
        for(int j = 0; j < solvedCols; j++)
        {
            int pj = permutation[j];
            double s = diag[pj] * lmDir[pj];
            work1[pj] = s;
            dxNorm += s * s;
        }

        dxNorm = FastMath.sqrt(dxNorm);
        double fp = dxNorm - delta;
        if(fp <= 0.10000000000000001D * delta)
        {
            lmPar = 0.0D;
            return lmPar;
        }
        double parl = 0.0D;
        double sum2;
        if(rank == solvedCols)
        {
            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                work1[pj] *= diag[pj] / dxNorm;
            }

            sum2 = 0.0D;
            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                double sum = 0.0D;
                for(int i = 0; i < j; i++)
                    sum += weightedJacobian[i][pj] * work1[permutation[i]];

                double s = (work1[pj] - sum) / diagR[pj];
                work1[pj] = s;
                sum2 += s * s;
            }

            parl = fp / (delta * sum2);
        }
        sum2 = 0.0D;
        for(int j = 0; j < solvedCols; j++)
        {
            int pj = permutation[j];
            double sum = 0.0D;
            for(int i = 0; i <= j; i++)
                sum += weightedJacobian[i][pj] * qy[i];

            sum /= diag[pj];
            sum2 += sum * sum;
        }

        double gNorm = FastMath.sqrt(sum2);
        double paru = gNorm / delta;
        if(paru == 0.0D)
            paru = Precision.SAFE_MIN / FastMath.min(delta, 0.10000000000000001D);
        lmPar = FastMath.min(paru, FastMath.max(lmPar, parl));
        if(lmPar == 0.0D)
            lmPar = gNorm / dxNorm;
        for(int countdown = 10; countdown >= 0; countdown--)
        {
            if(lmPar == 0.0D)
                lmPar = FastMath.max(Precision.SAFE_MIN, 0.001D * paru);
            double sPar = FastMath.sqrt(lmPar);
            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                work1[pj] = sPar * diag[pj];
            }

            determineLMDirection(qy, work1, work2, internalData, solvedCols, work3, lmDir);
            dxNorm = 0.0D;
            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                double s = diag[pj] * lmDir[pj];
                work3[pj] = s;
                dxNorm += s * s;
            }

            dxNorm = FastMath.sqrt(dxNorm);
            double previousFP = fp;
            fp = dxNorm - delta;
            if(FastMath.abs(fp) <= 0.10000000000000001D * delta || parl == 0.0D && fp <= previousFP && previousFP < 0.0D)
                return lmPar;
            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                work1[pj] = (work3[pj] * diag[pj]) / dxNorm;
            }

            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                work1[pj] /= work2[j];
                double tmp = work1[pj];
                for(int i = j + 1; i < solvedCols; i++)
                    work1[permutation[i]] -= weightedJacobian[i][pj] * tmp;

            }

            sum2 = 0.0D;
            for(int j = 0; j < solvedCols; j++)
            {
                double s = work1[permutation[j]];
                sum2 += s * s;
            }

            double correction = fp / (delta * sum2);
            if(fp > 0.0D)
                parl = FastMath.max(parl, lmPar);
            else
            if(fp < 0.0D)
                paru = FastMath.min(paru, lmPar);
            lmPar = FastMath.max(parl, lmPar + correction);
        }

        return lmPar;
    }

    private void determineLMDirection(double qy[], double diag[], double lmDiag[], InternalData internalData, int solvedCols, double work[], double lmDir[])
    {
        int permutation[] = internalData.permutation;
        double weightedJacobian[][] = internalData.weightedJacobian;
        double diagR[] = internalData.diagR;
        for(int j = 0; j < solvedCols; j++)
        {
            int pj = permutation[j];
            for(int i = j + 1; i < solvedCols; i++)
                weightedJacobian[i][pj] = weightedJacobian[j][permutation[i]];

            lmDir[j] = diagR[pj];
            work[j] = qy[j];
        }

        for(int j = 0; j < solvedCols; j++)
        {
            int pj = permutation[j];
            double dpj = diag[pj];
            if(dpj != 0.0D)
                Arrays.fill(lmDiag, j + 1, lmDiag.length, 0.0D);
            lmDiag[j] = dpj;
            double qtbpj = 0.0D;
            for(int k = j; k < solvedCols; k++)
            {
                int pk = permutation[k];
                if(lmDiag[k] == 0.0D)
                    continue;
                double rkk = weightedJacobian[k][pk];
                double sin;
                double cos;
                if(FastMath.abs(rkk) < FastMath.abs(lmDiag[k]))
                {
                    double cotan = rkk / lmDiag[k];
                    sin = 1.0D / FastMath.sqrt(1.0D + cotan * cotan);
                    cos = sin * cotan;
                } else
                {
                    double tan = lmDiag[k] / rkk;
                    cos = 1.0D / FastMath.sqrt(1.0D + tan * tan);
                    sin = cos * tan;
                }
                weightedJacobian[k][pk] = cos * rkk + sin * lmDiag[k];
                double temp = cos * work[k] + sin * qtbpj;
                qtbpj = -sin * work[k] + cos * qtbpj;
                work[k] = temp;
                for(int i = k + 1; i < solvedCols; i++)
                {
                    double rik = weightedJacobian[i][pk];
                    double temp2 = cos * rik + sin * lmDiag[i];
                    lmDiag[i] = -sin * rik + cos * lmDiag[i];
                    weightedJacobian[i][pk] = temp2;
                }

            }

            lmDiag[j] = weightedJacobian[j][permutation[j]];
            weightedJacobian[j][permutation[j]] = lmDir[j];
        }

        int nSing = solvedCols;
        for(int j = 0; j < solvedCols; j++)
        {
            if(lmDiag[j] == 0.0D && nSing == solvedCols)
                nSing = j;
            if(nSing < solvedCols)
                work[j] = 0.0D;
        }

        if(nSing > 0)
        {
            for(int j = nSing - 1; j >= 0; j--)
            {
                int pj = permutation[j];
                double sum = 0.0D;
                for(int i = j + 1; i < nSing; i++)
                    sum += weightedJacobian[i][pj] * work[i];

                work[j] = (work[j] - sum) / lmDiag[j];
            }

        }
        for(int j = 0; j < lmDir.length; j++)
            lmDir[permutation[j]] = work[j];

    }

    private InternalData qrDecomposition(RealMatrix jacobian, int solvedCols)
        throws ConvergenceException
    {
        double weightedJacobian[][] = jacobian.scalarMultiply(-1D).getData();
        int nR = weightedJacobian.length;
        int nC = weightedJacobian[0].length;
        int permutation[] = new int[nC];
        double diagR[] = new double[nC];
        double jacNorm[] = new double[nC];
        double beta[] = new double[nC];
        for(int k = 0; k < nC; k++)
        {
            permutation[k] = k;
            double norm2 = 0.0D;
            for(int i = 0; i < nR; i++)
            {
                double akk = weightedJacobian[i][k];
                norm2 += akk * akk;
            }

            jacNorm[k] = FastMath.sqrt(norm2);
        }

        for(int k = 0; k < nC; k++)
        {
            int nextColumn = -1;
            double ak2 = (-1.0D / 0.0D);
            for(int i = k; i < nC; i++)
            {
                double norm2 = 0.0D;
                for(int j = k; j < nR; j++)
                {
                    double aki = weightedJacobian[j][permutation[i]];
                    norm2 += aki * aki;
                }

                if(Double.isInfinite(norm2) || Double.isNaN(norm2))
                    throw new ConvergenceException(LocalizedFormats.UNABLE_TO_PERFORM_QR_DECOMPOSITION_ON_JACOBIAN, new Object[] {
                        Integer.valueOf(nR), Integer.valueOf(nC)
                    });
                if(norm2 > ak2)
                {
                    nextColumn = i;
                    ak2 = norm2;
                }
            }

            if(ak2 <= qrRankingThreshold)
                return new InternalData(weightedJacobian, permutation, k, diagR, jacNorm, beta);
            int pk = permutation[nextColumn];
            permutation[nextColumn] = permutation[k];
            permutation[k] = pk;
            double akk = weightedJacobian[k][pk];
            double alpha = akk <= 0.0D ? FastMath.sqrt(ak2) : -FastMath.sqrt(ak2);
            double betak = 1.0D / (ak2 - akk * alpha);
            beta[pk] = betak;
            diagR[pk] = alpha;
            weightedJacobian[k][pk] -= alpha;
            for(int dk = nC - 1 - k; dk > 0; dk--)
            {
                double gamma = 0.0D;
                for(int j = k; j < nR; j++)
                    gamma += weightedJacobian[j][pk] * weightedJacobian[j][permutation[k + dk]];

                gamma *= betak;
                for(int j = k; j < nR; j++)
                    weightedJacobian[j][permutation[k + dk]] -= gamma * weightedJacobian[j][pk];

            }

        }

        return new InternalData(weightedJacobian, permutation, solvedCols, diagR, jacNorm, beta);
    }

    private void qTy(double y[], InternalData internalData)
    {
        double weightedJacobian[][] = internalData.weightedJacobian;
        int permutation[] = internalData.permutation;
        double beta[] = internalData.beta;
        int nR = weightedJacobian.length;
        int nC = weightedJacobian[0].length;
        for(int k = 0; k < nC; k++)
        {
            int pk = permutation[k];
            double gamma = 0.0D;
            for(int i = k; i < nR; i++)
                gamma += weightedJacobian[i][pk] * y[i];

            gamma *= beta[pk];
            for(int i = k; i < nR; i++)
                y[i] -= gamma * weightedJacobian[i][pk];

        }

    }

    private static final double TWO_EPS;
    private final double initialStepBoundFactor;
    private final double costRelativeTolerance;
    private final double parRelativeTolerance;
    private final double orthoTolerance;
    private final double qrRankingThreshold;

    static 
    {
        TWO_EPS = 2D * Precision.EPSILON;
    }
}
