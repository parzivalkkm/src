// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LevenbergMarquardtEstimator.java

package org.apache.commons.math.estimation;

import java.io.Serializable;
import java.util.Arrays;

// Referenced classes of package org.apache.commons.math.estimation:
//            AbstractEstimator, EstimationException, EstimatedParameter, EstimationProblem

/**
 * @deprecated Class LevenbergMarquardtEstimator is deprecated
 */

public class LevenbergMarquardtEstimator extends AbstractEstimator
    implements Serializable
{

    public LevenbergMarquardtEstimator()
    {
        setMaxCostEval(1000);
        setInitialStepBoundFactor(100D);
        setCostRelativeTolerance(1E-010D);
        setParRelativeTolerance(1E-010D);
        setOrthoTolerance(1E-010D);
    }

    public void setInitialStepBoundFactor(double initialStepBoundFactor)
    {
        this.initialStepBoundFactor = initialStepBoundFactor;
    }

    public void setCostRelativeTolerance(double costRelativeTolerance)
    {
        this.costRelativeTolerance = costRelativeTolerance;
    }

    public void setParRelativeTolerance(double parRelativeTolerance)
    {
        this.parRelativeTolerance = parRelativeTolerance;
    }

    public void setOrthoTolerance(double orthoTolerance)
    {
        this.orthoTolerance = orthoTolerance;
    }

    public void estimate(EstimationProblem problem)
        throws EstimationException
    {
        initializeEstimate(problem);
        solvedCols = Math.min(rows, cols);
        diagR = new double[cols];
        jacNorm = new double[cols];
        beta = new double[cols];
        permutation = new int[cols];
        lmDir = new double[cols];
        double delta = 0.0D;
        double xNorm = 0.0D;
        double diag[] = new double[cols];
        double oldX[] = new double[cols];
        double oldRes[] = new double[rows];
        double work1[] = new double[cols];
        double work2[] = new double[cols];
        double work3[] = new double[cols];
        updateResidualsAndCost();
        lmPar = 0.0D;
        boolean firstIteration = true;
label0:
        do
        {
            updateJacobian();
            qrDecomposition();
            qTy(residuals);
            for(int k = 0; k < solvedCols; k++)
            {
                int pk = permutation[k];
                jacobian[k * cols + pk] = diagR[pk];
            }

            if(firstIteration)
            {
                xNorm = 0.0D;
                for(int k = 0; k < cols; k++)
                {
                    double dk = jacNorm[k];
                    if(dk == 0.0D)
                        dk = 1.0D;
                    double xk = dk * parameters[k].getEstimate();
                    xNorm += xk * xk;
                    diag[k] = dk;
                }

                xNorm = Math.sqrt(xNorm);
                delta = xNorm != 0.0D ? initialStepBoundFactor * xNorm : initialStepBoundFactor;
            }
            double maxCosine = 0.0D;
            if(cost != 0.0D)
            {
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    double s = jacNorm[pj];
                    if(s == 0.0D)
                        continue;
                    double sum = 0.0D;
                    int index = pj;
                    for(int i = 0; i <= j; i++)
                    {
                        sum += jacobian[index] * residuals[i];
                        index += cols;
                    }

                    maxCosine = Math.max(maxCosine, Math.abs(sum) / (s * cost));
                }

            }
            if(maxCosine <= orthoTolerance)
                return;
            for(int j = 0; j < cols; j++)
                diag[j] = Math.max(diag[j], jacNorm[j]);

            double ratio = 0.0D;
            do
            {
                if(ratio >= 0.0001D)
                    continue label0;
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    oldX[pj] = parameters[pj].getEstimate();
                }

                double previousCost = cost;
                double tmpVec[] = residuals;
                residuals = oldRes;
                oldRes = tmpVec;
                determineLMParameter(oldRes, delta, diag, work1, work2, work3);
                double lmNorm = 0.0D;
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    lmDir[pj] = -lmDir[pj];
                    parameters[pj].setEstimate(oldX[pj] + lmDir[pj]);
                    double s = diag[pj] * lmDir[pj];
                    lmNorm += s * s;
                }

                lmNorm = Math.sqrt(lmNorm);
                if(firstIteration)
                    delta = Math.min(delta, lmNorm);
                updateResidualsAndCost();
                double actRed = -1D;
                if(0.10000000000000001D * cost < previousCost)
                {
                    double r = cost / previousCost;
                    actRed = 1.0D - r * r;
                }
                for(int j = 0; j < solvedCols; j++)
                {
                    int pj = permutation[j];
                    double dirJ = lmDir[pj];
                    work1[j] = 0.0D;
                    int index = pj;
                    for(int i = 0; i <= j; i++)
                    {
                        work1[i] += jacobian[index] * dirJ;
                        index += cols;
                    }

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
                    if(0.10000000000000001D * cost >= previousCost || tmp < 0.10000000000000001D)
                        tmp = 0.10000000000000001D;
                    delta = tmp * Math.min(delta, 10D * lmNorm);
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
                    for(int k = 0; k < cols; k++)
                    {
                        double xK = diag[k] * parameters[k].getEstimate();
                        xNorm += xK * xK;
                    }

                    xNorm = Math.sqrt(xNorm);
                } else
                {
                    cost = previousCost;
                    for(int j = 0; j < solvedCols; j++)
                    {
                        int pj = permutation[j];
                        parameters[pj].setEstimate(oldX[pj]);
                    }

                    tmpVec = residuals;
                    residuals = oldRes;
                    oldRes = tmpVec;
                }
                if(Math.abs(actRed) <= costRelativeTolerance && preRed <= costRelativeTolerance && ratio <= 2D || delta <= parRelativeTolerance * xNorm)
                    return;
                if(Math.abs(actRed) <= 2.2204E-016D && preRed <= 2.2204E-016D && ratio <= 2D)
                    throw new EstimationException("cost relative tolerance is too small ({0}), no further reduction in the sum of squares is possible", new Object[] {
                        Double.valueOf(costRelativeTolerance)
                    });
                if(delta <= 2.2204E-016D * xNorm)
                    throw new EstimationException("parameters relative tolerance is too small ({0}), no further improvement in the approximate solution is possible", new Object[] {
                        Double.valueOf(parRelativeTolerance)
                    });
            } while(maxCosine > 2.2204E-016D);
            break;
        } while(true);
        throw new EstimationException("orthogonality tolerance is too small ({0}), solution is orthogonal to the jacobian", new Object[] {
            Double.valueOf(orthoTolerance)
        });
    }

    private void determineLMParameter(double qy[], double delta, double diag[], double work1[], double work2[], double work3[])
    {
        for(int j = 0; j < rank; j++)
            lmDir[permutation[j]] = qy[j];

        for(int j = rank; j < cols; j++)
            lmDir[permutation[j]] = 0.0D;

        for(int k = rank - 1; k >= 0; k--)
        {
            int pk = permutation[k];
            double ypk = lmDir[pk] / diagR[pk];
            int index = pk;
            for(int i = 0; i < k; i++)
            {
                lmDir[permutation[i]] -= ypk * jacobian[index];
                index += cols;
            }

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

        dxNorm = Math.sqrt(dxNorm);
        double fp = dxNorm - delta;
        if(fp <= 0.10000000000000001D * delta)
        {
            lmPar = 0.0D;
            return;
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
                int index = pj;
                for(int i = 0; i < j; i++)
                {
                    sum += jacobian[index] * work1[permutation[i]];
                    index += cols;
                }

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
            int index = pj;
            for(int i = 0; i <= j; i++)
            {
                sum += jacobian[index] * qy[i];
                index += cols;
            }

            sum /= diag[pj];
            sum2 += sum * sum;
        }

        double gNorm = Math.sqrt(sum2);
        double paru = gNorm / delta;
        if(paru == 0.0D)
            paru = 2.2251000000000002E-308D / Math.min(delta, 0.10000000000000001D);
        lmPar = Math.min(paru, Math.max(lmPar, parl));
        if(lmPar == 0.0D)
            lmPar = gNorm / dxNorm;
        for(int countdown = 10; countdown >= 0; countdown--)
        {
            if(lmPar == 0.0D)
                lmPar = Math.max(2.2251000000000002E-308D, 0.001D * paru);
            double sPar = Math.sqrt(lmPar);
            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                work1[pj] = sPar * diag[pj];
            }

            determineLMDirection(qy, work1, work2, work3);
            dxNorm = 0.0D;
            for(int j = 0; j < solvedCols; j++)
            {
                int pj = permutation[j];
                double s = diag[pj] * lmDir[pj];
                work3[pj] = s;
                dxNorm += s * s;
            }

            dxNorm = Math.sqrt(dxNorm);
            double previousFP = fp;
            fp = dxNorm - delta;
            if(Math.abs(fp) <= 0.10000000000000001D * delta || parl == 0.0D && fp <= previousFP && previousFP < 0.0D)
                return;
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
                    work1[permutation[i]] -= jacobian[i * cols + pj] * tmp;

            }

            sum2 = 0.0D;
            for(int j = 0; j < solvedCols; j++)
            {
                double s = work1[permutation[j]];
                sum2 += s * s;
            }

            double correction = fp / (delta * sum2);
            if(fp > 0.0D)
                parl = Math.max(parl, lmPar);
            else
            if(fp < 0.0D)
                paru = Math.min(paru, lmPar);
            lmPar = Math.max(parl, lmPar + correction);
        }

    }

    private void determineLMDirection(double qy[], double diag[], double lmDiag[], double work[])
    {
        for(int j = 0; j < solvedCols; j++)
        {
            int pj = permutation[j];
            for(int i = j + 1; i < solvedCols; i++)
                jacobian[i * cols + pj] = jacobian[j * cols + permutation[i]];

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
                double rkk = jacobian[k * cols + pk];
                double sin;
                double cos;
                if(Math.abs(rkk) < Math.abs(lmDiag[k]))
                {
                    double cotan = rkk / lmDiag[k];
                    sin = 1.0D / Math.sqrt(1.0D + cotan * cotan);
                    cos = sin * cotan;
                } else
                {
                    double tan = lmDiag[k] / rkk;
                    cos = 1.0D / Math.sqrt(1.0D + tan * tan);
                    sin = cos * tan;
                }
                jacobian[k * cols + pk] = cos * rkk + sin * lmDiag[k];
                double temp = cos * work[k] + sin * qtbpj;
                qtbpj = -sin * work[k] + cos * qtbpj;
                work[k] = temp;
                for(int i = k + 1; i < solvedCols; i++)
                {
                    double rik = jacobian[i * cols + pk];
                    double temp2 = cos * rik + sin * lmDiag[i];
                    lmDiag[i] = -sin * rik + cos * lmDiag[i];
                    jacobian[i * cols + pk] = temp2;
                }

            }

            int index = j * cols + permutation[j];
            lmDiag[j] = jacobian[index];
            jacobian[index] = lmDir[j];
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
                    sum += jacobian[i * cols + pj] * work[i];

                work[j] = (work[j] - sum) / lmDiag[j];
            }

        }
        for(int j = 0; j < lmDir.length; j++)
            lmDir[permutation[j]] = work[j];

    }

    private void qrDecomposition()
        throws EstimationException
    {
        for(int k = 0; k < cols; k++)
        {
            permutation[k] = k;
            double norm2 = 0.0D;
            for(int index = k; index < jacobian.length; index += cols)
            {
                double akk = jacobian[index];
                norm2 += akk * akk;
            }

            jacNorm[k] = Math.sqrt(norm2);
        }

        for(int k = 0; k < cols; k++)
        {
            int nextColumn = -1;
            double ak2 = (-1.0D / 0.0D);
            for(int i = k; i < cols; i++)
            {
                double norm2 = 0.0D;
                int iDiag = k * cols + permutation[i];
                for(int index = iDiag; index < jacobian.length; index += cols)
                {
                    double aki = jacobian[index];
                    norm2 += aki * aki;
                }

                if(Double.isInfinite(norm2) || Double.isNaN(norm2))
                    throw new EstimationException("unable to perform Q.R decomposition on the {0}x{1} jacobian matrix", new Object[] {
                        Integer.valueOf(rows), Integer.valueOf(cols)
                    });
                if(norm2 > ak2)
                {
                    nextColumn = i;
                    ak2 = norm2;
                }
            }

            if(ak2 == 0.0D)
            {
                rank = k;
                return;
            }
            int pk = permutation[nextColumn];
            permutation[nextColumn] = permutation[k];
            permutation[k] = pk;
            int kDiag = k * cols + pk;
            double akk = jacobian[kDiag];
            double alpha = akk <= 0.0D ? Math.sqrt(ak2) : -Math.sqrt(ak2);
            double betak = 1.0D / (ak2 - akk * alpha);
            beta[pk] = betak;
            diagR[pk] = alpha;
            jacobian[kDiag] -= alpha;
            for(int dk = cols - 1 - k; dk > 0; dk--)
            {
                int dkp = permutation[k + dk] - pk;
                double gamma = 0.0D;
                for(int index = kDiag; index < jacobian.length; index += cols)
                    gamma += jacobian[index] * jacobian[index + dkp];

                gamma *= betak;
                for(int index = kDiag; index < jacobian.length; index += cols)
                    jacobian[index + dkp] -= gamma * jacobian[index];

            }

        }

        rank = solvedCols;
    }

    private void qTy(double y[])
    {
        for(int k = 0; k < cols; k++)
        {
            int pk = permutation[k];
            int kDiag = k * cols + pk;
            double gamma = 0.0D;
            int index = kDiag;
            for(int i = k; i < rows; i++)
            {
                gamma += jacobian[index] * y[i];
                index += cols;
            }

            gamma *= beta[pk];
            index = kDiag;
            for(int i = k; i < rows; i++)
            {
                y[i] -= gamma * jacobian[index];
                index += cols;
            }

        }

    }

    private static final long serialVersionUID = 0xb0d0625024428eb5L;
    private int solvedCols;
    private double diagR[];
    private double jacNorm[];
    private double beta[];
    private int permutation[];
    private int rank;
    private double lmPar;
    private double lmDir[];
    private double initialStepBoundFactor;
    private double costRelativeTolerance;
    private double parRelativeTolerance;
    private double orthoTolerance;
}
