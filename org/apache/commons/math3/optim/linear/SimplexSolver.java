// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplexSolver.java

package org.apache.commons.math3.optim.linear;

import java.util.*;
import org.apache.commons.math3.exception.TooManyIterationsException;
import org.apache.commons.math3.optim.OptimizationData;
import org.apache.commons.math3.optim.PointValuePair;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.optim.linear:
//            LinearOptimizer, SolutionCallback, PivotSelectionRule, UnboundedSolutionException, 
//            NoFeasibleSolutionException, SimplexTableau

public class SimplexSolver extends LinearOptimizer
{

    public SimplexSolver()
    {
        this(9.9999999999999995E-007D, 10, 1E-010D);
    }

    public SimplexSolver(double epsilon)
    {
        this(epsilon, 10, 1E-010D);
    }

    public SimplexSolver(double epsilon, int maxUlps)
    {
        this(epsilon, maxUlps, 1E-010D);
    }

    public SimplexSolver(double epsilon, int maxUlps, double cutOff)
    {
        this.epsilon = epsilon;
        this.maxUlps = maxUlps;
        this.cutOff = cutOff;
        pivotSelection = PivotSelectionRule.DANTZIG;
    }

    public transient PointValuePair optimize(OptimizationData optData[])
        throws TooManyIterationsException
    {
        return super.optimize(optData);
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        solutionCallback = null;
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof SolutionCallback)
            {
                solutionCallback = (SolutionCallback)data;
                continue;
            }
            if(data instanceof PivotSelectionRule)
                pivotSelection = (PivotSelectionRule)data;
        }

    }

    private Integer getPivotColumn(SimplexTableau tableau)
    {
        double minValue = 0.0D;
        Integer minPos = null;
        for(int i = tableau.getNumObjectiveFunctions(); i < tableau.getWidth() - 1; i++)
        {
            double entry = tableau.getEntry(0, i);
            if(entry >= minValue)
                continue;
            minValue = entry;
            minPos = Integer.valueOf(i);
            if(pivotSelection == PivotSelectionRule.BLAND && isValidPivotColumn(tableau, i))
                break;
        }

        return minPos;
    }

    private boolean isValidPivotColumn(SimplexTableau tableau, int col)
    {
        for(int i = tableau.getNumObjectiveFunctions(); i < tableau.getHeight(); i++)
        {
            double entry = tableau.getEntry(i, col);
            if(Precision.compareTo(entry, 0.0D, cutOff) > 0)
                return true;
        }

        return false;
    }

    private Integer getPivotRow(SimplexTableau tableau, int col)
    {
        List minRatioPositions = new ArrayList();
        double minRatio = 1.7976931348623157E+308D;
        for(int i = tableau.getNumObjectiveFunctions(); i < tableau.getHeight(); i++)
        {
            double rhs = tableau.getEntry(i, tableau.getWidth() - 1);
            double entry = tableau.getEntry(i, col);
            if(Precision.compareTo(entry, 0.0D, cutOff) <= 0)
                continue;
            double ratio = FastMath.abs(rhs / entry);
            int cmp = Double.compare(ratio, minRatio);
            if(cmp == 0)
            {
                minRatioPositions.add(Integer.valueOf(i));
                continue;
            }
            if(cmp < 0)
            {
                minRatio = ratio;
                minRatioPositions.clear();
                minRatioPositions.add(Integer.valueOf(i));
            }
        }

        if(minRatioPositions.size() == 0)
            return null;
        if(minRatioPositions.size() > 1)
        {
            if(tableau.getNumArtificialVariables() > 0)
            {
                for(Iterator i$ = minRatioPositions.iterator(); i$.hasNext();)
                {
                    Integer row = (Integer)i$.next();
                    int i = 0;
                    while(i < tableau.getNumArtificialVariables()) 
                    {
                        int column = i + tableau.getArtificialVariableOffset();
                        double entry = tableau.getEntry(row.intValue(), column);
                        if(Precision.equals(entry, 1.0D, maxUlps) && row.equals(tableau.getBasicRow(column)))
                            return row;
                        i++;
                    }
                }

            }
            Integer minRow = null;
            int minIndex = tableau.getWidth();
            Iterator i$ = minRatioPositions.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Integer row = (Integer)i$.next();
                int basicVar = tableau.getBasicVariable(row.intValue());
                if(basicVar < minIndex)
                {
                    minIndex = basicVar;
                    minRow = row;
                }
            } while(true);
            return minRow;
        } else
        {
            return (Integer)minRatioPositions.get(0);
        }
    }

    protected void doIteration(SimplexTableau tableau)
        throws TooManyIterationsException, UnboundedSolutionException
    {
        incrementIterationCount();
        Integer pivotCol = getPivotColumn(tableau);
        Integer pivotRow = getPivotRow(tableau, pivotCol.intValue());
        if(pivotRow == null)
        {
            throw new UnboundedSolutionException();
        } else
        {
            tableau.performRowOperations(pivotCol.intValue(), pivotRow.intValue());
            return;
        }
    }

    protected void solvePhase1(SimplexTableau tableau)
        throws TooManyIterationsException, UnboundedSolutionException, NoFeasibleSolutionException
    {
        if(tableau.getNumArtificialVariables() == 0)
            return;
        for(; !tableau.isOptimal(); doIteration(tableau));
        if(!Precision.equals(tableau.getEntry(0, tableau.getRhsOffset()), 0.0D, epsilon))
            throw new NoFeasibleSolutionException();
        else
            return;
    }

    public PointValuePair doOptimize()
        throws TooManyIterationsException, UnboundedSolutionException, NoFeasibleSolutionException
    {
        if(solutionCallback != null)
            solutionCallback.setTableau(null);
        SimplexTableau tableau = new SimplexTableau(getFunction(), getConstraints(), getGoalType(), isRestrictedToNonNegative(), epsilon, maxUlps);
        solvePhase1(tableau);
        tableau.dropPhase1Objective();
        if(solutionCallback != null)
            solutionCallback.setTableau(tableau);
        for(; !tableau.isOptimal(); doIteration(tableau));
        PointValuePair solution = tableau.getSolution();
        if(isRestrictedToNonNegative())
        {
            double coeff[] = solution.getPoint();
            for(int i = 0; i < coeff.length; i++)
                if(Precision.compareTo(coeff[i], 0.0D, epsilon) < 0)
                    throw new NoFeasibleSolutionException();

        }
        return solution;
    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    public volatile Object doOptimize()
    {
        return doOptimize();
    }

    static final int DEFAULT_ULPS = 10;
    static final double DEFAULT_CUT_OFF = 1E-010D;
    private static final double DEFAULT_EPSILON = 9.9999999999999995E-007D;
    private final double epsilon;
    private final int maxUlps;
    private final double cutOff;
    private PivotSelectionRule pivotSelection;
    private SolutionCallback solutionCallback;
}
