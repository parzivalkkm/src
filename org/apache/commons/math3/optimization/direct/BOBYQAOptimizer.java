// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BOBYQAOptimizer.java

package org.apache.commons.math3.optimization.direct;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.optimization.direct:
//            BaseAbstractMultivariateSimpleBoundsOptimizer

/**
 * @deprecated Class BOBYQAOptimizer is deprecated
 */

public class BOBYQAOptimizer extends BaseAbstractMultivariateSimpleBoundsOptimizer
    implements MultivariateOptimizer
{
    private static class PathIsExploredException extends RuntimeException
    {

        private static final long serialVersionUID = 0xa5804c4561f2cbdL;
        private static final String PATH_IS_EXPLORED = "If this exception is thrown, just remove it from the code";

        PathIsExploredException()
        {
            super((new StringBuilder()).append("If this exception is thrown, just remove it from the code ").append(BOBYQAOptimizer.caller(3)).toString());
        }
    }


    public BOBYQAOptimizer(int numberOfInterpolationPoints)
    {
        this(numberOfInterpolationPoints, 10D, 1E-008D);
    }

    public BOBYQAOptimizer(int numberOfInterpolationPoints, double initialTrustRegionRadius, double stoppingTrustRegionRadius)
    {
        super(null);
        this.numberOfInterpolationPoints = numberOfInterpolationPoints;
        this.initialTrustRegionRadius = initialTrustRegionRadius;
        this.stoppingTrustRegionRadius = stoppingTrustRegionRadius;
    }

    protected PointValuePair doOptimize()
    {
        double lowerBound[] = getLowerBound();
        double upperBound[] = getUpperBound();
        setup(lowerBound, upperBound);
        isMinimize = getGoalType() == GoalType.MINIMIZE;
        currentBest = new ArrayRealVector(getStartPoint());
        double value = bobyqa(lowerBound, upperBound);
        return new PointValuePair(currentBest.getDataRef(), isMinimize ? value : -value);
    }

    private double bobyqa(double lowerBound[], double upperBound[])
    {
        printMethod();
        int n = currentBest.getDimension();
        for(int j = 0; j < n; j++)
        {
            double boundDiff = boundDifference[j];
            lowerDifference.setEntry(j, lowerBound[j] - currentBest.getEntry(j));
            upperDifference.setEntry(j, upperBound[j] - currentBest.getEntry(j));
            if(lowerDifference.getEntry(j) >= -initialTrustRegionRadius)
            {
                if(lowerDifference.getEntry(j) >= 0.0D)
                {
                    currentBest.setEntry(j, lowerBound[j]);
                    lowerDifference.setEntry(j, 0.0D);
                    upperDifference.setEntry(j, boundDiff);
                } else
                {
                    currentBest.setEntry(j, lowerBound[j] + initialTrustRegionRadius);
                    lowerDifference.setEntry(j, -initialTrustRegionRadius);
                    double deltaOne = upperBound[j] - currentBest.getEntry(j);
                    upperDifference.setEntry(j, FastMath.max(deltaOne, initialTrustRegionRadius));
                }
                continue;
            }
            if(upperDifference.getEntry(j) > initialTrustRegionRadius)
                continue;
            if(upperDifference.getEntry(j) <= 0.0D)
            {
                currentBest.setEntry(j, upperBound[j]);
                lowerDifference.setEntry(j, -boundDiff);
                upperDifference.setEntry(j, 0.0D);
            } else
            {
                currentBest.setEntry(j, upperBound[j] - initialTrustRegionRadius);
                double deltaOne = lowerBound[j] - currentBest.getEntry(j);
                double deltaTwo = -initialTrustRegionRadius;
                lowerDifference.setEntry(j, FastMath.min(deltaOne, deltaTwo));
                upperDifference.setEntry(j, initialTrustRegionRadius);
            }
        }

        return bobyqb(lowerBound, upperBound);
    }

    private double bobyqb(double lowerBound[], double upperBound[])
    {
        int n;
        int npt;
        int nptm;
        int nh;
        ArrayRealVector work1;
        ArrayRealVector work2;
        ArrayRealVector work3;
        double cauchy;
        double alpha;
        double dsq;
        double crvmin;
        double xoptsq;
        double fsave;
        int ntrits;
        int itest;
        int knew;
        int nfsav;
        double rho;
        double delta;
        double diffa;
        double diffb;
        double diffc;
        double f;
        double beta;
        double adelt;
        double denom;
        double ratio;
        double dnorm;
        double distsq;
        int state;
        printMethod();
        n = currentBest.getDimension();
        npt = numberOfInterpolationPoints;
        int np = n + 1;
        nptm = npt - np;
        nh = (n * np) / 2;
        work1 = new ArrayRealVector(n);
        work2 = new ArrayRealVector(npt);
        work3 = new ArrayRealVector(npt);
        cauchy = (0.0D / 0.0D);
        alpha = (0.0D / 0.0D);
        dsq = (0.0D / 0.0D);
        crvmin = (0.0D / 0.0D);
        trustRegionCenterInterpolationPointIndex = 0;
        prelim(lowerBound, upperBound);
        xoptsq = 0.0D;
        for(int i = 0; i < n; i++)
        {
            trustRegionCenterOffset.setEntry(i, interpolationPoints.getEntry(trustRegionCenterInterpolationPointIndex, i));
            double deltaOne = trustRegionCenterOffset.getEntry(i);
            xoptsq += deltaOne * deltaOne;
        }

        fsave = fAtInterpolationPoints.getEntry(0);
        int kbase = 0;
        ntrits = 0;
        itest = 0;
        knew = 0;
        nfsav = getEvaluations();
        rho = initialTrustRegionRadius;
        delta = rho;
        diffa = 0.0D;
        diffb = 0.0D;
        diffc = 0.0D;
        f = 0.0D;
        beta = 0.0D;
        adelt = 0.0D;
        denom = 0.0D;
        ratio = 0.0D;
        dnorm = 0.0D;
        double scaden = 0.0D;
        double biglsq = 0.0D;
        distsq = 0.0D;
        state = 20;
_L13:
        state;
        JVM INSTR lookupswitch 9: default 5751
    //                   20: 324
    //                   60: 587
    //                   90: 1002
    //                   210: 1985
    //                   230: 2056
    //                   360: 2951
    //                   650: 5217
    //                   680: 5447
    //                   720: 5569;
           goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L8 _L9 _L10
_L2:
        printState(20);
        if(trustRegionCenterInterpolationPointIndex != 0)
        {
            int ih = 0;
            for(int j = 0; j < n; j++)
            {
                for(int i = 0; i <= j; i++)
                {
                    if(i < j)
                        gradientAtTrustRegionCenter.setEntry(j, gradientAtTrustRegionCenter.getEntry(j) + modelSecondDerivativesValues.getEntry(ih) * trustRegionCenterOffset.getEntry(i));
                    gradientAtTrustRegionCenter.setEntry(i, gradientAtTrustRegionCenter.getEntry(i) + modelSecondDerivativesValues.getEntry(ih) * trustRegionCenterOffset.getEntry(j));
                    ih++;
                }

            }

            if(getEvaluations() > npt)
            {
                for(int k = 0; k < npt; k++)
                {
                    double temp = 0.0D;
                    for(int j = 0; j < n; j++)
                        temp += interpolationPoints.getEntry(k, j) * trustRegionCenterOffset.getEntry(j);

                    temp *= modelSecondDerivativesParameters.getEntry(k);
                    for(int i = 0; i < n; i++)
                        gradientAtTrustRegionCenter.setEntry(i, gradientAtTrustRegionCenter.getEntry(i) + temp * interpolationPoints.getEntry(k, i));

                }

            }
        }
_L3:
        printState(60);
        ArrayRealVector gnew = new ArrayRealVector(n);
        ArrayRealVector xbdi = new ArrayRealVector(n);
        ArrayRealVector s = new ArrayRealVector(n);
        ArrayRealVector hs = new ArrayRealVector(n);
        ArrayRealVector hred = new ArrayRealVector(n);
        double dsqCrvmin[] = trsbox(delta, gnew, xbdi, s, hs, hred);
        dsq = dsqCrvmin[0];
        crvmin = dsqCrvmin[1];
        double deltaOne = delta;
        double deltaTwo = FastMath.sqrt(dsq);
        dnorm = FastMath.min(deltaOne, deltaTwo);
        if(dnorm >= 0.5D * rho) goto _L12; else goto _L11
_L11:
        ntrits = -1;
        double deltaOne = 10D * rho;
        distsq = deltaOne * deltaOne;
        if(getEvaluations() <= nfsav + 2)
        {
            state = 650;
        } else
        {
            deltaOne = FastMath.max(diffa, diffb);
            double errbig = FastMath.max(deltaOne, diffc);
            double frhosq = rho * 0.125D * rho;
            if(crvmin > 0.0D && errbig > frhosq * crvmin)
            {
                state = 650;
            } else
            {
                double bdtol = errbig / rho;
                for(int j = 0; j < n; j++)
                {
                    double bdtest = bdtol;
                    if(newPoint.getEntry(j) == lowerDifference.getEntry(j))
                        bdtest = work1.getEntry(j);
                    if(newPoint.getEntry(j) == upperDifference.getEntry(j))
                        bdtest = -work1.getEntry(j);
                    if(bdtest >= bdtol)
                        continue;
                    double curv = modelSecondDerivativesValues.getEntry((j + j * j) / 2);
                    for(int k = 0; k < npt; k++)
                    {
                        double d1 = interpolationPoints.getEntry(k, j);
                        curv += modelSecondDerivativesParameters.getEntry(k) * (d1 * d1);
                    }

                    bdtest += 0.5D * curv * rho;
                    if(bdtest >= bdtol)
                        continue;
                    state = 650;
                    break;
                }

                state = 680;
            }
        }
          goto _L13
_L12:
        ntrits++;
_L4:
        printState(90);
        if(dsq <= xoptsq * 0.001D)
        {
            double fracsq = xoptsq * 0.25D;
            double sumpq = 0.0D;
            for(int k = 0; k < npt; k++)
            {
                sumpq += modelSecondDerivativesParameters.getEntry(k);
                double sum = -0.5D * xoptsq;
                for(int i = 0; i < n; i++)
                    sum += interpolationPoints.getEntry(k, i) * trustRegionCenterOffset.getEntry(i);

                work2.setEntry(k, sum);
                double temp = fracsq - 0.5D * sum;
                for(int i = 0; i < n; i++)
                {
                    work1.setEntry(i, bMatrix.getEntry(k, i));
                    lagrangeValuesAtNewPoint.setEntry(i, sum * interpolationPoints.getEntry(k, i) + temp * trustRegionCenterOffset.getEntry(i));
                    int ip = npt + i;
                    for(int j = 0; j <= i; j++)
                        bMatrix.setEntry(ip, j, bMatrix.getEntry(ip, j) + work1.getEntry(i) * lagrangeValuesAtNewPoint.getEntry(j) + lagrangeValuesAtNewPoint.getEntry(i) * work1.getEntry(j));

                }

            }

            for(int m = 0; m < nptm; m++)
            {
                double sumz = 0.0D;
                double sumw = 0.0D;
                for(int k = 0; k < npt; k++)
                {
                    sumz += zMatrix.getEntry(k, m);
                    lagrangeValuesAtNewPoint.setEntry(k, work2.getEntry(k) * zMatrix.getEntry(k, m));
                    sumw += lagrangeValuesAtNewPoint.getEntry(k);
                }

                for(int j = 0; j < n; j++)
                {
                    double sum = (fracsq * sumz - 0.5D * sumw) * trustRegionCenterOffset.getEntry(j);
                    for(int k = 0; k < npt; k++)
                        sum += lagrangeValuesAtNewPoint.getEntry(k) * interpolationPoints.getEntry(k, j);

                    work1.setEntry(j, sum);
                    for(int k = 0; k < npt; k++)
                        bMatrix.setEntry(k, j, bMatrix.getEntry(k, j) + sum * zMatrix.getEntry(k, m));

                }

                for(int i = 0; i < n; i++)
                {
                    int ip = i + npt;
                    double temp = work1.getEntry(i);
                    for(int j = 0; j <= i; j++)
                        bMatrix.setEntry(ip, j, bMatrix.getEntry(ip, j) + temp * work1.getEntry(j));

                }

            }

            int ih = 0;
            for(int j = 0; j < n; j++)
            {
                work1.setEntry(j, -0.5D * sumpq * trustRegionCenterOffset.getEntry(j));
                for(int k = 0; k < npt; k++)
                {
                    work1.setEntry(j, work1.getEntry(j) + modelSecondDerivativesParameters.getEntry(k) * interpolationPoints.getEntry(k, j));
                    interpolationPoints.setEntry(k, j, interpolationPoints.getEntry(k, j) - trustRegionCenterOffset.getEntry(j));
                }

                for(int i = 0; i <= j; i++)
                {
                    modelSecondDerivativesValues.setEntry(ih, modelSecondDerivativesValues.getEntry(ih) + work1.getEntry(i) * trustRegionCenterOffset.getEntry(j) + trustRegionCenterOffset.getEntry(i) * work1.getEntry(j));
                    bMatrix.setEntry(npt + i, j, bMatrix.getEntry(npt + j, i));
                    ih++;
                }

            }

            for(int i = 0; i < n; i++)
            {
                originShift.setEntry(i, originShift.getEntry(i) + trustRegionCenterOffset.getEntry(i));
                newPoint.setEntry(i, newPoint.getEntry(i) - trustRegionCenterOffset.getEntry(i));
                lowerDifference.setEntry(i, lowerDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i));
                upperDifference.setEntry(i, upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i));
                trustRegionCenterOffset.setEntry(i, 0.0D);
            }

            xoptsq = 0.0D;
        }
        if(ntrits == 0)
            state = 210;
        else
            state = 230;
          goto _L13
