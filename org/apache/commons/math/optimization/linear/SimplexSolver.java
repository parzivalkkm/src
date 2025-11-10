// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplexSolver.java

package org.apache.commons.math.optimization.linear;

import java.util.*;
import org.apache.commons.math.optimization.OptimizationException;
import org.apache.commons.math.optimization.RealPointValuePair;
import org.apache.commons.math.util.MathUtils;

// Referenced classes of package org.apache.commons.math.optimization.linear:
//            AbstractLinearOptimizer, UnboundedSolutionException, NoFeasibleSolutionException, SimplexTableau

public class SimplexSolver extends AbstractLinearOptimizer
{

    public SimplexSolver()
    {
        this(9.9999999999999995E-007D);
    }

    public SimplexSolver(double epsilon)
    {
        this.epsilon = epsilon;
    }

    private Integer getPivotColumn(SimplexTableau tableau)
    {
        double minValue = 0.0D;
        Integer minPos = null;
        for(int i = tableau.getNumObjectiveFunctions(); i < tableau.getWidth() - 1; i++)
            if(MathUtils.compareTo(tableau.getEntry(0, i), minValue, epsilon) < 0)
            {
                minValue = tableau.getEntry(0, i);
                minPos = Integer.valueOf(i);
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
            if(MathUtils.compareTo(entry, 0.0D, epsilon) <= 0)
                continue;
            double ratio = rhs / entry;
            if(MathUtils.equals(ratio, minRatio, epsilon))
            {
                minRatioPositions.add(Integer.valueOf(i));
                continue;
            }
            if(ratio < minRatio)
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
            for(Iterator i$ = minRatioPositions.iterator(); i$.hasNext();)
            {
                Integer row = (Integer)i$.next();
                int i = 0;
                while(i < tableau.getNumArtificialVariables()) 
                {
                    int column = i + tableau.getArtificialVariableOffset();
                    if(MathUtils.equals(tableau.getEntry(row.intValue(), column), 1.0D, epsilon) && row.equals(tableau.getBasicRow(column)))
                        return row;
                    i++;
                }
            }

        }
        return (Integer)minRatioPositions.get(0);
    }

    protected void doIteration(SimplexTableau tableau)
        throws OptimizationException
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
        throws OptimizationException
    {
        if(tableau.getNumArtificialVariables() == 0)
            return;
        for(; !tableau.isOptimal(); doIteration(tableau));
        if(!MathUtils.equals(tableau.getEntry(0, tableau.getRhsOffset()), 0.0D, epsilon))
            throw new NoFeasibleSolutionException();
        else
            return;
    }

    public RealPointValuePair doOptimize()
        throws OptimizationException
    {
        SimplexTableau tableau = new SimplexTableau(function, linearConstraints, goal, nonNegative, epsilon);
        solvePhase1(tableau);
        tableau.dropPhase1Objective();
        for(; !tableau.isOptimal(); doIteration(tableau));
        return tableau.getSolution();
    }

    private static final double DEFAULT_EPSILON = 9.9999999999999995E-007D;
    protected final double epsilon;
}
