// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonGridContourDataset.java

package org.jfree.data.contour;

import org.jfree.data.Range;

// Referenced classes of package org.jfree.data.contour:
//            DefaultContourDataset

/**
 * @deprecated Class NonGridContourDataset is deprecated
 */

public class NonGridContourDataset extends DefaultContourDataset
{

    public NonGridContourDataset()
    {
    }

    public NonGridContourDataset(String seriesName, Object xData[], Object yData[], Object zData[])
    {
        super(seriesName, xData, yData, zData);
        buildGrid(50, 50, 4);
    }

    public NonGridContourDataset(String seriesName, Object xData[], Object yData[], Object zData[], int numX, int numY, int power)
    {
        super(seriesName, xData, yData, zData);
        buildGrid(numX, numY, power);
    }

    protected void buildGrid(int numX, int numY, int power)
    {
        int numValues = numX * numY;
        double xGrid[] = new double[numValues];
        double yGrid[] = new double[numValues];
        double zGrid[] = new double[numValues];
        double xMin = 1E+020D;
        for(int k = 0; k < xValues.length; k++)
            xMin = Math.min(xMin, xValues[k].doubleValue());

        double xMax = -1E+020D;
        for(int k = 0; k < xValues.length; k++)
            xMax = Math.max(xMax, xValues[k].doubleValue());

        double yMin = 1E+020D;
        for(int k = 0; k < yValues.length; k++)
            yMin = Math.min(yMin, yValues[k].doubleValue());

        double yMax = -1E+020D;
        for(int k = 0; k < yValues.length; k++)
            yMax = Math.max(yMax, yValues[k].doubleValue());

        Range xRange = new Range(xMin, xMax);
        Range yRange = new Range(yMin, yMax);
        xRange.getLength();
        yRange.getLength();
        double dxGrid = xRange.getLength() / (double)(numX - 1);
        double dyGrid = yRange.getLength() / (double)(numY - 1);
        double x = 0.0D;
        for(int i = 0; i < numX; i++)
        {
            if(i == 0)
                x = xMin;
            else
                x += dxGrid;
            double y = 0.0D;
            for(int j = 0; j < numY; j++)
            {
                int k = numY * i + j;
                xGrid[k] = x;
                if(j == 0)
                    y = yMin;
                else
                    y += dyGrid;
                yGrid[k] = y;
            }

        }

        for(int kGrid = 0; kGrid < xGrid.length; kGrid++)
        {
            double dTotal = 0.0D;
            zGrid[kGrid] = 0.0D;
            for(int k = 0; k < xValues.length; k++)
            {
                double xPt = xValues[k].doubleValue();
                double yPt = yValues[k].doubleValue();
                double d = distance(xPt, yPt, xGrid[kGrid], yGrid[kGrid]);
                if(power != 1)
                    d = Math.pow(d, power);
                d = Math.sqrt(d);
                if(d > 0.0D)
                    d = 1.0D / d;
                else
                    d = 1E+020D;
                if(zValues[k] != null)
                    zGrid[kGrid] += zValues[k].doubleValue() * d;
                dTotal += d;
            }

            zGrid[kGrid] = zGrid[kGrid] / dTotal;
        }

        initialize(formObjectArray(xGrid), formObjectArray(yGrid), formObjectArray(zGrid));
    }

    protected double distance(double xDataPt, double yDataPt, double xGrdPt, double yGrdPt)
    {
        double dx = xDataPt - xGrdPt;
        double dy = yDataPt - yGrdPt;
        return Math.sqrt(dx * dx + dy * dy);
    }

    static final int DEFAULT_NUM_X = 50;
    static final int DEFAULT_NUM_Y = 50;
    static final int DEFAULT_POWER = 4;
}