_L5:
        printState(210);
        double alphaCauchy[] = altmov(knew, adelt);
        alpha = alphaCauchy[0];
        cauchy = alphaCauchy[1];
        for(int i = 0; i < n; i++)
            trialStepPoint.setEntry(i, newPoint.getEntry(i) - trustRegionCenterOffset.getEntry(i));

_L6:
        printState(230);
        for(int k = 0; k < npt; k++)
        {
            double suma = 0.0D;
            double sumb = 0.0D;
            double sum = 0.0D;
            for(int j = 0; j < n; j++)
            {
                suma += interpolationPoints.getEntry(k, j) * trialStepPoint.getEntry(j);
                sumb += interpolationPoints.getEntry(k, j) * trustRegionCenterOffset.getEntry(j);
                sum += bMatrix.getEntry(k, j) * trialStepPoint.getEntry(j);
            }

            work3.setEntry(k, suma * (0.5D * suma + sumb));
            lagrangeValuesAtNewPoint.setEntry(k, sum);
            work2.setEntry(k, suma);
        }

        beta = 0.0D;
        for(int m = 0; m < nptm; m++)
        {
            double sum = 0.0D;
            for(int k = 0; k < npt; k++)
                sum += zMatrix.getEntry(k, m) * work3.getEntry(k);

            beta -= sum * sum;
            for(int k = 0; k < npt; k++)
                lagrangeValuesAtNewPoint.setEntry(k, lagrangeValuesAtNewPoint.getEntry(k) + sum * zMatrix.getEntry(k, m));

        }

        dsq = 0.0D;
        double bsum = 0.0D;
        double dx = 0.0D;
        for(int j = 0; j < n; j++)
        {
            double d1 = trialStepPoint.getEntry(j);
            dsq += d1 * d1;
            double sum = 0.0D;
            for(int k = 0; k < npt; k++)
                sum += work3.getEntry(k) * bMatrix.getEntry(k, j);

            bsum += sum * trialStepPoint.getEntry(j);
            int jp = npt + j;
            for(int i = 0; i < n; i++)
                sum += bMatrix.getEntry(jp, i) * trialStepPoint.getEntry(i);

            lagrangeValuesAtNewPoint.setEntry(jp, sum);
            bsum += sum * trialStepPoint.getEntry(j);
            dx += trialStepPoint.getEntry(j) * trustRegionCenterOffset.getEntry(j);
        }

        beta = (dx * dx + dsq * (xoptsq + dx + dx + 0.5D * dsq) + beta) - bsum;
        lagrangeValuesAtNewPoint.setEntry(trustRegionCenterInterpolationPointIndex, lagrangeValuesAtNewPoint.getEntry(trustRegionCenterInterpolationPointIndex) + 1.0D);
        if(ntrits != 0) goto _L15; else goto _L14
_L14:
        double d1 = lagrangeValuesAtNewPoint.getEntry(knew);
        denom = d1 * d1 + alpha * beta;
        if(denom >= cauchy || cauchy <= 0.0D) goto _L7; else goto _L16
_L16:
        for(int i = 0; i < n; i++)
        {
            newPoint.setEntry(i, alternativeNewPoint.getEntry(i));
            trialStepPoint.setEntry(i, newPoint.getEntry(i) - trustRegionCenterOffset.getEntry(i));
        }

        cauchy = 0.0D;
        state = 230;
          goto _L13
_L15:
        double delsq = delta * delta;
        double scaden = 0.0D;
        double biglsq = 0.0D;
        knew = 0;
        for(int k = 0; k < npt; k++)
        {
            if(k == trustRegionCenterInterpolationPointIndex)
                continue;
            double hdiag = 0.0D;
            for(int m = 0; m < nptm; m++)
            {
                double d1 = zMatrix.getEntry(k, m);
                hdiag += d1 * d1;
            }

            double d2 = lagrangeValuesAtNewPoint.getEntry(k);
            double den = beta * hdiag + d2 * d2;
            distsq = 0.0D;
            for(int j = 0; j < n; j++)
            {
                double d3 = interpolationPoints.getEntry(k, j) - trustRegionCenterOffset.getEntry(j);
                distsq += d3 * d3;
            }

            double d4 = distsq / delsq;
            double temp = FastMath.max(1.0D, d4 * d4);
            if(temp * den > scaden)
            {
                scaden = temp * den;
                knew = k;
                denom = den;
            }
            double d5 = lagrangeValuesAtNewPoint.getEntry(k);
            biglsq = FastMath.max(biglsq, temp * (d5 * d5));
        }

