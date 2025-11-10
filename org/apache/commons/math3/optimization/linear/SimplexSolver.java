// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplexSolver.java

package org.apache.commons.math3.optimization.linear;

import java.util.*;
import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.optimization.PointValuePair;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.optimization.linear:
//            AbstractLinearOptimizer, UnboundedSolutionException, NoFeasibleSolutionException, SimplexTableau

/**
 * @deprecated Class SimplexSolver is deprecated
 */

public class SimplexSolver extends AbstractLinearOptimizer
{

    public SimplexSolver()
    {
        this(9.9999999999999995E-007D, 10);
    }

    public SimplexSolver(double epsilon, int maxUlps)
    {
        this.epsilon = epsilon;
        this.maxUlps = maxUlps;
    }

    private Integer getPivotColumn(SimplexTableau tableau)
    {
        double minValue = 0.0D;
        Integer minPos = null;
        for(int i = tableau.getNumObjectiveFunctions(); i < tableau.getWidth() - 1; i++)
        {
            double entry = tableau.getEntry(0, i);
            if(entry < minValue)
            {
                minValue = entry;
                minPos = Integer.valueOf(i);
            }
        }

        return minPos;
    }

    private Integer getPivotRow(SimplexTableau tableau, int col)
    {
        List minRatioPositions = new ArrayList();
        double minRatio = 1.7976931348623157E+308D;
        for(int i = tableau.getNumObjectiveFunctions(); i < tableau.getHeight(); i++)
        {
            double rhs = tableau.getEntry(i, tableau.getWidth() - 1);
            double entry = tableau.getEntry(i, col);
            if(Precision.compareTo(entry, 0.0D, maxUlps) <= 0)
                continue;
            double ratio = rhs / entry;
            int cmp = Double.compare(ratio, minRatio);
            if(cmp == 0)
            {
                minRatioPositions.add(Integer.valueOf(i));
                continue;
            }
            if(cmp < 0)
            {
                minRatio = ratio;
                minRatioPositions = new ArrayList();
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
            if(getIterations() < getMaxIterations() / 2)
            {
                Integer minRow = null;
                int minIndex = tableau.getWidth();
                int varStart = tableau.getNumObjectiveFunctions();
                int varEnd = tableau.getWidth() - 1;
                for(Iterator i$ = minRatioPositions.iterator(); i$.hasNext();)
                {
                    Integer row = (Integer)i$.next();
                    int i = varStart;
                    while(i < varEnd && !row.equals(minRow)) 
                    {
                        Integer basicRow = tableau.getBasicRow(i);
                        if(basicRow != null && basicRow.equals(row) && i < minIndex)
                        {
                            minIndex = i;
                            minRow = row;
                        }
                        i++;
                    }
                }

                return minRow;
            }
        }
        return (Integer)minRatioPositions.get(0);
    }

    protected void doIteration(SimplexTableau tableau)
        throws MaxCountExceededException, UnboundedSolutionException
    {
        incrementIterationsCounter();
        Integer pivotCol = getPivotColumn(tableau);
        Integer pivotRow = getPivotRow(tableau, pivotCol.intValue());
        if(pivotRow == null)
            throw new UnboundedSolutionException();
        double pivotVal = tableau.getEntry(pivotRow.intValue(), pivotCol.intValue());
        tableau.divideRow(pivotRow.intValue(), pivotVal);
        for(int i = 0; i < tableau.getHeight(); i++)
            if(i != pivotRow.intValue())
            {
                double multiplier = tableau.getEntry(i, pivotCol.intValue());
                tableau.subtractRow(i, pivotRow.intValue(), multiplier);
            }

    }

    protected void solvePhase1(SimplexTableau tableau)
        throws MaxCountExceededException, UnboundedSolutionException, NoFeasibleSolutionException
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
        throws MaxCountExceededException, UnboundedSolutionException, NoFeasibleSolutionException
    {
        SimplexTableau tableau = new SimplexTableau(getFunction(), getConstraints(), getGoalType(), restrictToNonNegative(), epsilon, maxUlps);
        solvePhase1(tableau);
        tableau.dropPhase1Objective();
        for(; !tableau.isOptimal(); doIteration(tableau));
        return tableau.getSolution();
    }

    private static final double DEFAULT_EPSILON = 9.9999999999999995E-007D;
    private static final int DEFAULT_ULPS = 10;
    private final double epsilon;
    private final int maxUlps;
}
