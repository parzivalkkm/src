// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EquationsMapper.java

package org.apache.commons.math3.ode;

import java.io.Serializable;
import org.apache.commons.math3.exception.DimensionMismatchException;

public class EquationsMapper
    implements Serializable
{

    public EquationsMapper(int firstIndex, int dimension)
    {
        this.firstIndex = firstIndex;
        this.dimension = dimension;
    }

    public int getFirstIndex()
    {
        return firstIndex;
    }

    public int getDimension()
    {
        return dimension;
    }

    public void extractEquationData(double complete[], double equationData[])
        throws DimensionMismatchException
    {
        if(equationData.length != dimension)
        {
            throw new DimensionMismatchException(equationData.length, dimension);
        } else
        {
            System.arraycopy(complete, firstIndex, equationData, 0, dimension);
            return;
        }
    }

    public void insertEquationData(double equationData[], double complete[])
        throws DimensionMismatchException
    {
        if(equationData.length != dimension)
        {
            throw new DimensionMismatchException(equationData.length, dimension);
        } else
        {
            System.arraycopy(equationData, 0, complete, firstIndex, dimension);
            return;
        }
    }

    private static final long serialVersionUID = 0x132de4dL;
    private final int firstIndex;
    private final int dimension;
}