_L7:
        printState(360);
        for(int i = 0; i < n; i++)
        {
            double d3 = lowerBound[i];
            double d4 = originShift.getEntry(i) + newPoint.getEntry(i);
            double d1 = FastMath.max(d3, d4);
            double d2 = upperBound[i];
            currentBest.setEntry(i, FastMath.min(d1, d2));
            if(newPoint.getEntry(i) == lowerDifference.getEntry(i))
                currentBest.setEntry(i, lowerBound[i]);
            if(newPoint.getEntry(i) == upperDifference.getEntry(i))
                currentBest.setEntry(i, upperBound[i]);
        }

        f = computeObjectiveValue(currentBest.toArray());
        if(!isMinimize)
            f = -f;
        if(ntrits != -1) goto _L18; else goto _L17
_L17:
        fsave = f;
        state = 720;
          goto _L13
_L18:
        double fopt;
        double vquad;
        fopt = fAtInterpolationPoints.getEntry(trustRegionCenterInterpolationPointIndex);
        vquad = 0.0D;
        int ih = 0;
        for(int j = 0; j < n; j++)
        {
            vquad += trialStepPoint.getEntry(j) * gradientAtTrustRegionCenter.getEntry(j);
            for(int i = 0; i <= j; i++)
            {
                double temp = trialStepPoint.getEntry(i) * trialStepPoint.getEntry(j);
                if(i == j)
                    temp *= 0.5D;
                vquad += modelSecondDerivativesValues.getEntry(ih) * temp;
                ih++;
            }

        }

        for(int k = 0; k < npt; k++)
        {
            double d1 = work2.getEntry(k);
            double d2 = d1 * d1;
            vquad += 0.5D * modelSecondDerivativesParameters.getEntry(k) * d2;
        }

        double diff = f - fopt - vquad;
        diffc = diffb;
        diffb = diffa;
        diffa = FastMath.abs(diff);
        if(dnorm > rho)
            nfsav = getEvaluations();
        if(ntrits > 0)
        {
            if(vquad >= 0.0D)
                throw new MathIllegalStateException(LocalizedFormats.TRUST_REGION_STEP_FAILED, new Object[] {
                    Double.valueOf(vquad)
                });
            ratio = (f - fopt) / vquad;
            double hDelta = 0.5D * delta;
            if(ratio <= 0.10000000000000001D)
                delta = FastMath.min(hDelta, dnorm);
            else
            if(ratio <= 0.69999999999999996D)
                delta = FastMath.max(hDelta, dnorm);
            else
                delta = FastMath.max(hDelta, 2D * dnorm);
            if(delta <= rho * 1.5D)
                delta = rho;
            if(f < fopt)
            {
                int ksav = knew;
                double densav = denom;
                double delsq = delta * delta;
                double scaden = 0.0D;
                double biglsq = 0.0D;
                knew = 0;
                for(int k = 0; k < npt; k++)
                {
                    double hdiag = 0.0D;
                    for(int m = 0; m < nptm; m++)
                    {
                        double d1 = zMatrix.getEntry(k, m);
                        hdiag += d1 * d1;
                    }

                    double d1 = lagrangeValuesAtNewPoint.getEntry(k);
                    double den = beta * hdiag + d1 * d1;
                    distsq = 0.0D;
                    for(int j = 0; j < n; j++)
                    {
                        double d2 = interpolationPoints.getEntry(k, j) - newPoint.getEntry(j);
                        distsq += d2 * d2;
                    }

                    double d3 = distsq / delsq;
                    double temp = FastMath.max(1.0D, d3 * d3);
                    if(temp * den > scaden)
                    {
                        scaden = temp * den;
                        knew = k;
                        denom = den;
                    }
                    double d4 = lagrangeValuesAtNewPoint.getEntry(k);
                    double d5 = temp * (d4 * d4);
                    biglsq = FastMath.max(biglsq, d5);
                }

                if(scaden <= 0.5D * biglsq)
                {
                    knew = ksav;
                    denom = densav;
                }
            }
        }
        update(beta, denom, knew);
        ih = 0;
        double pqold = modelSecondDerivativesParameters.getEntry(knew);
        modelSecondDerivativesParameters.setEntry(knew, 0.0D);
        for(int i = 0; i < n; i++)
        {
            double temp = pqold * interpolationPoints.getEntry(knew, i);
            for(int j = 0; j <= i; j++)
            {
                modelSecondDerivativesValues.setEntry(ih, modelSecondDerivativesValues.getEntry(ih) + temp * interpolationPoints.getEntry(knew, j));
                ih++;
            }

        }

        for(int m = 0; m < nptm; m++)
        {
            double temp = diff * zMatrix.getEntry(knew, m);
            for(int k = 0; k < npt; k++)
                modelSecondDerivativesParameters.setEntry(k, modelSecondDerivativesParameters.getEntry(k) + temp * zMatrix.getEntry(k, m));

        }

        fAtInterpolationPoints.setEntry(knew, f);
        for(int i = 0; i < n; i++)
        {
            interpolationPoints.setEntry(knew, i, newPoint.getEntry(i));
            work1.setEntry(i, bMatrix.getEntry(knew, i));
        }

        for(int k = 0; k < npt; k++)
        {
            double suma = 0.0D;
            for(int m = 0; m < nptm; m++)
                suma += zMatrix.getEntry(knew, m) * zMatrix.getEntry(k, m);

            double sumb = 0.0D;
            for(int j = 0; j < n; j++)
                sumb += interpolationPoints.getEntry(k, j) * trustRegionCenterOffset.getEntry(j);

            double temp = suma * sumb;
            for(int i = 0; i < n; i++)
                work1.setEntry(i, work1.getEntry(i) + temp * interpolationPoints.getEntry(k, i));

        }

        for(int i = 0; i < n; i++)
            gradientAtTrustRegionCenter.setEntry(i, gradientAtTrustRegionCenter.getEntry(i) + diff * work1.getEntry(i));

        if(f < fopt)
        {
            trustRegionCenterInterpolationPointIndex = knew;
            xoptsq = 0.0D;
            ih = 0;
            for(int j = 0; j < n; j++)
            {
                trustRegionCenterOffset.setEntry(j, newPoint.getEntry(j));
                double d1 = trustRegionCenterOffset.getEntry(j);
                xoptsq += d1 * d1;
                for(int i = 0; i <= j; i++)
                {
                    if(i < j)
                        gradientAtTrustRegionCenter.setEntry(j, gradientAtTrustRegionCenter.getEntry(j) + modelSecondDerivativesValues.getEntry(ih) * trialStepPoint.getEntry(i));
                    gradientAtTrustRegionCenter.setEntry(i, gradientAtTrustRegionCenter.getEntry(i) + modelSecondDerivativesValues.getEntry(ih) * trialStepPoint.getEntry(j));
                    ih++;
                }

            }

            for(int k = 0; k < npt; k++)
            {
                double temp = 0.0D;
                for(int j = 0; j < n; j++)
                    temp += interpolationPoints.getEntry(k, j) * trialStepPoint.getEntry(j);

                temp *= modelSecondDerivativesParameters.getEntry(k);
                for(int i = 0; i < n; i++)
                    gradientAtTrustRegionCenter.setEntry(i, gradientAtTrustRegionCenter.getEntry(i) + temp * interpolationPoints.getEntry(k, i));

            }

        }
        if(ntrits > 0)
        {
            for(int k = 0; k < npt; k++)
            {
                lagrangeValuesAtNewPoint.setEntry(k, fAtInterpolationPoints.getEntry(k) - fAtInterpolationPoints.getEntry(trustRegionCenterInterpolationPointIndex));
                work3.setEntry(k, 0.0D);
            }

            for(int j = 0; j < nptm; j++)
            {
                double sum = 0.0D;
                for(int k = 0; k < npt; k++)
                    sum += zMatrix.getEntry(k, j) * lagrangeValuesAtNewPoint.getEntry(k);

                for(int k = 0; k < npt; k++)
                    work3.setEntry(k, work3.getEntry(k) + sum * zMatrix.getEntry(k, j));

            }

            for(int k = 0; k < npt; k++)
            {
                double sum = 0.0D;
                for(int j = 0; j < n; j++)
                    sum += interpolationPoints.getEntry(k, j) * trustRegionCenterOffset.getEntry(j);

                work2.setEntry(k, work3.getEntry(k));
                work3.setEntry(k, sum * work3.getEntry(k));
            }

            double gqsq = 0.0D;
            double gisq = 0.0D;
            for(int i = 0; i < n; i++)
            {
                double sum = 0.0D;
                for(int k = 0; k < npt; k++)
                    sum += bMatrix.getEntry(k, i) * lagrangeValuesAtNewPoint.getEntry(k) + interpolationPoints.getEntry(k, i) * work3.getEntry(k);

                if(trustRegionCenterOffset.getEntry(i) == lowerDifference.getEntry(i))
                {
                    double d1 = FastMath.min(0.0D, gradientAtTrustRegionCenter.getEntry(i));
                    gqsq += d1 * d1;
                    double d2 = FastMath.min(0.0D, sum);
                    gisq += d2 * d2;
                } else
                if(trustRegionCenterOffset.getEntry(i) == upperDifference.getEntry(i))
                {
                    double d1 = FastMath.max(0.0D, gradientAtTrustRegionCenter.getEntry(i));
                    gqsq += d1 * d1;
                    double d2 = FastMath.max(0.0D, sum);
                    gisq += d2 * d2;
                } else
                {
                    double d1 = gradientAtTrustRegionCenter.getEntry(i);
                    gqsq += d1 * d1;
                    gisq += sum * sum;
                }
                lagrangeValuesAtNewPoint.setEntry(npt + i, sum);
            }

            itest++;
            if(gqsq < 10D * gisq)
                itest = 0;
            if(itest >= 3)
            {
                int i = 0;
                for(int max = FastMath.max(npt, nh); i < max; i++)
                {
                    if(i < n)
                        gradientAtTrustRegionCenter.setEntry(i, lagrangeValuesAtNewPoint.getEntry(npt + i));
                    if(i < npt)
                        modelSecondDerivativesParameters.setEntry(i, work2.getEntry(i));
                    if(i < nh)
                        modelSecondDerivativesValues.setEntry(i, 0.0D);
                    itest = 0;
                }

            }
        }
        if(ntrits != 0) goto _L20; else goto _L19
