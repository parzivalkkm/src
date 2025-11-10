// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultStatisticalCategoryDataset.java

package org.jfree.data.statistics;

import java.util.List;
import org.jfree.data.*;
import org.jfree.data.general.AbstractDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.statistics:
//            MeanAndStandardDeviation, StatisticalCategoryDataset

public class DefaultStatisticalCategoryDataset extends AbstractDataset
    implements StatisticalCategoryDataset, RangeInfo, PublicCloneable
{

    public DefaultStatisticalCategoryDataset()
    {
        data = new KeyedObjects2D();
        minimumRangeValue = (0.0D / 0.0D);
        minimumRangeValueRow = -1;
        minimumRangeValueColumn = -1;
        maximumRangeValue = (0.0D / 0.0D);
        maximumRangeValueRow = -1;
        maximumRangeValueColumn = -1;
        minimumRangeValueIncStdDev = (0.0D / 0.0D);
        minimumRangeValueIncStdDevRow = -1;
        minimumRangeValueIncStdDevColumn = -1;
        maximumRangeValueIncStdDev = (0.0D / 0.0D);
        maximumRangeValueIncStdDevRow = -1;
        maximumRangeValueIncStdDevColumn = -1;
    }

    public Number getMeanValue(int row, int column)
    {
        Number result = null;
        MeanAndStandardDeviation masd = (MeanAndStandardDeviation)data.getObject(row, column);
        if(masd != null)
            result = masd.getMean();
        return result;
    }

    public Number getValue(int row, int column)
    {
        return getMeanValue(row, column);
    }

    public Number getValue(Comparable rowKey, Comparable columnKey)
    {
        return getMeanValue(rowKey, columnKey);
    }

    public Number getMeanValue(Comparable rowKey, Comparable columnKey)
    {
        Number result = null;
        MeanAndStandardDeviation masd = (MeanAndStandardDeviation)data.getObject(rowKey, columnKey);
        if(masd != null)
            result = masd.getMean();
        return result;
    }

    public Number getStdDevValue(int row, int column)
    {
        Number result = null;
        MeanAndStandardDeviation masd = (MeanAndStandardDeviation)data.getObject(row, column);
        if(masd != null)
            result = masd.getStandardDeviation();
        return result;
    }

    public Number getStdDevValue(Comparable rowKey, Comparable columnKey)
    {
        Number result = null;
        MeanAndStandardDeviation masd = (MeanAndStandardDeviation)data.getObject(rowKey, columnKey);
        if(masd != null)
            result = masd.getStandardDeviation();
        return result;
    }

    public int getColumnIndex(Comparable key)
    {
        return data.getColumnIndex(key);
    }

    public Comparable getColumnKey(int column)
    {
        return data.getColumnKey(column);
    }

    public List getColumnKeys()
    {
        return data.getColumnKeys();
    }

    public int getRowIndex(Comparable key)
    {
        return data.getRowIndex(key);
    }

    public Comparable getRowKey(int row)
    {
        return data.getRowKey(row);
    }

    public List getRowKeys()
    {
        return data.getRowKeys();
    }

    public int getRowCount()
    {
        return data.getRowCount();
    }

    public int getColumnCount()
    {
        return data.getColumnCount();
    }

    public void add(double mean, double standardDeviation, Comparable rowKey, Comparable columnKey)
    {
        add(((Number) (new Double(mean))), ((Number) (new Double(standardDeviation))), rowKey, columnKey);
    }

    public void add(Number mean, Number standardDeviation, Comparable rowKey, Comparable columnKey)
    {
        MeanAndStandardDeviation item = new MeanAndStandardDeviation(mean, standardDeviation);
        data.addObject(item, rowKey, columnKey);
        double m = (0.0D / 0.0D);
        double sd = (0.0D / 0.0D);
        if(mean != null)
            m = mean.doubleValue();
        if(standardDeviation != null)
            sd = standardDeviation.doubleValue();
        int r = data.getColumnIndex(columnKey);
        int c = data.getRowIndex(rowKey);
        if(r == maximumRangeValueRow && c == maximumRangeValueColumn || r == maximumRangeValueIncStdDevRow && c == maximumRangeValueIncStdDevColumn || r == minimumRangeValueRow && c == minimumRangeValueColumn || r == minimumRangeValueIncStdDevRow && c == minimumRangeValueIncStdDevColumn)
        {
            updateBounds();
        } else
        {
            if(!Double.isNaN(m) && (Double.isNaN(maximumRangeValue) || m > maximumRangeValue))
            {
                maximumRangeValue = m;
                maximumRangeValueRow = r;
                maximumRangeValueColumn = c;
            }
            if(!Double.isNaN(m + sd) && (Double.isNaN(maximumRangeValueIncStdDev) || m + sd > maximumRangeValueIncStdDev))
            {
                maximumRangeValueIncStdDev = m + sd;
                maximumRangeValueIncStdDevRow = r;
                maximumRangeValueIncStdDevColumn = c;
            }
            if(!Double.isNaN(m) && (Double.isNaN(minimumRangeValue) || m < minimumRangeValue))
            {
                minimumRangeValue = m;
                minimumRangeValueRow = r;
                minimumRangeValueColumn = c;
            }
            if(!Double.isNaN(m - sd) && (Double.isNaN(minimumRangeValueIncStdDev) || m - sd < minimumRangeValueIncStdDev))
            {
                minimumRangeValueIncStdDev = m - sd;
                minimumRangeValueIncStdDevRow = r;
                minimumRangeValueIncStdDevColumn = c;
            }
        }
        fireDatasetChanged();
    }

    public void remove(Comparable rowKey, Comparable columnKey)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        data.removeObject(rowKey, columnKey);
        if(r == maximumRangeValueRow && c == maximumRangeValueColumn || r == maximumRangeValueIncStdDevRow && c == maximumRangeValueIncStdDevColumn || r == minimumRangeValueRow && c == minimumRangeValueColumn || r == minimumRangeValueIncStdDevRow && c == minimumRangeValueIncStdDevColumn)
            updateBounds();
        fireDatasetChanged();
    }

    public void removeRow(int rowIndex)
    {
        data.removeRow(rowIndex);
        updateBounds();
        fireDatasetChanged();
    }

    public void removeRow(Comparable rowKey)
    {
        data.removeRow(rowKey);
        updateBounds();
        fireDatasetChanged();
    }

    public void removeColumn(int columnIndex)
    {
        data.removeColumn(columnIndex);
        updateBounds();
        fireDatasetChanged();
    }

    public void removeColumn(Comparable columnKey)
    {
        data.removeColumn(columnKey);
        updateBounds();
        fireDatasetChanged();
    }

    public void clear()
    {
        data.clear();
        updateBounds();
        fireDatasetChanged();
    }

    private void updateBounds()
    {
        maximumRangeValue = (0.0D / 0.0D);
        maximumRangeValueRow = -1;
        maximumRangeValueColumn = -1;
        minimumRangeValue = (0.0D / 0.0D);
        minimumRangeValueRow = -1;
        minimumRangeValueColumn = -1;
        maximumRangeValueIncStdDev = (0.0D / 0.0D);
        maximumRangeValueIncStdDevRow = -1;
        maximumRangeValueIncStdDevColumn = -1;
        minimumRangeValueIncStdDev = (0.0D / 0.0D);
        minimumRangeValueIncStdDevRow = -1;
        minimumRangeValueIncStdDevColumn = -1;
        int rowCount = data.getRowCount();
        int columnCount = data.getColumnCount();
        for(int r = 0; r < rowCount; r++)
        {
            for(int c = 0; c < columnCount; c++)
            {
                MeanAndStandardDeviation masd = (MeanAndStandardDeviation)data.getObject(r, c);
                if(masd == null)
                    continue;
                double m = masd.getMeanValue();
                double sd = masd.getStandardDeviationValue();
                if(Double.isNaN(m))
                    continue;
                if(Double.isNaN(maximumRangeValue))
                {
                    maximumRangeValue = m;
                    maximumRangeValueRow = r;
                    maximumRangeValueColumn = c;
                } else
                if(m > maximumRangeValue)
                {
                    maximumRangeValue = m;
                    maximumRangeValueRow = r;
                    maximumRangeValueColumn = c;
                }
                if(Double.isNaN(minimumRangeValue))
                {
                    minimumRangeValue = m;
                    minimumRangeValueRow = r;
                    minimumRangeValueColumn = c;
                } else
                if(m < minimumRangeValue)
                {
                    minimumRangeValue = m;
                    minimumRangeValueRow = r;
                    minimumRangeValueColumn = c;
                }
                if(Double.isNaN(sd))
                    continue;
                if(Double.isNaN(maximumRangeValueIncStdDev))
                {
                    maximumRangeValueIncStdDev = m + sd;
                    maximumRangeValueIncStdDevRow = r;
                    maximumRangeValueIncStdDevColumn = c;
                } else
                if(m + sd > maximumRangeValueIncStdDev)
                {
                    maximumRangeValueIncStdDev = m + sd;
                    maximumRangeValueIncStdDevRow = r;
                    maximumRangeValueIncStdDevColumn = c;
                }
                if(Double.isNaN(minimumRangeValueIncStdDev))
                {
                    minimumRangeValueIncStdDev = m - sd;
                    minimumRangeValueIncStdDevRow = r;
                    minimumRangeValueIncStdDevColumn = c;
                    continue;
                }
                if(m - sd < minimumRangeValueIncStdDev)
                {
                    minimumRangeValueIncStdDev = m - sd;
                    minimumRangeValueIncStdDevRow = r;
                    minimumRangeValueIncStdDevColumn = c;
                }
            }

        }

    }

    public double getRangeLowerBound(boolean includeInterval)
    {
        if(includeInterval && !Double.isNaN(minimumRangeValueIncStdDev))
            return minimumRangeValueIncStdDev;
        else
            return minimumRangeValue;
    }

    public double getRangeUpperBound(boolean includeInterval)
    {
        if(includeInterval && !Double.isNaN(maximumRangeValueIncStdDev))
            return maximumRangeValueIncStdDev;
        else
            return maximumRangeValue;
    }

    public Range getRangeBounds(boolean includeInterval)
    {
        double lower = getRangeLowerBound(includeInterval);
        double upper = getRangeUpperBound(includeInterval);
        if(Double.isNaN(lower) && Double.isNaN(upper))
            return null;
        else
            return new Range(lower, upper);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DefaultStatisticalCategoryDataset))
            return false;
        DefaultStatisticalCategoryDataset that = (DefaultStatisticalCategoryDataset)obj;
        return data.equals(that.data);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultStatisticalCategoryDataset clone = (DefaultStatisticalCategoryDataset)super.clone();
        clone.data = (KeyedObjects2D)data.clone();
        return clone;
    }

    private KeyedObjects2D data;
    private double minimumRangeValue;
    private int minimumRangeValueRow;
    private int minimumRangeValueColumn;
    private double minimumRangeValueIncStdDev;
    private int minimumRangeValueIncStdDevRow;
    private int minimumRangeValueIncStdDevColumn;
    private double maximumRangeValue;
    private int maximumRangeValueRow;
    private int maximumRangeValueColumn;
    private double maximumRangeValueIncStdDev;
    private int maximumRangeValueIncStdDevRow;
    private int maximumRangeValueIncStdDevColumn;
}
