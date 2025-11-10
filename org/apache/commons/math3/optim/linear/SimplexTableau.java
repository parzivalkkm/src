// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplexTableau.java

package org.apache.commons.math3.optim.linear;

import java.io.*;
import java.util.*;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.PointValuePair;
import org.apache.commons.math3.optim.nonlinear.scalar.GoalType;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.optim.linear:
//            LinearConstraint, LinearObjectiveFunction, Relationship

class SimplexTableau
    implements Serializable
{

    SimplexTableau(LinearObjectiveFunction f, Collection constraints, GoalType goalType, boolean restrictToNonNegative, double epsilon)
    {
        this(f, constraints, goalType, restrictToNonNegative, epsilon, 10);
    }

    SimplexTableau(LinearObjectiveFunction f, Collection constraints, GoalType goalType, boolean restrictToNonNegative, double epsilon, int maxUlps)
    {
        columnLabels = new ArrayList();
        this.f = f;
        this.constraints = normalizeConstraints(constraints);
        this.restrictToNonNegative = restrictToNonNegative;
        this.epsilon = epsilon;
        this.maxUlps = maxUlps;
        numDecisionVariables = f.getCoefficients().getDimension() + (restrictToNonNegative ? 0 : 1);
        numSlackVariables = getConstraintTypeCounts(Relationship.LEQ) + getConstraintTypeCounts(Relationship.GEQ);
        numArtificialVariables = getConstraintTypeCounts(Relationship.EQ) + getConstraintTypeCounts(Relationship.GEQ);
        tableau = createTableau(goalType == GoalType.MAXIMIZE);
        initializeBasicVariables(getSlackVariableOffset());
        initializeColumnLabels();
    }

    protected void initializeColumnLabels()
    {
        if(getNumObjectiveFunctions() == 2)
            columnLabels.add("W");
        columnLabels.add("Z");
        for(int i = 0; i < getOriginalNumDecisionVariables(); i++)
            columnLabels.add((new StringBuilder()).append("x").append(i).toString());

        if(!restrictToNonNegative)
            columnLabels.add("x-");
        for(int i = 0; i < getNumSlackVariables(); i++)
            columnLabels.add((new StringBuilder()).append("s").append(i).toString());

        for(int i = 0; i < getNumArtificialVariables(); i++)
            columnLabels.add((new StringBuilder()).append("a").append(i).toString());

        columnLabels.add("RHS");
    }

    protected Array2DRowRealMatrix createTableau(boolean maximize)
    {
        int width = numDecisionVariables + numSlackVariables + numArtificialVariables + getNumObjectiveFunctions() + 1;
        int height = constraints.size() + getNumObjectiveFunctions();
        Array2DRowRealMatrix matrix = new Array2DRowRealMatrix(height, width);
        if(getNumObjectiveFunctions() == 2)
            matrix.setEntry(0, 0, -1D);
        int zIndex = getNumObjectiveFunctions() != 1 ? 1 : 0;
        matrix.setEntry(zIndex, zIndex, maximize ? 1.0D : -1D);
        RealVector objectiveCoefficients = maximize ? f.getCoefficients().mapMultiply(-1D) : f.getCoefficients();
        copyArray(objectiveCoefficients.toArray(), matrix.getDataRef()[zIndex]);
        matrix.setEntry(zIndex, width - 1, maximize ? f.getConstantTerm() : -1D * f.getConstantTerm());
        if(!restrictToNonNegative)
            matrix.setEntry(zIndex, getSlackVariableOffset() - 1, getInvertedCoefficientSum(objectiveCoefficients));
        int slackVar = 0;
        int artificialVar = 0;
        for(int i = 0; i < constraints.size(); i++)
        {
            LinearConstraint constraint = (LinearConstraint)constraints.get(i);
            int row = getNumObjectiveFunctions() + i;
            copyArray(constraint.getCoefficients().toArray(), matrix.getDataRef()[row]);
            if(!restrictToNonNegative)
                matrix.setEntry(row, getSlackVariableOffset() - 1, getInvertedCoefficientSum(constraint.getCoefficients()));
            matrix.setEntry(row, width - 1, constraint.getValue());
            if(constraint.getRelationship() == Relationship.LEQ)
                matrix.setEntry(row, getSlackVariableOffset() + slackVar++, 1.0D);
            else
            if(constraint.getRelationship() == Relationship.GEQ)
                matrix.setEntry(row, getSlackVariableOffset() + slackVar++, -1D);
            if(constraint.getRelationship() == Relationship.EQ || constraint.getRelationship() == Relationship.GEQ)
            {
                matrix.setEntry(0, getArtificialVariableOffset() + artificialVar, 1.0D);
                matrix.setEntry(row, getArtificialVariableOffset() + artificialVar++, 1.0D);
                matrix.setRowVector(0, matrix.getRowVector(0).subtract(matrix.getRowVector(row)));
            }
        }

        return matrix;
    }

    public List normalizeConstraints(Collection originalConstraints)
    {
        List normalized = new ArrayList(originalConstraints.size());
        LinearConstraint constraint;
        for(Iterator i$ = originalConstraints.iterator(); i$.hasNext(); normalized.add(normalize(constraint)))
            constraint = (LinearConstraint)i$.next();

        return normalized;
    }

    private LinearConstraint normalize(LinearConstraint constraint)
    {
        if(constraint.getValue() < 0.0D)
            return new LinearConstraint(constraint.getCoefficients().mapMultiply(-1D), constraint.getRelationship().oppositeRelationship(), -1D * constraint.getValue());
        else
            return new LinearConstraint(constraint.getCoefficients(), constraint.getRelationship(), constraint.getValue());
    }

    protected final int getNumObjectiveFunctions()
    {
        return numArtificialVariables <= 0 ? 1 : 2;
    }

    private int getConstraintTypeCounts(Relationship relationship)
    {
        int count = 0;
        Iterator i$ = constraints.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            LinearConstraint constraint = (LinearConstraint)i$.next();
            if(constraint.getRelationship() == relationship)
                count++;
        } while(true);
        return count;
    }

    protected static double getInvertedCoefficientSum(RealVector coefficients)
    {
        double sum = 0.0D;
        double arr$[] = coefficients.toArray();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double coefficient = arr$[i$];
            sum -= coefficient;
        }

        return sum;
    }

    protected Integer getBasicRow(int col)
    {
        int row = basicVariables[col];
        return row != -1 ? Integer.valueOf(row) : null;
    }

    protected int getBasicVariable(int row)
    {
        return basicRows[row];
    }

    private void initializeBasicVariables(int startColumn)
    {
        basicVariables = new int[getWidth() - 1];
        basicRows = new int[getHeight()];
        Arrays.fill(basicVariables, -1);
        for(int i = startColumn; i < getWidth() - 1; i++)
        {
            Integer row = findBasicRow(i);
            if(row != null)
            {
                basicVariables[i] = row.intValue();
                basicRows[row.intValue()] = i;
            }
        }

    }

    private Integer findBasicRow(int col)
    {
        Integer row = null;
        for(int i = 0; i < getHeight(); i++)
        {
            double entry = getEntry(i, col);
            if(Precision.equals(entry, 1.0D, maxUlps) && row == null)
            {
                row = Integer.valueOf(i);
                continue;
            }
            if(!Precision.equals(entry, 0.0D, maxUlps))
                return null;
        }

        return row;
    }

    protected void dropPhase1Objective()
    {
        if(getNumObjectiveFunctions() == 1)
            return;
        Set columnsToDrop = new TreeSet();
        columnsToDrop.add(Integer.valueOf(0));
        for(int i = getNumObjectiveFunctions(); i < getArtificialVariableOffset(); i++)
        {
            double entry = getEntry(0, i);
            if(Precision.compareTo(entry, 0.0D, epsilon) > 0)
                columnsToDrop.add(Integer.valueOf(i));
        }

        for(int i = 0; i < getNumArtificialVariables(); i++)
        {
            int col = i + getArtificialVariableOffset();
            if(getBasicRow(col) == null)
                columnsToDrop.add(Integer.valueOf(col));
        }

        double matrix[][] = new double[getHeight() - 1][getWidth() - columnsToDrop.size()];
        for(int i = 1; i < getHeight(); i++)
        {
            int col = 0;
            for(int j = 0; j < getWidth(); j++)
                if(!columnsToDrop.contains(Integer.valueOf(j)))
                    matrix[i - 1][col++] = getEntry(i, j);

        }

        Integer drop[] = (Integer[])columnsToDrop.toArray(new Integer[columnsToDrop.size()]);
        for(int i = drop.length - 1; i >= 0; i--)
            columnLabels.remove(drop[i].intValue());

        tableau = new Array2DRowRealMatrix(matrix);
        numArtificialVariables = 0;
        initializeBasicVariables(getNumObjectiveFunctions());
    }

    private void copyArray(double src[], double dest[])
    {
        System.arraycopy(src, 0, dest, getNumObjectiveFunctions(), src.length);
    }

    boolean isOptimal()
    {
        double objectiveFunctionRow[] = getRow(0);
        int end = getRhsOffset();
        for(int i = getNumObjectiveFunctions(); i < end; i++)
        {
            double entry = objectiveFunctionRow[i];
            if(Precision.compareTo(entry, 0.0D, epsilon) < 0)
                return false;
        }

        return true;
    }

    protected PointValuePair getSolution()
    {
        int negativeVarColumn = columnLabels.indexOf("x-");
        Integer negativeVarBasicRow = negativeVarColumn <= 0 ? null : getBasicRow(negativeVarColumn);
        double mostNegative = negativeVarBasicRow != null ? getEntry(negativeVarBasicRow.intValue(), getRhsOffset()) : 0.0D;
        Set usedBasicRows = new HashSet();
        double coefficients[] = new double[getOriginalNumDecisionVariables()];
        for(int i = 0; i < coefficients.length; i++)
        {
            int colIndex = columnLabels.indexOf((new StringBuilder()).append("x").append(i).toString());
            if(colIndex < 0)
            {
                coefficients[i] = 0.0D;
                continue;
            }
            Integer basicRow = getBasicRow(colIndex);
            if(basicRow != null && basicRow.intValue() == 0)
            {
                coefficients[i] = 0.0D;
                continue;
            }
            if(usedBasicRows.contains(basicRow))
            {
                coefficients[i] = 0.0D - (restrictToNonNegative ? 0.0D : mostNegative);
            } else
            {
                usedBasicRows.add(basicRow);
                coefficients[i] = (basicRow != null ? getEntry(basicRow.intValue(), getRhsOffset()) : 0.0D) - (restrictToNonNegative ? 0.0D : mostNegative);
            }
        }

        return new PointValuePair(coefficients, f.value(coefficients));
    }

    protected void performRowOperations(int pivotCol, int pivotRow)
    {
        double pivotVal = getEntry(pivotRow, pivotCol);
        divideRow(pivotRow, pivotVal);
        for(int i = 0; i < getHeight(); i++)
        {
            if(i == pivotRow)
                continue;
            double multiplier = getEntry(i, pivotCol);
            if(multiplier != 0.0D)
                subtractRow(i, pivotRow, multiplier);
        }

        int previousBasicVariable = getBasicVariable(pivotRow);
        basicVariables[previousBasicVariable] = -1;
        basicVariables[pivotCol] = pivotRow;
        basicRows[pivotRow] = pivotCol;
    }

    protected void divideRow(int dividendRowIndex, double divisor)
    {
        double dividendRow[] = getRow(dividendRowIndex);
        for(int j = 0; j < getWidth(); j++)
            dividendRow[j] /= divisor;

    }

    protected void subtractRow(int minuendRowIndex, int subtrahendRowIndex, double multiplier)
    {
        double minuendRow[] = getRow(minuendRowIndex);
        double subtrahendRow[] = getRow(subtrahendRowIndex);
        for(int i = 0; i < getWidth(); i++)
            minuendRow[i] -= subtrahendRow[i] * multiplier;

    }

    protected final int getWidth()
    {
        return tableau.getColumnDimension();
    }

    protected final int getHeight()
    {
        return tableau.getRowDimension();
    }

    protected final double getEntry(int row, int column)
    {
        return tableau.getEntry(row, column);
    }

    protected final void setEntry(int row, int column, double value)
    {
        tableau.setEntry(row, column, value);
    }

    protected final int getSlackVariableOffset()
    {
        return getNumObjectiveFunctions() + numDecisionVariables;
    }

    protected final int getArtificialVariableOffset()
    {
        return getNumObjectiveFunctions() + numDecisionVariables + numSlackVariables;
    }

    protected final int getRhsOffset()
    {
        return getWidth() - 1;
    }

    protected final int getNumDecisionVariables()
    {
        return numDecisionVariables;
    }

    protected final int getOriginalNumDecisionVariables()
    {
        return f.getCoefficients().getDimension();
    }

    protected final int getNumSlackVariables()
    {
        return numSlackVariables;
    }

    protected final int getNumArtificialVariables()
    {
        return numArtificialVariables;
    }

    protected final double[] getRow(int row)
    {
        return tableau.getDataRef()[row];
    }

    protected final double[][] getData()
    {
        return tableau.getData();
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof SimplexTableau)
        {
            SimplexTableau rhs = (SimplexTableau)other;
            return restrictToNonNegative == rhs.restrictToNonNegative && numDecisionVariables == rhs.numDecisionVariables && numSlackVariables == rhs.numSlackVariables && numArtificialVariables == rhs.numArtificialVariables && epsilon == rhs.epsilon && maxUlps == rhs.maxUlps && f.equals(rhs.f) && constraints.equals(rhs.constraints) && tableau.equals(rhs.tableau);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Boolean.valueOf(restrictToNonNegative).hashCode() ^ numDecisionVariables ^ numSlackVariables ^ numArtificialVariables ^ Double.valueOf(epsilon).hashCode() ^ maxUlps ^ f.hashCode() ^ constraints.hashCode() ^ tableau.hashCode();
    }

    private void writeObject(ObjectOutputStream oos)
        throws IOException
    {
        oos.defaultWriteObject();
        MatrixUtils.serializeRealMatrix(tableau, oos);
    }

    private void readObject(ObjectInputStream ois)
        throws ClassNotFoundException, IOException
    {
        ois.defaultReadObject();
        MatrixUtils.deserializeRealMatrix(this, "tableau", ois);
    }

    private static final String NEGATIVE_VAR_COLUMN_LABEL = "x-";
    private static final long serialVersionUID = 0xecfdfd6ce06227c3L;
    private final LinearObjectiveFunction f;
    private final List constraints;
    private final boolean restrictToNonNegative;
    private final List columnLabels;
    private transient Array2DRowRealMatrix tableau;
    private final int numDecisionVariables;
    private final int numSlackVariables;
    private int numArtificialVariables;
    private final double epsilon;
    private final int maxUlps;
    private int basicVariables[];
    private int basicRows[];
}