_L19:
        state = 60;
          goto _L13
_L20:
        if(f > fopt + 0.10000000000000001D * vquad) goto _L22; else goto _L21
_L21:
        state = 60;
          goto _L13
_L22:
        double d1 = 2D * delta;
        double d2 = 10D * rho;
        distsq = FastMath.max(d1 * d1, d2 * d2);
_L8:
        printState(650);
        knew = -1;
        for(int k = 0; k < npt; k++)
        {
            double sum = 0.0D;
            for(int j = 0; j < n; j++)
            {
                double d1 = interpolationPoints.getEntry(k, j) - trustRegionCenterOffset.getEntry(j);
                sum += d1 * d1;
            }

            if(sum > distsq)
            {
                knew = k;
                distsq = sum;
            }
        }

        if(knew < 0) goto _L24; else goto _L23
_L23:
        double dist = FastMath.sqrt(distsq);
        if(ntrits == -1)
        {
            delta = FastMath.min(0.10000000000000001D * delta, 0.5D * dist);
            if(delta <= rho * 1.5D)
                delta = rho;
        }
        ntrits = 0;
        double d1 = FastMath.min(0.10000000000000001D * dist, delta);
        adelt = FastMath.max(d1, rho);
        dsq = adelt * adelt;
        state = 90;
          goto _L13
_L24:
        if(ntrits != -1) goto _L26; else goto _L25
_L25:
        state = 680;
          goto _L13
_L26:
        if(ratio <= 0.0D) goto _L28; else goto _L27
_L27:
        state = 60;
          goto _L13
_L28:
        if(FastMath.max(delta, dnorm) <= rho) goto _L9; else goto _L29
_L29:
        state = 60;
          goto _L13
_L9:
        printState(680);
        if(rho <= stoppingTrustRegionRadius) goto _L31; else goto _L30
_L30:
        delta = 0.5D * rho;
        ratio = rho / stoppingTrustRegionRadius;
        if(ratio <= 16D)
            rho = stoppingTrustRegionRadius;
        else
        if(ratio <= 250D)
            rho = FastMath.sqrt(ratio) * stoppingTrustRegionRadius;
        else
            rho *= 0.10000000000000001D;
        delta = FastMath.max(delta, rho);
        ntrits = 0;
        nfsav = getEvaluations();
        state = 60;
          goto _L13
_L31:
        if(ntrits != -1) goto _L10; else goto _L32
_L32:
        state = 360;
          goto _L13
_L10:
        printState(720);
        if(fAtInterpolationPoints.getEntry(trustRegionCenterInterpolationPointIndex) <= fsave)
        {
            for(int i = 0; i < n; i++)
            {
                double d3 = lowerBound[i];
                double d4 = originShift.getEntry(i) + trustRegionCenterOffset.getEntry(i);
                double d1 = FastMath.max(d3, d4);
                double d2 = upperBound[i];
                currentBest.setEntry(i, FastMath.min(d1, d2));
                if(trustRegionCenterOffset.getEntry(i) == lowerDifference.getEntry(i))
                    currentBest.setEntry(i, lowerBound[i]);
                if(trustRegionCenterOffset.getEntry(i) == upperDifference.getEntry(i))
                    currentBest.setEntry(i, upperBound[i]);
            }

            f = fAtInterpolationPoints.getEntry(trustRegionCenterInterpolationPointIndex);
        }
        return f;
