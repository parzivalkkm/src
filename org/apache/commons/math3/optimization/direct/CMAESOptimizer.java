// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CMAESOptimizer.java

package org.apache.commons.math3.optimization.direct;

import java.util.*;
import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.random.MersenneTwister;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.optimization.direct:
//            BaseAbstractMultivariateSimpleBoundsOptimizer

/**
 * @deprecated Class CMAESOptimizer is deprecated
 */

public class CMAESOptimizer extends BaseAbstractMultivariateSimpleBoundsOptimizer
    implements MultivariateOptimizer
{
    private class FitnessFunction
    {

        public double value(double point[])
        {
            double value;
            if(isRepairMode)
            {
                double repaired[] = repair(point);
                value = computeObjectiveValue(repaired) + penalty(point, repaired);
            } else
            {
                value = computeObjectiveValue(point);
            }
            return isMinimize ? value : -value;
        }

        public boolean isFeasible(double x[])
        {
            double lB[] = getLowerBound();
            double uB[] = getUpperBound();
            for(int i = 0; i < x.length; i++)
            {
                if(x[i] < lB[i])
                    return false;
                if(x[i] > uB[i])
                    return false;
            }

            return true;
        }

        public void setValueRange(double valueRange)
        {
            this.valueRange = valueRange;
        }

        private double[] repair(double x[])
        {
            double lB[] = getLowerBound();
            double uB[] = getUpperBound();
            double repaired[] = new double[x.length];
            for(int i = 0; i < x.length; i++)
            {
                if(x[i] < lB[i])
                {
                    repaired[i] = lB[i];
                    continue;
                }
                if(x[i] > uB[i])
                    repaired[i] = uB[i];
                else
                    repaired[i] = x[i];
            }

            return repaired;
        }

        private double penalty(double x[], double repaired[])
        {
            double penalty = 0.0D;
            for(int i = 0; i < x.length; i++)
            {
                double diff = FastMath.abs(x[i] - repaired[i]);
                penalty += diff * valueRange;
            }

            return isMinimize ? penalty : -penalty;
        }

        private double valueRange;
        private final boolean isRepairMode = true;
        final CMAESOptimizer this$0;


        public FitnessFunction()
        {
            this$0 = CMAESOptimizer.this;
            super();
            valueRange = 1.0D;
        }
    }

    private static class DoubleIndex
        implements Comparable
    {

        public int compareTo(DoubleIndex o)
        {
            return Double.compare(value, o.value);
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(other instanceof DoubleIndex)
                return Double.compare(value, ((DoubleIndex)other).value) == 0;
            else
                return false;
        }

        public int hashCode()
        {
            long bits = Double.doubleToLongBits(value);
            return (int)((0x15f34eL ^ bits >>> 32 ^ bits) & -1L);
        }

        public volatile int compareTo(Object x0)
        {
            return compareTo((DoubleIndex)x0);
        }

        private final double value;
        private final int index;


        DoubleIndex(double value, int index)
        {
            this.value = value;
            this.index = index;
        }
    }

    public static class PopulationSize
        implements OptimizationData
    {

        public int getPopulationSize()
        {
            return lambda;
        }

        private final int lambda;

        public PopulationSize(int size)
            throws NotStrictlyPositiveException
        {
            if(size <= 0)
            {
                throw new NotStrictlyPositiveException(Integer.valueOf(size));
            } else
            {
                lambda = size;
                return;
            }
        }
    }

    public static class Sigma
        implements OptimizationData
    {

        public double[] getSigma()
        {
            return (double[])sigma.clone();
        }

        private final double sigma[];

        public Sigma(double s[])
            throws NotPositiveException
        {
            for(int i = 0; i < s.length; i++)
                if(s[i] < 0.0D)
                    throw new NotPositiveException(Double.valueOf(s[i]));

            sigma = (double[])s.clone();
        }
    }


    /**
     * @deprecated Method CMAESOptimizer is deprecated
     */

    public CMAESOptimizer()
    {
        this(0);
    }

    /**
     * @deprecated Method CMAESOptimizer is deprecated
     */

    public CMAESOptimizer(int lambda)
    {
        this(lambda, null, 30000, 0.0D, true, 0, 0, DEFAULT_RANDOMGENERATOR, false, null);
    }

    /**
     * @deprecated Method CMAESOptimizer is deprecated
     */

    public CMAESOptimizer(int lambda, double inputSigma[])
    {
        this(lambda, inputSigma, 30000, 0.0D, true, 0, 0, DEFAULT_RANDOMGENERATOR, false);
    }

    /**
     * @deprecated Method CMAESOptimizer is deprecated
     */

    public CMAESOptimizer(int lambda, double inputSigma[], int maxIterations, double stopFitness, boolean isActiveCMA, int diagonalOnly, 
            int checkFeasableCount, RandomGenerator random, boolean generateStatistics)
    {
        this(lambda, inputSigma, maxIterations, stopFitness, isActiveCMA, diagonalOnly, checkFeasableCount, random, generateStatistics, ((ConvergenceChecker) (new SimpleValueChecker())));
    }

    /**
     * @deprecated Method CMAESOptimizer is deprecated
     */

    public CMAESOptimizer(int lambda, double inputSigma[], int maxIterations, double stopFitness, boolean isActiveCMA, int diagonalOnly, 
            int checkFeasableCount, RandomGenerator random, boolean generateStatistics, ConvergenceChecker checker)
    {
        super(checker);
        this.diagonalOnly = 0;
        isMinimize = true;
        this.generateStatistics = false;
        statisticsSigmaHistory = new ArrayList();
        statisticsMeanHistory = new ArrayList();
        statisticsFitnessHistory = new ArrayList();
        statisticsDHistory = new ArrayList();
        this.lambda = lambda;
        this.inputSigma = inputSigma != null ? (double[])(double[])inputSigma.clone() : null;
        this.maxIterations = maxIterations;
        this.stopFitness = stopFitness;
        this.isActiveCMA = isActiveCMA;
        this.diagonalOnly = diagonalOnly;
        this.checkFeasableCount = checkFeasableCount;
        this.random = random;
        this.generateStatistics = generateStatistics;
    }

    public CMAESOptimizer(int maxIterations, double stopFitness, boolean isActiveCMA, int diagonalOnly, int checkFeasableCount, RandomGenerator random, 
            boolean generateStatistics, ConvergenceChecker checker)
    {
        super(checker);
        this.diagonalOnly = 0;
        isMinimize = true;
        this.generateStatistics = false;
        statisticsSigmaHistory = new ArrayList();
        statisticsMeanHistory = new ArrayList();
        statisticsFitnessHistory = new ArrayList();
        statisticsDHistory = new ArrayList();
        this.maxIterations = maxIterations;
        this.stopFitness = stopFitness;
        this.isActiveCMA = isActiveCMA;
        this.diagonalOnly = diagonalOnly;
        this.checkFeasableCount = checkFeasableCount;
        this.random = random;
        this.generateStatistics = generateStatistics;
    }

    public List getStatisticsSigmaHistory()
    {
        return statisticsSigmaHistory;
    }

    public List getStatisticsMeanHistory()
    {
        return statisticsMeanHistory;
    }

    public List getStatisticsFitnessHistory()
    {
        return statisticsFitnessHistory;
    }

    public List getStatisticsDHistory()
    {
        return statisticsDHistory;
    }

    protected transient PointValuePair optimizeInternal(int maxEval, MultivariateFunction f, GoalType goalType, OptimizationData optData[])
    {
        parseOptimizationData(optData);
        return super.optimizeInternal(maxEval, f, goalType, optData);
    }

    protected PointValuePair doOptimize()
    {
        checkParameters();
        isMinimize = getGoalType().equals(GoalType.MINIMIZE);
        FitnessFunction fitfun = new FitnessFunction();
        double guess[] = getStartPoint();
        dimension = guess.length;
        initializeCMA(guess);
        iterations = 0;
        double bestValue = fitfun.value(guess);
        push(fitnessHistory, bestValue);
        PointValuePair optimum = new PointValuePair(getStartPoint(), isMinimize ? bestValue : -bestValue);
        PointValuePair lastResult = null;
label0:
        for(iterations = 1; iterations <= maxIterations; iterations++)
        {
            RealMatrix arz = randn1(dimension, lambda);
            RealMatrix arx = zeros(dimension, lambda);
            double fitness[] = new double[lambda];
            for(int k = 0; k < lambda; k++)
            {
                RealMatrix arxk = null;
                int i = 0;
                do
                {
                    if(i >= checkFeasableCount + 1)
                        break;
                    if(diagonalOnly <= 0)
                        arxk = xmean.add(BD.multiply(arz.getColumnMatrix(k)).scalarMultiply(sigma));
                    else
                        arxk = xmean.add(times(diagD, arz.getColumnMatrix(k)).scalarMultiply(sigma));
                    if(i >= checkFeasableCount || fitfun.isFeasible(arxk.getColumn(0)))
                        break;
                    arz.setColumn(k, randn(dimension));
                    i++;
                } while(true);
                copyColumn(arxk, 0, arx, k);
                try
                {
                    fitness[k] = fitfun.value(arx.getColumn(k));
                }
                catch(TooManyEvaluationsException e)
                {
                    break label0;
                }
            }

            int arindex[] = sortedIndices(fitness);
            RealMatrix xold = xmean;
            RealMatrix bestArx = selectColumns(arx, MathArrays.copyOf(arindex, mu));
            xmean = bestArx.multiply(weights);
            RealMatrix bestArz = selectColumns(arz, MathArrays.copyOf(arindex, mu));
            RealMatrix zmean = bestArz.multiply(weights);
            boolean hsig = updateEvolutionPaths(zmean, xold);
            if(diagonalOnly <= 0)
                updateCovariance(hsig, bestArx, arz, arindex, xold);
            else
                updateCovarianceDiagonalOnly(hsig, bestArz);
            sigma *= FastMath.exp(FastMath.min(1.0D, ((normps / chiN - 1.0D) * cs) / damps));
            double bestFitness = fitness[arindex[0]];
            double worstFitness = fitness[arindex[arindex.length - 1]];
            if(bestValue > bestFitness)
            {
                bestValue = bestFitness;
                lastResult = optimum;
                optimum = new PointValuePair(fitfun.repair(bestArx.getColumn(0)), isMinimize ? bestFitness : -bestFitness);
                if(getConvergenceChecker() != null && lastResult != null && getConvergenceChecker().converged(iterations, optimum, lastResult))
                    break;
            }
            if(stopFitness != 0.0D && bestFitness < (isMinimize ? stopFitness : -stopFitness))
                break;
            double sqrtDiagC[] = sqrt(diagC).getColumn(0);
            double pcCol[] = pc.getColumn(0);
            for(int i = 0; i < dimension && sigma * FastMath.max(FastMath.abs(pcCol[i]), sqrtDiagC[i]) <= stopTolX; i++)
                if(i >= dimension - 1)
                    break label0;

            for(int i = 0; i < dimension; i++)
                if(sigma * sqrtDiagC[i] > stopTolUpX)
                    break label0;

            double historyBest = min(fitnessHistory);
            double historyWorst = max(fitnessHistory);
            if(iterations > 2 && FastMath.max(historyWorst, worstFitness) - FastMath.min(historyBest, bestFitness) < stopTolFun || iterations > fitnessHistory.length && historyWorst - historyBest < stopTolHistFun || max(diagD) / min(diagD) > 10000000D)
                break;
            if(getConvergenceChecker() != null)
            {
                PointValuePair current = new PointValuePair(bestArx.getColumn(0), isMinimize ? bestFitness : -bestFitness);
                if(lastResult != null && getConvergenceChecker().converged(iterations, current, lastResult))
                    break;
                lastResult = current;
            }
            if(bestValue == fitness[arindex[(int)(0.10000000000000001D + (double)lambda / 4D)]])
                sigma *= FastMath.exp(0.20000000000000001D + cs / damps);
            if(iterations > 2 && FastMath.max(historyWorst, bestFitness) - FastMath.min(historyBest, bestFitness) == 0.0D)
                sigma *= FastMath.exp(0.20000000000000001D + cs / damps);
            push(fitnessHistory, bestFitness);
            fitfun.setValueRange(worstFitness - bestFitness);
            if(generateStatistics)
            {
                statisticsSigmaHistory.add(Double.valueOf(sigma));
                statisticsFitnessHistory.add(Double.valueOf(bestFitness));
                statisticsMeanHistory.add(xmean.transpose());
                statisticsDHistory.add(diagD.transpose().scalarMultiply(100000D));
            }
        }

        return optimum;
    }

    private transient void parseOptimizationData(OptimizationData optData[])
    {
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof Sigma)
            {
                inputSigma = ((Sigma)data).getSigma();
                continue;
            }
            if(data instanceof PopulationSize)
                lambda = ((PopulationSize)data).getPopulationSize();
        }

    }

    private void checkParameters()
    {
        double init[] = getStartPoint();
        double lB[] = getLowerBound();
        double uB[] = getUpperBound();
        if(inputSigma != null)
        {
            if(inputSigma.length != init.length)
                throw new DimensionMismatchException(inputSigma.length, init.length);
            for(int i = 0; i < init.length; i++)
            {
                if(inputSigma[i] < 0.0D)
                    throw new NotPositiveException(Double.valueOf(inputSigma[i]));
                if(inputSigma[i] > uB[i] - lB[i])
                    throw new OutOfRangeException(Double.valueOf(inputSigma[i]), Integer.valueOf(0), Double.valueOf(uB[i] - lB[i]));
            }

        }
    }

    private void initializeCMA(double guess[])
    {
        if(lambda <= 0)
            lambda = 4 + (int)(3D * FastMath.log(dimension));
        double sigmaArray[][] = new double[guess.length][1];
        for(int i = 0; i < guess.length; i++)
            sigmaArray[i][0] = inputSigma != null ? inputSigma[i] : 0.29999999999999999D;

        RealMatrix insigma = new Array2DRowRealMatrix(sigmaArray, false);
        sigma = max(insigma);
        stopTolUpX = 1000D * max(insigma);
        stopTolX = 9.9999999999999994E-012D * max(insigma);
        stopTolFun = 9.9999999999999998E-013D;
        stopTolHistFun = 1E-013D;
        mu = lambda / 2;
        logMu2 = FastMath.log((double)mu + 0.5D);
        weights = log(sequence(1.0D, mu, 1.0D)).scalarMultiply(-1D).scalarAdd(logMu2);
        double sumw = 0.0D;
        double sumwq = 0.0D;
        for(int i = 0; i < mu; i++)
        {
            double w = weights.getEntry(i, 0);
            sumw += w;
            sumwq += w * w;
        }

        weights = weights.scalarMultiply(1.0D / sumw);
        mueff = (sumw * sumw) / sumwq;
        cc = (4D + mueff / (double)dimension) / ((double)(dimension + 4) + (2D * mueff) / (double)dimension);
        cs = (mueff + 2D) / ((double)dimension + mueff + 3D);
        damps = (1.0D + 2D * FastMath.max(0.0D, FastMath.sqrt((mueff - 1.0D) / (double)(dimension + 1)) - 1.0D)) * FastMath.max(0.29999999999999999D, 1.0D - (double)dimension / (9.9999999999999995E-007D + (double)maxIterations)) + cs;
        ccov1 = 2D / (((double)dimension + 1.3D) * ((double)dimension + 1.3D) + mueff);
        ccovmu = FastMath.min(1.0D - ccov1, (2D * ((mueff - 2D) + 1.0D / mueff)) / ((double)((dimension + 2) * (dimension + 2)) + mueff));
        ccov1Sep = FastMath.min(1.0D, (ccov1 * ((double)dimension + 1.5D)) / 3D);
        ccovmuSep = FastMath.min(1.0D - ccov1, (ccovmu * ((double)dimension + 1.5D)) / 3D);
        chiN = FastMath.sqrt(dimension) * ((1.0D - 1.0D / (4D * (double)dimension)) + 1.0D / (21D * (double)dimension * (double)dimension));
        xmean = MatrixUtils.createColumnRealMatrix(guess);
        diagD = insigma.scalarMultiply(1.0D / sigma);
        diagC = square(diagD);
        pc = zeros(dimension, 1);
        ps = zeros(dimension, 1);
        normps = ps.getFrobeniusNorm();
        B = eye(dimension, dimension);
        D = ones(dimension, 1);
        BD = times(B, repmat(diagD.transpose(), dimension, 1));
        C = B.multiply(diag(square(D)).multiply(B.transpose()));
        historySize = 10 + (int)((double)(30 * dimension) / (double)lambda);
        fitnessHistory = new double[historySize];
        for(int i = 0; i < historySize; i++)
            fitnessHistory[i] = 1.7976931348623157E+308D;

    }

    private boolean updateEvolutionPaths(RealMatrix zmean, RealMatrix xold)
    {
        ps = ps.scalarMultiply(1.0D - cs).add(B.multiply(zmean).scalarMultiply(FastMath.sqrt(cs * (2D - cs) * mueff)));
        normps = ps.getFrobeniusNorm();
        boolean hsig = normps / FastMath.sqrt(1.0D - FastMath.pow(1.0D - cs, 2 * iterations)) / chiN < 1.3999999999999999D + 2D / ((double)dimension + 1.0D);
        pc = pc.scalarMultiply(1.0D - cc);
        if(hsig)
            pc = pc.add(xmean.subtract(xold).scalarMultiply(FastMath.sqrt(cc * (2D - cc) * mueff) / sigma));
        return hsig;
    }

    private void updateCovarianceDiagonalOnly(boolean hsig, RealMatrix bestArz)
    {
        double oldFac = hsig ? 0.0D : ccov1Sep * cc * (2D - cc);
        oldFac += 1.0D - ccov1Sep - ccovmuSep;
        diagC = diagC.scalarMultiply(oldFac).add(square(pc).scalarMultiply(ccov1Sep)).add(times(diagC, square(bestArz).multiply(weights)).scalarMultiply(ccovmuSep));
        diagD = sqrt(diagC);
        if(diagonalOnly > 1 && iterations > diagonalOnly)
        {
            diagonalOnly = 0;
            B = eye(dimension, dimension);
            BD = diag(diagD);
            C = diag(diagC);
        }
    }

    private void updateCovariance(boolean hsig, RealMatrix bestArx, RealMatrix arz, int arindex[], RealMatrix xold)
    {
        double negccov = 0.0D;
        if(ccov1 + ccovmu > 0.0D)
        {
            RealMatrix arpos = bestArx.subtract(repmat(xold, 1, mu)).scalarMultiply(1.0D / sigma);
            RealMatrix roneu = pc.multiply(pc.transpose()).scalarMultiply(ccov1);
            double oldFac = hsig ? 0.0D : ccov1 * cc * (2D - cc);
            oldFac += 1.0D - ccov1 - ccovmu;
            if(isActiveCMA)
            {
                negccov = ((1.0D - ccovmu) * 0.25D * mueff) / (FastMath.pow(dimension + 2, 1.5D) + 2D * mueff);
                double negminresidualvariance = 0.66000000000000003D;
                double negalphaold = 0.5D;
                int arReverseIndex[] = reverse(arindex);
                RealMatrix arzneg = selectColumns(arz, MathArrays.copyOf(arReverseIndex, mu));
                RealMatrix arnorms = sqrt(sumRows(square(arzneg)));
                int idxnorms[] = sortedIndices(arnorms.getRow(0));
                RealMatrix arnormsSorted = selectColumns(arnorms, idxnorms);
                int idxReverse[] = reverse(idxnorms);
                RealMatrix arnormsReverse = selectColumns(arnorms, idxReverse);
                arnorms = divide(arnormsReverse, arnormsSorted);
                int idxInv[] = inverse(idxnorms);
                RealMatrix arnormsInv = selectColumns(arnorms, idxInv);
                double negcovMax = 0.33999999999999997D / square(arnormsInv).multiply(weights).getEntry(0, 0);
                if(negccov > negcovMax)
                    negccov = negcovMax;
                arzneg = times(arzneg, repmat(arnormsInv, dimension, 1));
                RealMatrix artmp = BD.multiply(arzneg);
                RealMatrix Cneg = artmp.multiply(diag(weights)).multiply(artmp.transpose());
                oldFac += 0.5D * negccov;
                C = C.scalarMultiply(oldFac).add(roneu).add(arpos.scalarMultiply(ccovmu + 0.5D * negccov).multiply(times(repmat(weights, 1, dimension), arpos.transpose()))).subtract(Cneg.scalarMultiply(negccov));
            } else
            {
                C = C.scalarMultiply(oldFac).add(roneu).add(arpos.scalarMultiply(ccovmu).multiply(times(repmat(weights, 1, dimension), arpos.transpose())));
            }
        }
        updateBD(negccov);
    }

    private void updateBD(double negccov)
    {
        if(ccov1 + ccovmu + negccov > 0.0D && ((double)iterations % 1.0D) / (ccov1 + ccovmu + negccov) / (double)dimension / 10D < 1.0D)
        {
            C = triu(C, 0).add(triu(C, 1).transpose());
            EigenDecomposition eig = new EigenDecomposition(C);
            B = eig.getV();
            D = eig.getD();
            diagD = diag(D);
            if(min(diagD) <= 0.0D)
            {
                for(int i = 0; i < dimension; i++)
                    if(diagD.getEntry(i, 0) < 0.0D)
                        diagD.setEntry(i, 0, 0.0D);

                double tfac = max(diagD) / 100000000000000D;
                C = C.add(eye(dimension, dimension).scalarMultiply(tfac));
                diagD = diagD.add(ones(dimension, 1).scalarMultiply(tfac));
            }
            if(max(diagD) > 100000000000000D * min(diagD))
            {
                double tfac = max(diagD) / 100000000000000D - min(diagD);
                C = C.add(eye(dimension, dimension).scalarMultiply(tfac));
                diagD = diagD.add(ones(dimension, 1).scalarMultiply(tfac));
            }
            diagC = diag(C);
            diagD = sqrt(diagD);
            BD = times(B, repmat(diagD.transpose(), dimension, 1));
        }
    }

    private static void push(double vals[], double val)
    {
        for(int i = vals.length - 1; i > 0; i--)
            vals[i] = vals[i - 1];

        vals[0] = val;
    }

    private int[] sortedIndices(double doubles[])
    {
        DoubleIndex dis[] = new DoubleIndex[doubles.length];
        for(int i = 0; i < doubles.length; i++)
            dis[i] = new DoubleIndex(doubles[i], i);

        Arrays.sort(dis);
        int indices[] = new int[doubles.length];
        for(int i = 0; i < doubles.length; i++)
            indices[i] = dis[i].index;

        return indices;
    }

    private static RealMatrix log(RealMatrix m)
    {
        double d[][] = new double[m.getRowDimension()][m.getColumnDimension()];
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
                d[r][c] = FastMath.log(m.getEntry(r, c));

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix sqrt(RealMatrix m)
    {
        double d[][] = new double[m.getRowDimension()][m.getColumnDimension()];
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
                d[r][c] = FastMath.sqrt(m.getEntry(r, c));

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix square(RealMatrix m)
    {
        double d[][] = new double[m.getRowDimension()][m.getColumnDimension()];
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
            {
                double e = m.getEntry(r, c);
                d[r][c] = e * e;
            }

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix times(RealMatrix m, RealMatrix n)
    {
        double d[][] = new double[m.getRowDimension()][m.getColumnDimension()];
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
                d[r][c] = m.getEntry(r, c) * n.getEntry(r, c);

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix divide(RealMatrix m, RealMatrix n)
    {
        double d[][] = new double[m.getRowDimension()][m.getColumnDimension()];
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
                d[r][c] = m.getEntry(r, c) / n.getEntry(r, c);

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix selectColumns(RealMatrix m, int cols[])
    {
        double d[][] = new double[m.getRowDimension()][cols.length];
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < cols.length; c++)
                d[r][c] = m.getEntry(r, cols[c]);

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix triu(RealMatrix m, int k)
    {
        double d[][] = new double[m.getRowDimension()][m.getColumnDimension()];
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
                d[r][c] = r > c - k ? 0.0D : m.getEntry(r, c);

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix sumRows(RealMatrix m)
    {
        double d[][] = new double[1][m.getColumnDimension()];
        for(int c = 0; c < m.getColumnDimension(); c++)
        {
            double sum = 0.0D;
            for(int r = 0; r < m.getRowDimension(); r++)
                sum += m.getEntry(r, c);

            d[0][c] = sum;
        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix diag(RealMatrix m)
    {
        double d[][];
        if(m.getColumnDimension() == 1)
        {
            d = new double[m.getRowDimension()][m.getRowDimension()];
            for(int i = 0; i < m.getRowDimension(); i++)
                d[i][i] = m.getEntry(i, 0);

            return new Array2DRowRealMatrix(d, false);
        }
        d = new double[m.getRowDimension()][1];
        for(int i = 0; i < m.getColumnDimension(); i++)
            d[i][0] = m.getEntry(i, i);

        return new Array2DRowRealMatrix(d, false);
    }

    private static void copyColumn(RealMatrix m1, int col1, RealMatrix m2, int col2)
    {
        for(int i = 0; i < m1.getRowDimension(); i++)
            m2.setEntry(i, col2, m1.getEntry(i, col1));

    }

    private static RealMatrix ones(int n, int m)
    {
        double d[][] = new double[n][m];
        for(int r = 0; r < n; r++)
            Arrays.fill(d[r], 1.0D);

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix eye(int n, int m)
    {
        double d[][] = new double[n][m];
        for(int r = 0; r < n; r++)
            if(r < m)
                d[r][r] = 1.0D;

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix zeros(int n, int m)
    {
        return new Array2DRowRealMatrix(n, m);
    }

    private static RealMatrix repmat(RealMatrix mat, int n, int m)
    {
        int rd = mat.getRowDimension();
        int cd = mat.getColumnDimension();
        double d[][] = new double[n * rd][m * cd];
        for(int r = 0; r < n * rd; r++)
        {
            for(int c = 0; c < m * cd; c++)
                d[r][c] = mat.getEntry(r % rd, c % cd);

        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static RealMatrix sequence(double start, double end, double step)
    {
        int size = (int)((end - start) / step + 1.0D);
        double d[][] = new double[size][1];
        double value = start;
        for(int r = 0; r < size; r++)
        {
            d[r][0] = value;
            value += step;
        }

        return new Array2DRowRealMatrix(d, false);
    }

    private static double max(RealMatrix m)
    {
        double max = -1.7976931348623157E+308D;
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
            {
                double e = m.getEntry(r, c);
                if(max < e)
                    max = e;
            }

        }

        return max;
    }

    private static double min(RealMatrix m)
    {
        double min = 1.7976931348623157E+308D;
        for(int r = 0; r < m.getRowDimension(); r++)
        {
            for(int c = 0; c < m.getColumnDimension(); c++)
            {
                double e = m.getEntry(r, c);
                if(min > e)
                    min = e;
            }

        }

        return min;
    }

    private static double max(double m[])
    {
        double max = -1.7976931348623157E+308D;
        for(int r = 0; r < m.length; r++)
            if(max < m[r])
                max = m[r];

        return max;
    }

    private static double min(double m[])
    {
        double min = 1.7976931348623157E+308D;
        for(int r = 0; r < m.length; r++)
            if(min > m[r])
                min = m[r];

        return min;
    }

    private static int[] inverse(int indices[])
    {
        int inverse[] = new int[indices.length];
        for(int i = 0; i < indices.length; i++)
            inverse[indices[i]] = i;

        return inverse;
    }

    private static int[] reverse(int indices[])
    {
        int reverse[] = new int[indices.length];
        for(int i = 0; i < indices.length; i++)
            reverse[i] = indices[indices.length - i - 1];

        return reverse;
    }

    private double[] randn(int size)
    {
        double randn[] = new double[size];
        for(int i = 0; i < size; i++)
            randn[i] = random.nextGaussian();

        return randn;
    }

    private RealMatrix randn1(int size, int popSize)
    {
        double d[][] = new double[size][popSize];
        for(int r = 0; r < size; r++)
        {
            for(int c = 0; c < popSize; c++)
                d[r][c] = random.nextGaussian();

        }

        return new Array2DRowRealMatrix(d, false);
    }

    public static final int DEFAULT_CHECKFEASABLECOUNT = 0;
    public static final double DEFAULT_STOPFITNESS = 0D;
    public static final boolean DEFAULT_ISACTIVECMA = true;
    public static final int DEFAULT_MAXITERATIONS = 30000;
    public static final int DEFAULT_DIAGONALONLY = 0;
    public static final RandomGenerator DEFAULT_RANDOMGENERATOR = new MersenneTwister();
    private int lambda;
    private boolean isActiveCMA;
    private int checkFeasableCount;
    private double inputSigma[];
    private int dimension;
    private int diagonalOnly;
    private boolean isMinimize;
    private boolean generateStatistics;
    private int maxIterations;
    private double stopFitness;
    private double stopTolUpX;
    private double stopTolX;
    private double stopTolFun;
    private double stopTolHistFun;
    private int mu;
    private double logMu2;
    private RealMatrix weights;
    private double mueff;
    private double sigma;
    private double cc;
    private double cs;
    private double damps;
    private double ccov1;
    private double ccovmu;
    private double chiN;
    private double ccov1Sep;
    private double ccovmuSep;
    private RealMatrix xmean;
    private RealMatrix pc;
    private RealMatrix ps;
    private double normps;
    private RealMatrix B;
    private RealMatrix D;
    private RealMatrix BD;
    private RealMatrix diagD;
    private RealMatrix C;
    private RealMatrix diagC;
    private int iterations;
    private double fitnessHistory[];
    private int historySize;
    private RandomGenerator random;
    private List statisticsSigmaHistory;
    private List statisticsMeanHistory;
    private List statisticsFitnessHistory;
    private List statisticsDHistory;


}