_L1:
        throw new MathIllegalStateException(LocalizedFormats.SIMPLE_MESSAGE, new Object[] {
            "bobyqb"
        });
    }

    private double[] altmov(int knew, double adelt)
    {
        printMethod();
        int n = currentBest.getDimension();
        int npt = numberOfInterpolationPoints;
        ArrayRealVector glag = new ArrayRealVector(n);
        ArrayRealVector hcol = new ArrayRealVector(npt);
        ArrayRealVector work1 = new ArrayRealVector(n);
        ArrayRealVector work2 = new ArrayRealVector(n);
        for(int k = 0; k < npt; k++)
            hcol.setEntry(k, 0.0D);

        int j = 0;
        for(int max = npt - n - 1; j < max; j++)
        {
            double tmp = zMatrix.getEntry(knew, j);
            for(int k = 0; k < npt; k++)
                hcol.setEntry(k, hcol.getEntry(k) + tmp * zMatrix.getEntry(k, j));

        }

        double alpha = hcol.getEntry(knew);
        double ha = 0.5D * alpha;
        for(int i = 0; i < n; i++)
            glag.setEntry(i, bMatrix.getEntry(knew, i));

        for(int k = 0; k < npt; k++)
        {
            double tmp = 0.0D;
            for(int j = 0; j < n; j++)
                tmp += interpolationPoints.getEntry(k, j) * trustRegionCenterOffset.getEntry(j);

            tmp *= hcol.getEntry(k);
            for(int i = 0; i < n; i++)
                glag.setEntry(i, glag.getEntry(i) + tmp * interpolationPoints.getEntry(k, i));

        }

        double presav = 0.0D;
        double step = (0.0D / 0.0D);
        int ksav = 0;
        int ibdsav = 0;
        double stpsav = 0.0D;
        for(int k = 0; k < npt; k++)
        {
            if(k == trustRegionCenterInterpolationPointIndex)
                continue;
            double dderiv = 0.0D;
            double distsq = 0.0D;
            for(int i = 0; i < n; i++)
            {
                double tmp = interpolationPoints.getEntry(k, i) - trustRegionCenterOffset.getEntry(i);
                dderiv += glag.getEntry(i) * tmp;
                distsq += tmp * tmp;
            }

            double subd = adelt / FastMath.sqrt(distsq);
            double slbd = -subd;
            int ilbd = 0;
            int iubd = 0;
            double sumin = FastMath.min(1.0D, subd);
            for(int i = 0; i < n; i++)
            {
                double tmp = interpolationPoints.getEntry(k, i) - trustRegionCenterOffset.getEntry(i);
                if(tmp > 0.0D)
                {
                    if(slbd * tmp < lowerDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i))
                    {
                        slbd = (lowerDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i)) / tmp;
                        ilbd = -i - 1;
                    }
                    if(subd * tmp > upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i))
                    {
                        subd = FastMath.max(sumin, (upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i)) / tmp);
                        iubd = i + 1;
                    }
                    continue;
                }
                if(tmp >= 0.0D)
                    continue;
                if(slbd * tmp > upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i))
                {
                    slbd = (upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i)) / tmp;
                    ilbd = i + 1;
                }
                if(subd * tmp < lowerDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i))
                {
                    subd = FastMath.max(sumin, (lowerDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i)) / tmp);
                    iubd = -i - 1;
                }
            }

            step = slbd;
            int isbd = ilbd;
            double vlag = (0.0D / 0.0D);
            double tmp;
            if(k == knew)
            {
                double diff = dderiv - 1.0D;
                vlag = slbd * (dderiv - slbd * diff);
                double d1 = subd * (dderiv - subd * diff);
                if(FastMath.abs(d1) > FastMath.abs(vlag))
                {
                    step = subd;
                    vlag = d1;
                    isbd = iubd;
                }
                double d2 = 0.5D * dderiv;
                double d3 = d2 - diff * slbd;
                double d4 = d2 - diff * subd;
                if(d3 * d4 < 0.0D)
                {
                    double d5 = (d2 * d2) / diff;
                    if(FastMath.abs(d5) > FastMath.abs(vlag))
                    {
                        step = d2 / diff;
                        vlag = d5;
                        isbd = 0;
                    }
                }
            } else
            {
                vlag = slbd * (1.0D - slbd);
                tmp = subd * (1.0D - subd);
                if(FastMath.abs(tmp) > FastMath.abs(vlag))
                {
                    step = subd;
                    vlag = tmp;
                    isbd = iubd;
                }
                if(subd > 0.5D && FastMath.abs(vlag) < 0.25D)
                {
                    step = 0.5D;
                    vlag = 0.25D;
                    isbd = 0;
                }
                vlag *= dderiv;
            }
            tmp = step * (1.0D - step) * distsq;
            double predsq = vlag * vlag * (vlag * vlag + ha * tmp * tmp);
            if(predsq > presav)
            {
                presav = predsq;
                ksav = k;
                stpsav = step;
                ibdsav = isbd;
            }
        }

        for(int i = 0; i < n; i++)
        {
            double tmp = trustRegionCenterOffset.getEntry(i) + stpsav * (interpolationPoints.getEntry(ksav, i) - trustRegionCenterOffset.getEntry(i));
            newPoint.setEntry(i, FastMath.max(lowerDifference.getEntry(i), FastMath.min(upperDifference.getEntry(i), tmp)));
        }

        if(ibdsav < 0)
            newPoint.setEntry(-ibdsav - 1, lowerDifference.getEntry(-ibdsav - 1));
        if(ibdsav > 0)
            newPoint.setEntry(ibdsav - 1, upperDifference.getEntry(ibdsav - 1));
        double bigstp = adelt + adelt;
        int iflag = 0;
        double cauchy = (0.0D / 0.0D);
        double csave = 0.0D;
        do
        {
            double wfixsq = 0.0D;
            double ggfree = 0.0D;
            for(int i = 0; i < n; i++)
            {
                double glagValue = glag.getEntry(i);
                work1.setEntry(i, 0.0D);
                if(FastMath.min(trustRegionCenterOffset.getEntry(i) - lowerDifference.getEntry(i), glagValue) > 0.0D || FastMath.max(trustRegionCenterOffset.getEntry(i) - upperDifference.getEntry(i), glagValue) < 0.0D)
                {
                    work1.setEntry(i, bigstp);
                    ggfree += glagValue * glagValue;
                }
            }

            if(ggfree == 0.0D)
                return (new double[] {
                    alpha, 0.0D
                });
            double tmp1 = adelt * adelt - wfixsq;
            if(tmp1 > 0.0D)
            {
                step = FastMath.sqrt(tmp1 / ggfree);
                ggfree = 0.0D;
                for(int i = 0; i < n; i++)
                {
                    if(work1.getEntry(i) != bigstp)
                        continue;
                    double tmp2 = trustRegionCenterOffset.getEntry(i) - step * glag.getEntry(i);
                    if(tmp2 <= lowerDifference.getEntry(i))
                    {
                        work1.setEntry(i, lowerDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i));
                        double d1 = work1.getEntry(i);
                        wfixsq += d1 * d1;
                        continue;
                    }
                    if(tmp2 >= upperDifference.getEntry(i))
                    {
                        work1.setEntry(i, upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i));
                        double d1 = work1.getEntry(i);
                        wfixsq += d1 * d1;
                    } else
                    {
                        double d1 = glag.getEntry(i);
                        ggfree += d1 * d1;
                    }
                }

            }
            double gw = 0.0D;
            for(int i = 0; i < n; i++)
            {
                double glagValue = glag.getEntry(i);
                if(work1.getEntry(i) == bigstp)
                {
                    work1.setEntry(i, -step * glagValue);
                    double min = FastMath.min(upperDifference.getEntry(i), trustRegionCenterOffset.getEntry(i) + work1.getEntry(i));
                    alternativeNewPoint.setEntry(i, FastMath.max(lowerDifference.getEntry(i), min));
                } else
                if(work1.getEntry(i) == 0.0D)
                    alternativeNewPoint.setEntry(i, trustRegionCenterOffset.getEntry(i));
                else
                if(glagValue > 0.0D)
                    alternativeNewPoint.setEntry(i, lowerDifference.getEntry(i));
                else
                    alternativeNewPoint.setEntry(i, upperDifference.getEntry(i));
                gw += glagValue * work1.getEntry(i);
            }

            double curv = 0.0D;
            for(int k = 0; k < npt; k++)
            {
                double tmp = 0.0D;
                for(int j = 0; j < n; j++)
                    tmp += interpolationPoints.getEntry(k, j) * work1.getEntry(j);

                curv += hcol.getEntry(k) * tmp * tmp;
            }

            if(iflag == 1)
                curv = -curv;
            if(curv > -gw && curv < -gw * (1.0D + FastMath.sqrt(2D)))
            {
                double scale = -gw / curv;
                for(int i = 0; i < n; i++)
                {
                    double tmp = trustRegionCenterOffset.getEntry(i) + scale * work1.getEntry(i);
                    alternativeNewPoint.setEntry(i, FastMath.max(lowerDifference.getEntry(i), FastMath.min(upperDifference.getEntry(i), tmp)));
                }

                double d1 = 0.5D * gw * scale;
                cauchy = d1 * d1;
            } else
            {
                double d1 = gw + 0.5D * curv;
                cauchy = d1 * d1;
            }
            if(iflag != 0)
                break;
            for(int i = 0; i < n; i++)
            {
                glag.setEntry(i, -glag.getEntry(i));
                work2.setEntry(i, alternativeNewPoint.getEntry(i));
            }

            csave = cauchy;
            iflag = 1;
        } while(true);
        if(csave > cauchy)
        {
            for(int i = 0; i < n; i++)
                alternativeNewPoint.setEntry(i, work2.getEntry(i));

            cauchy = csave;
        }
        return (new double[] {
            alpha, cauchy
        });
    }

    private void prelim(double lowerBound[], double upperBound[])
    {
        printMethod();
        int n = currentBest.getDimension();
        int npt = numberOfInterpolationPoints;
        int ndim = bMatrix.getRowDimension();
        double rhosq = initialTrustRegionRadius * initialTrustRegionRadius;
        double recip = 1.0D / rhosq;
        int np = n + 1;
        for(int j = 0; j < n; j++)
        {
            originShift.setEntry(j, currentBest.getEntry(j));
            for(int k = 0; k < npt; k++)
                interpolationPoints.setEntry(k, j, 0.0D);

            for(int i = 0; i < ndim; i++)
                bMatrix.setEntry(i, j, 0.0D);

        }

        int i = 0;
        for(int max = (n * np) / 2; i < max; i++)
            modelSecondDerivativesValues.setEntry(i, 0.0D);

        for(int k = 0; k < npt; k++)
        {
            modelSecondDerivativesParameters.setEntry(k, 0.0D);
            int j = 0;
            for(int max = npt - np; j < max; j++)
                zMatrix.setEntry(k, j, 0.0D);

        }

        int ipt = 0;
        int jpt = 0;
        double fbeg = (0.0D / 0.0D);
        do
        {
            int nfm = getEvaluations();
            int nfx = nfm - n;
            int nfmm = nfm - 1;
            int nfxm = nfx - 1;
            double stepa = 0.0D;
            double stepb = 0.0D;
            if(nfm <= 2 * n)
            {
                if(nfm >= 1 && nfm <= n)
                {
                    stepa = initialTrustRegionRadius;
                    if(upperDifference.getEntry(nfmm) == 0.0D)
                        stepa = -stepa;
                    interpolationPoints.setEntry(nfm, nfmm, stepa);
                } else
                if(nfm > n)
                {
                    stepa = interpolationPoints.getEntry(nfx, nfxm);
                    stepb = -initialTrustRegionRadius;
                    if(lowerDifference.getEntry(nfxm) == 0.0D)
                        stepb = FastMath.min(2D * initialTrustRegionRadius, upperDifference.getEntry(nfxm));
                    if(upperDifference.getEntry(nfxm) == 0.0D)
                        stepb = FastMath.max(-2D * initialTrustRegionRadius, lowerDifference.getEntry(nfxm));
                    interpolationPoints.setEntry(nfm, nfxm, stepb);
                }
            } else
            {
                int tmp1 = (nfm - np) / n;
                jpt = nfm - tmp1 * n - n;
                ipt = jpt + tmp1;
                if(ipt > n)
                {
                    int tmp2 = jpt;
                    jpt = ipt - n;
                    ipt = tmp2;
                }
                int iptMinus1 = ipt - 1;
                int jptMinus1 = jpt - 1;
                interpolationPoints.setEntry(nfm, iptMinus1, interpolationPoints.getEntry(ipt, iptMinus1));
                interpolationPoints.setEntry(nfm, jptMinus1, interpolationPoints.getEntry(jpt, jptMinus1));
            }
            for(int j = 0; j < n; j++)
            {
                currentBest.setEntry(j, FastMath.min(FastMath.max(lowerBound[j], originShift.getEntry(j) + interpolationPoints.getEntry(nfm, j)), upperBound[j]));
                if(interpolationPoints.getEntry(nfm, j) == lowerDifference.getEntry(j))
                    currentBest.setEntry(j, lowerBound[j]);
                if(interpolationPoints.getEntry(nfm, j) == upperDifference.getEntry(j))
                    currentBest.setEntry(j, upperBound[j]);
            }

            double objectiveValue = computeObjectiveValue(currentBest.toArray());
            double f = isMinimize ? objectiveValue : -objectiveValue;
            int numEval = getEvaluations();
            fAtInterpolationPoints.setEntry(nfm, f);
            if(numEval == 1)
            {
                fbeg = f;
                trustRegionCenterInterpolationPointIndex = 0;
            } else
            if(f < fAtInterpolationPoints.getEntry(trustRegionCenterInterpolationPointIndex))
                trustRegionCenterInterpolationPointIndex = nfm;
            if(numEval <= 2 * n + 1)
            {
                if(numEval >= 2 && numEval <= n + 1)
                {
                    gradientAtTrustRegionCenter.setEntry(nfmm, (f - fbeg) / stepa);
                    if(npt < numEval + n)
                    {
                        double oneOverStepA = 1.0D / stepa;
                        bMatrix.setEntry(0, nfmm, -oneOverStepA);
                        bMatrix.setEntry(nfm, nfmm, oneOverStepA);
                        bMatrix.setEntry(npt + nfmm, nfmm, -0.5D * rhosq);
                    }
                } else
                if(numEval >= n + 2)
                {
                    int ih = (nfx * (nfx + 1)) / 2 - 1;
                    double tmp = (f - fbeg) / stepb;
                    double diff = stepb - stepa;
                    modelSecondDerivativesValues.setEntry(ih, (2D * (tmp - gradientAtTrustRegionCenter.getEntry(nfxm))) / diff);
                    gradientAtTrustRegionCenter.setEntry(nfxm, (gradientAtTrustRegionCenter.getEntry(nfxm) * stepb - tmp * stepa) / diff);
                    if(stepa * stepb < 0.0D && f < fAtInterpolationPoints.getEntry(nfm - n))
                    {
                        fAtInterpolationPoints.setEntry(nfm, fAtInterpolationPoints.getEntry(nfm - n));
                        fAtInterpolationPoints.setEntry(nfm - n, f);
                        if(trustRegionCenterInterpolationPointIndex == nfm)
                            trustRegionCenterInterpolationPointIndex = nfm - n;
                        interpolationPoints.setEntry(nfm - n, nfxm, stepb);
                        interpolationPoints.setEntry(nfm, nfxm, stepa);
                    }
                    bMatrix.setEntry(0, nfxm, -(stepa + stepb) / (stepa * stepb));
                    bMatrix.setEntry(nfm, nfxm, -0.5D / interpolationPoints.getEntry(nfm - n, nfxm));
                    bMatrix.setEntry(nfm - n, nfxm, -bMatrix.getEntry(0, nfxm) - bMatrix.getEntry(nfm, nfxm));
                    zMatrix.setEntry(0, nfxm, FastMath.sqrt(2D) / (stepa * stepb));
                    zMatrix.setEntry(nfm, nfxm, FastMath.sqrt(0.5D) / rhosq);
                    zMatrix.setEntry(nfm - n, nfxm, -zMatrix.getEntry(0, nfxm) - zMatrix.getEntry(nfm, nfxm));
                }
            } else
            {
                zMatrix.setEntry(0, nfxm, recip);
                zMatrix.setEntry(nfm, nfxm, recip);
                zMatrix.setEntry(ipt, nfxm, -recip);
                zMatrix.setEntry(jpt, nfxm, -recip);
                int ih = ((ipt * (ipt - 1)) / 2 + jpt) - 1;
                double tmp = interpolationPoints.getEntry(nfm, ipt - 1) * interpolationPoints.getEntry(nfm, jpt - 1);
                modelSecondDerivativesValues.setEntry(ih, ((fbeg - fAtInterpolationPoints.getEntry(ipt) - fAtInterpolationPoints.getEntry(jpt)) + f) / tmp);
            }
        } while(getEvaluations() < npt);
    }

    private double[] trsbox(double delta, ArrayRealVector gnew, ArrayRealVector xbdi, ArrayRealVector s, ArrayRealVector hs, ArrayRealVector hred)
    {
        int n;
        int npt;
        double crvmin;
        double beta;
        int iact;
        int nact;
        double angt;
        double qred;
        double xsav;
        double angbd;
        double dredg;
        double sredg;
        int iterc;
        double resid;
        double delsq;
        double ggsav;
        double redmax;
        double dredsq;
        double gredsq;
        int itcsav;
        double rdprev;
        double rdnext;
        double stplen;
        double stepsq;
        int itermax;
        int state;
        printMethod();
        n = currentBest.getDimension();
        npt = numberOfInterpolationPoints;
        double dsq = (0.0D / 0.0D);
        crvmin = (0.0D / 0.0D);
        beta = 0.0D;
        iact = -1;
        nact = 0;
        angt = 0.0D;
        double temp = 0.0D;
        xsav = 0.0D;
        double xsum = 0.0D;
        angbd = 0.0D;
        dredg = 0.0D;
        sredg = 0.0D;
        resid = 0.0D;
        delsq = 0.0D;
        ggsav = 0.0D;
        double tempa = 0.0D;
        double tempb = 0.0D;
        redmax = 0.0D;
        dredsq = 0.0D;
        double redsav = 0.0D;
        gredsq = 0.0D;
        double rednew = 0.0D;
        itcsav = 0;
        rdprev = 0.0D;
        rdnext = 0.0D;
        stplen = 0.0D;
        stepsq = 0.0D;
        itermax = 0;
        iterc = 0;
        nact = 0;
        for(int i = 0; i < n; i++)
        {
            xbdi.setEntry(i, 0.0D);
            if(trustRegionCenterOffset.getEntry(i) <= lowerDifference.getEntry(i))
            {
                if(gradientAtTrustRegionCenter.getEntry(i) >= 0.0D)
                    xbdi.setEntry(i, -1D);
            } else
            if(trustRegionCenterOffset.getEntry(i) >= upperDifference.getEntry(i) && gradientAtTrustRegionCenter.getEntry(i) <= 0.0D)
                xbdi.setEntry(i, 1.0D);
            if(xbdi.getEntry(i) != 0.0D)
                nact++;
            trialStepPoint.setEntry(i, 0.0D);
            gnew.setEntry(i, gradientAtTrustRegionCenter.getEntry(i));
        }

        delsq = delta * delta;
        qred = 0.0D;
        crvmin = -1D;
        state = 20;
_L11:
        state;
        JVM INSTR lookupswitch 9: default 2970
    //                   20: 372
    //                   30: 380
    //                   50: 564
    //                   90: 1210
    //                   100: 1218
    //                   120: 1376
    //                   150: 1850
    //                   190: 2477
    //                   210: 2683;
           goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L8 _L9 _L10
_L2:
        printState(20);
        beta = 0.0D;
_L3:
        printState(30);
        stepsq = 0.0D;
        for(int i = 0; i < n; i++)
        {
            if(xbdi.getEntry(i) != 0.0D)
                s.setEntry(i, 0.0D);
            else
            if(beta == 0.0D)
                s.setEntry(i, -gnew.getEntry(i));
            else
                s.setEntry(i, beta * s.getEntry(i) - gnew.getEntry(i));
            double d1 = s.getEntry(i);
            stepsq += d1 * d1;
        }

        if(stepsq == 0.0D)
        {
            state = 190;
        } else
        {
            if(beta == 0.0D)
            {
                gredsq = stepsq;
                itermax = (iterc + n) - nact;
            }
            if(gredsq * delsq <= qred * 0.0001D * qred)
                state = 190;
            else
                state = 210;
        }
          goto _L11
_L4:
        double ds;
        double shs;
        printState(50);
        resid = delsq;
        ds = 0.0D;
        shs = 0.0D;
        for(int i = 0; i < n; i++)
            if(xbdi.getEntry(i) == 0.0D)
            {
                double d1 = trialStepPoint.getEntry(i);
                resid -= d1 * d1;
                ds += s.getEntry(i) * trialStepPoint.getEntry(i);
                shs += s.getEntry(i) * hs.getEntry(i);
            }

        if(resid > 0.0D) goto _L13; else goto _L12
_L12:
        state = 90;
          goto _L11
_L13:
        double sdec;
        double blen;
        double temp = FastMath.sqrt(stepsq * resid + ds * ds);
        if(ds < 0.0D)
            blen = (temp - ds) / stepsq;
        else
            blen = resid / (temp + ds);
        stplen = blen;
        if(shs > 0.0D)
            stplen = FastMath.min(blen, gredsq / shs);
        iact = -1;
        for(int i = 0; i < n; i++)
        {
            if(s.getEntry(i) == 0.0D)
                continue;
            double xsum = trustRegionCenterOffset.getEntry(i) + trialStepPoint.getEntry(i);
            if(s.getEntry(i) > 0.0D)
                temp = (upperDifference.getEntry(i) - xsum) / s.getEntry(i);
            else
                temp = (lowerDifference.getEntry(i) - xsum) / s.getEntry(i);
            if(temp < stplen)
            {
                stplen = temp;
                iact = i;
            }
        }

        sdec = 0.0D;
        if(stplen > 0.0D)
        {
            iterc++;
            temp = shs / stepsq;
            if(iact == -1 && temp > 0.0D)
            {
                crvmin = FastMath.min(crvmin, temp);
                if(crvmin == -1D)
                    crvmin = temp;
            }
            ggsav = gredsq;
            gredsq = 0.0D;
            for(int i = 0; i < n; i++)
            {
                gnew.setEntry(i, gnew.getEntry(i) + stplen * hs.getEntry(i));
                if(xbdi.getEntry(i) == 0.0D)
                {
                    double d1 = gnew.getEntry(i);
                    gredsq += d1 * d1;
                }
                trialStepPoint.setEntry(i, trialStepPoint.getEntry(i) + stplen * s.getEntry(i));
            }

            double d1 = stplen * (ggsav - 0.5D * stplen * shs);
            sdec = FastMath.max(d1, 0.0D);
            qred += sdec;
        }
        if(iact < 0) goto _L15; else goto _L14
_L14:
        nact++;
        xbdi.setEntry(iact, 1.0D);
        if(s.getEntry(iact) < 0.0D)
            xbdi.setEntry(iact, -1D);
        double d1 = trialStepPoint.getEntry(iact);
        delsq -= d1 * d1;
        if(delsq <= 0.0D)
            state = 190;
        else
            state = 20;
          goto _L11
_L15:
        if(stplen >= blen) goto _L5; else goto _L16
_L16:
        if(iterc == itermax)
            state = 190;
        else
        if(sdec <= qred * 0.01D)
        {
            state = 190;
        } else
        {
            beta = gredsq / ggsav;
            state = 30;
        }
          goto _L11
_L5:
        printState(90);
        crvmin = 0.0D;
_L6:
        printState(100);
        if(nact >= n - 1)
        {
            state = 190;
        } else
        {
            dredsq = 0.0D;
            dredg = 0.0D;
            gredsq = 0.0D;
            for(int i = 0; i < n; i++)
                if(xbdi.getEntry(i) == 0.0D)
                {
                    double d1 = trialStepPoint.getEntry(i);
                    dredsq += d1 * d1;
                    dredg += trialStepPoint.getEntry(i) * gnew.getEntry(i);
                    d1 = gnew.getEntry(i);
                    gredsq += d1 * d1;
                    s.setEntry(i, trialStepPoint.getEntry(i));
                } else
                {
                    s.setEntry(i, 0.0D);
                }

            itcsav = iterc;
            state = 210;
        }
          goto _L11
_L7:
        printState(120);
        iterc++;
        double temp = gredsq * dredsq - dredg * dredg;
        if(temp <= qred * 0.0001D * qred)
        {
            state = 190;
        } else
        {
            temp = FastMath.sqrt(temp);
            for(int i = 0; i < n; i++)
                if(xbdi.getEntry(i) == 0.0D)
                    s.setEntry(i, (dredg * trialStepPoint.getEntry(i) - dredsq * gnew.getEntry(i)) / temp);
                else
                    s.setEntry(i, 0.0D);

            sredg = -temp;
            angbd = 1.0D;
            iact = -1;
            for(int i = 0; i < n; i++)
            {
                if(xbdi.getEntry(i) != 0.0D)
                    continue;
                double tempa = (trustRegionCenterOffset.getEntry(i) + trialStepPoint.getEntry(i)) - lowerDifference.getEntry(i);
                double tempb = upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i) - trialStepPoint.getEntry(i);
                if(tempa <= 0.0D)
                {
                    nact++;
                    xbdi.setEntry(i, -1D);
                    state = 100;
                    break;
                }
                if(tempb <= 0.0D)
                {
                    nact++;
                    xbdi.setEntry(i, 1.0D);
                    state = 100;
                    break;
                }
                double d1 = trialStepPoint.getEntry(i);
                double d2 = s.getEntry(i);
                double ssq = d1 * d1 + d2 * d2;
                d1 = trustRegionCenterOffset.getEntry(i) - lowerDifference.getEntry(i);
                temp = ssq - d1 * d1;
                if(temp > 0.0D)
                {
                    temp = FastMath.sqrt(temp) - s.getEntry(i);
                    if(angbd * temp > tempa)
                    {
                        angbd = tempa / temp;
                        iact = i;
                        xsav = -1D;
                    }
                }
                d1 = upperDifference.getEntry(i) - trustRegionCenterOffset.getEntry(i);
                temp = ssq - d1 * d1;
                if(temp <= 0.0D)
                    continue;
                temp = FastMath.sqrt(temp) + s.getEntry(i);
                if(angbd * temp > tempb)
                {
                    angbd = tempb / temp;
                    iact = i;
                    xsav = 1.0D;
                }
            }

            state = 210;
        }
          goto _L11
_L8:
        int iu;
        double dhd;
        double dhs;
        double sth;
        int isav;
        printState(150);
        shs = 0.0D;
        dhs = 0.0D;
        dhd = 0.0D;
        for(int i = 0; i < n; i++)
            if(xbdi.getEntry(i) == 0.0D)
            {
                shs += s.getEntry(i) * hs.getEntry(i);
                dhs += trialStepPoint.getEntry(i) * hs.getEntry(i);
                dhd += trialStepPoint.getEntry(i) * hred.getEntry(i);
            }

        redmax = 0.0D;
        isav = -1;
        double redsav = 0.0D;
        iu = (int)(angbd * 17D + 3.1000000000000001D);
        for(int i = 0; i < iu; i++)
        {
            angt = (angbd * (double)i) / (double)iu;
            sth = (angt + angt) / (1.0D + angt * angt);
            double temp = shs + angt * (angt * dhd - dhs - dhs);
            double rednew = sth * (angt * dredg - sredg - 0.5D * sth * temp);
            if(rednew > redmax)
            {
                redmax = rednew;
                isav = i;
                rdprev = redsav;
            } else
            if(i == isav + 1)
                rdnext = rednew;
            redsav = rednew;
        }

        if(isav >= 0) goto _L18; else goto _L17
_L17:
        state = 190;
          goto _L11
_L18:
        double cth;
        double temp;
        if(isav < iu)
        {
            temp = (rdnext - rdprev) / ((redmax + redmax) - rdprev - rdnext);
            angt = (angbd * ((double)isav + 0.5D * temp)) / (double)iu;
        }
        cth = (1.0D - angt * angt) / (1.0D + angt * angt);
        sth = (angt + angt) / (1.0D + angt * angt);
        temp = shs + angt * (angt * dhd - dhs - dhs);
        sdec = sth * (angt * dredg - sredg - 0.5D * sth * temp);
        if(sdec > 0.0D) goto _L20; else goto _L19
_L19:
        state = 190;
          goto _L11
_L20:
        dredg = 0.0D;
        gredsq = 0.0D;
        for(int i = 0; i < n; i++)
        {
            gnew.setEntry(i, gnew.getEntry(i) + (cth - 1.0D) * hred.getEntry(i) + sth * hs.getEntry(i));
            if(xbdi.getEntry(i) == 0.0D)
            {
                trialStepPoint.setEntry(i, cth * trialStepPoint.getEntry(i) + sth * s.getEntry(i));
                dredg += trialStepPoint.getEntry(i) * gnew.getEntry(i);
                double d1 = gnew.getEntry(i);
                gredsq += d1 * d1;
            }
            hred.setEntry(i, cth * hred.getEntry(i) + sth * hs.getEntry(i));
        }

        qred += sdec;
        if(iact < 0 || isav != iu) goto _L22; else goto _L21
_L21:
        nact++;
        xbdi.setEntry(iact, xsav);
        state = 100;
          goto _L11
_L22:
        if(sdec <= qred * 0.01D) goto _L9; else goto _L23
_L23:
        state = 120;
          goto _L11
_L9:
        printState(190);
        double dsq = 0.0D;
        for(int i = 0; i < n; i++)
        {
            double min = FastMath.min(trustRegionCenterOffset.getEntry(i) + trialStepPoint.getEntry(i), upperDifference.getEntry(i));
            newPoint.setEntry(i, FastMath.max(min, lowerDifference.getEntry(i)));
            if(xbdi.getEntry(i) == -1D)
                newPoint.setEntry(i, lowerDifference.getEntry(i));
            if(xbdi.getEntry(i) == 1.0D)
                newPoint.setEntry(i, upperDifference.getEntry(i));
            trialStepPoint.setEntry(i, newPoint.getEntry(i) - trustRegionCenterOffset.getEntry(i));
            double d1 = trialStepPoint.getEntry(i);
            dsq += d1 * d1;
        }

        return (new double[] {
            dsq, crvmin
        });
_L10:
        printState(210);
        int ih = 0;
        for(int j = 0; j < n; j++)
        {
            hs.setEntry(j, 0.0D);
            for(int i = 0; i <= j; i++)
            {
                if(i < j)
                    hs.setEntry(j, hs.getEntry(j) + modelSecondDerivativesValues.getEntry(ih) * s.getEntry(i));
                hs.setEntry(i, hs.getEntry(i) + modelSecondDerivativesValues.getEntry(ih) * s.getEntry(j));
                ih++;
            }

        }

        RealVector tmp = interpolationPoints.operate(s).ebeMultiply(modelSecondDerivativesParameters);
        for(int k = 0; k < npt; k++)
        {
            if(modelSecondDerivativesParameters.getEntry(k) == 0.0D)
                continue;
            for(int i = 0; i < n; i++)
                hs.setEntry(i, hs.getEntry(i) + tmp.getEntry(k) * interpolationPoints.getEntry(k, i));

        }

        if(crvmin != 0.0D)
            state = 50;
        else
        if(iterc > itcsav)
        {
            state = 150;
        } else
        {
            for(int i = 0; i < n; i++)
                hred.setEntry(i, hs.getEntry(i));

            state = 120;
        }
          goto _L11
_L1:
        throw new MathIllegalStateException(LocalizedFormats.SIMPLE_MESSAGE, new Object[] {
            "trsbox"
        });
    }

    private void update(double beta, double denom, int knew)
    {
        printMethod();
        int n = currentBest.getDimension();
        int npt = numberOfInterpolationPoints;
        int nptm = npt - n - 1;
        ArrayRealVector work = new ArrayRealVector(npt + n);
        double ztest = 0.0D;
        for(int k = 0; k < npt; k++)
        {
            for(int j = 0; j < nptm; j++)
                ztest = FastMath.max(ztest, FastMath.abs(zMatrix.getEntry(k, j)));

        }

        ztest *= 9.9999999999999995E-021D;
        for(int j = 1; j < nptm; j++)
        {
            double d1 = zMatrix.getEntry(knew, j);
            if(FastMath.abs(d1) > ztest)
            {
                double d2 = zMatrix.getEntry(knew, 0);
                double d3 = zMatrix.getEntry(knew, j);
                double d4 = FastMath.sqrt(d2 * d2 + d3 * d3);
                double d5 = zMatrix.getEntry(knew, 0) / d4;
                double d6 = zMatrix.getEntry(knew, j) / d4;
                for(int i = 0; i < npt; i++)
                {
                    double d7 = d5 * zMatrix.getEntry(i, 0) + d6 * zMatrix.getEntry(i, j);
                    zMatrix.setEntry(i, j, d5 * zMatrix.getEntry(i, j) - d6 * zMatrix.getEntry(i, 0));
                    zMatrix.setEntry(i, 0, d7);
                }

            }
            zMatrix.setEntry(knew, j, 0.0D);
        }

        for(int i = 0; i < npt; i++)
            work.setEntry(i, zMatrix.getEntry(knew, 0) * zMatrix.getEntry(i, 0));

        double alpha = work.getEntry(knew);
        double tau = lagrangeValuesAtNewPoint.getEntry(knew);
        lagrangeValuesAtNewPoint.setEntry(knew, lagrangeValuesAtNewPoint.getEntry(knew) - 1.0D);
        double sqrtDenom = FastMath.sqrt(denom);
        double d1 = tau / sqrtDenom;
        double d2 = zMatrix.getEntry(knew, 0) / sqrtDenom;
        for(int i = 0; i < npt; i++)
            zMatrix.setEntry(i, 0, d1 * zMatrix.getEntry(i, 0) - d2 * lagrangeValuesAtNewPoint.getEntry(i));

        for(int j = 0; j < n; j++)
        {
            int jp = npt + j;
            work.setEntry(jp, bMatrix.getEntry(knew, j));
            double d3 = (alpha * lagrangeValuesAtNewPoint.getEntry(jp) - tau * work.getEntry(jp)) / denom;
            double d4 = (-beta * work.getEntry(jp) - tau * lagrangeValuesAtNewPoint.getEntry(jp)) / denom;
            for(int i = 0; i <= jp; i++)
            {
                bMatrix.setEntry(i, j, bMatrix.getEntry(i, j) + d3 * lagrangeValuesAtNewPoint.getEntry(i) + d4 * work.getEntry(i));
                if(i >= npt)
                    bMatrix.setEntry(jp, i - npt, bMatrix.getEntry(i, j));
            }

        }

    }

    private void setup(double lowerBound[], double upperBound[])
    {
        printMethod();
        double init[] = getStartPoint();
        int dimension = init.length;
        if(dimension < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(dimension), Integer.valueOf(2), true);
        int nPointsInterval[] = {
            dimension + 2, ((dimension + 2) * (dimension + 1)) / 2
        };
        if(numberOfInterpolationPoints < nPointsInterval[0] || numberOfInterpolationPoints > nPointsInterval[1])
            throw new OutOfRangeException(LocalizedFormats.NUMBER_OF_INTERPOLATION_POINTS, Integer.valueOf(numberOfInterpolationPoints), Integer.valueOf(nPointsInterval[0]), Integer.valueOf(nPointsInterval[1]));
        boundDifference = new double[dimension];
        double requiredMinDiff = 2D * initialTrustRegionRadius;
        double minDiff = (1.0D / 0.0D);
        for(int i = 0; i < dimension; i++)
        {
            boundDifference[i] = upperBound[i] - lowerBound[i];
            minDiff = FastMath.min(minDiff, boundDifference[i]);
        }

        if(minDiff < requiredMinDiff)
            initialTrustRegionRadius = minDiff / 3D;
        bMatrix = new Array2DRowRealMatrix(dimension + numberOfInterpolationPoints, dimension);
        zMatrix = new Array2DRowRealMatrix(numberOfInterpolationPoints, numberOfInterpolationPoints - dimension - 1);
        interpolationPoints = new Array2DRowRealMatrix(numberOfInterpolationPoints, dimension);
        originShift = new ArrayRealVector(dimension);
        fAtInterpolationPoints = new ArrayRealVector(numberOfInterpolationPoints);
        trustRegionCenterOffset = new ArrayRealVector(dimension);
        gradientAtTrustRegionCenter = new ArrayRealVector(dimension);
        lowerDifference = new ArrayRealVector(dimension);
        upperDifference = new ArrayRealVector(dimension);
        modelSecondDerivativesParameters = new ArrayRealVector(numberOfInterpolationPoints);
        newPoint = new ArrayRealVector(dimension);
        alternativeNewPoint = new ArrayRealVector(dimension);
        trialStepPoint = new ArrayRealVector(dimension);
        lagrangeValuesAtNewPoint = new ArrayRealVector(dimension + numberOfInterpolationPoints);
        modelSecondDerivativesValues = new ArrayRealVector((dimension * (dimension + 1)) / 2);
    }

    private static String caller(int n)
    {
        Throwable t = new Throwable();
        StackTraceElement elements[] = t.getStackTrace();
        StackTraceElement e = elements[n];
        return (new StringBuilder()).append(e.getMethodName()).append(" (at line ").append(e.getLineNumber()).append(")").toString();
    }

    private static void printState(int i)
    {
    }

    private static void printMethod()
    {
    }

    public static final int MINIMUM_PROBLEM_DIMENSION = 2;
    public static final double DEFAULT_INITIAL_RADIUS = 10D;
    public static final double DEFAULT_STOPPING_RADIUS = 1E-008D;
    private static final double ZERO = 0D;
    private static final double ONE = 1D;
    private static final double TWO = 2D;
    private static final double TEN = 10D;
    private static final double SIXTEEN = 16D;
    private static final double TWO_HUNDRED_FIFTY = 250D;
    private static final double MINUS_ONE = -1D;
    private static final double HALF = 0.5D;
    private static final double ONE_OVER_FOUR = 0.25D;
    private static final double ONE_OVER_EIGHT = 0.125D;
    private static final double ONE_OVER_TEN = 0.10000000000000001D;
    private static final double ONE_OVER_A_THOUSAND = 0.001D;
    private final int numberOfInterpolationPoints;
    private double initialTrustRegionRadius;
    private final double stoppingTrustRegionRadius;
    private boolean isMinimize;
    private ArrayRealVector currentBest;
    private double boundDifference[];
    private int trustRegionCenterInterpolationPointIndex;
    private Array2DRowRealMatrix bMatrix;
    private Array2DRowRealMatrix zMatrix;
    private Array2DRowRealMatrix interpolationPoints;
    private ArrayRealVector originShift;
    private ArrayRealVector fAtInterpolationPoints;
    private ArrayRealVector trustRegionCenterOffset;
    private ArrayRealVector gradientAtTrustRegionCenter;
    private ArrayRealVector lowerDifference;
    private ArrayRealVector upperDifference;
    private ArrayRealVector modelSecondDerivativesParameters;
    private ArrayRealVector newPoint;
    private ArrayRealVector alternativeNewPoint;
    private ArrayRealVector trialStepPoint;
    private ArrayRealVector lagrangeValuesAtNewPoint;
    private ArrayRealVector modelSecondDerivativesValues;

}
