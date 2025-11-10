// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultIntervalCategoryDataset.java

package org.jfree.data.category;

import java.util.*;
import org.jfree.chart.util.ResourceBundleWrapper;
import org.jfree.data.DataUtilities;
import org.jfree.data.UnknownKeyException;
import org.jfree.data.general.AbstractSeriesDataset;

// Referenced classes of package org.jfree.data.category:
//            IntervalCategoryDataset

public class DefaultIntervalCategoryDataset extends AbstractSeriesDataset
    implements IntervalCategoryDataset
{

    public DefaultIntervalCategoryDataset(double starts[][], double ends[][])
    {
        this(DataUtilities.createNumberArray2D(starts), DataUtilities.createNumberArray2D(ends));
    }

    public DefaultIntervalCategoryDataset(Number starts[][], Number ends[][])
    {
        this(null, null, starts, ends);
    }

    public DefaultIntervalCategoryDataset(String seriesNames[], Number starts[][], Number ends[][])
    {
        this(((Comparable []) (seriesNames)), null, starts, ends);
    }

    public DefaultIntervalCategoryDataset(Comparable seriesKeys[], Comparable categoryKeys[], Number starts[][], Number ends[][])
    {
        startData = starts;
        endData = ends;
        if(starts != null && ends != null)
        {
            String baseName = "org.jfree.data.resources.DataPackageResources";
            ResourceBundle resources = ResourceBundleWrapper.getBundle(baseName);
            int seriesCount = starts.length;
            if(seriesCount != ends.length)
            {
                String errMsg = "DefaultIntervalCategoryDataset: the number of series in the start value dataset does not match the number of series in the end value dataset.";
                throw new IllegalArgumentException(errMsg);
            }
            if(seriesCount > 0)
            {
                if(seriesKeys != null)
                {
                    if(seriesKeys.length != seriesCount)
                        throw new IllegalArgumentException("The number of series keys does not match the number of series in the data.");
                    this.seriesKeys = seriesKeys;
                } else
                {
                    String prefix = resources.getString("series.default-prefix") + " ";
                    this.seriesKeys = generateKeys(seriesCount, prefix);
                }
                int categoryCount = starts[0].length;
                if(categoryCount != ends[0].length)
                {
                    String errMsg = "DefaultIntervalCategoryDataset: the number of categories in the start value dataset does not match the number of categories in the end value dataset.";
                    throw new IllegalArgumentException(errMsg);
                }
                if(categoryKeys != null)
                {
                    if(categoryKeys.length != categoryCount)
                        throw new IllegalArgumentException("The number of category keys does not match the number of categories in the data.");
                    this.categoryKeys = categoryKeys;
                } else
                {
                    String prefix = resources.getString("categories.default-prefix") + " ";
                    this.categoryKeys = generateKeys(categoryCount, prefix);
                }
            } else
            {
                this.seriesKeys = new Comparable[0];
                this.categoryKeys = new Comparable[0];
            }
        }
    }

    public int getSeriesCount()
    {
        int result = 0;
        if(startData != null)
            result = startData.length;
        return result;
    }

    public int getSeriesIndex(Comparable seriesKey)
    {
        int result = -1;
        int i = 0;
        do
        {
            if(i >= seriesKeys.length)
                break;
            if(seriesKey.equals(seriesKeys[i]))
            {
                result = i;
                break;
            }
            i++;
        } while(true);
        return result;
    }

    public Comparable getSeriesKey(int series)
    {
        if(series >= getSeriesCount() || series < 0)
            throw new IllegalArgumentException("No such series : " + series);
        else
            return seriesKeys[series];
    }

    public void setSeriesKeys(Comparable seriesKeys[])
    {
        if(seriesKeys == null)
            throw new IllegalArgumentException("Null 'seriesKeys' argument.");
        if(seriesKeys.length != getSeriesCount())
        {
            throw new IllegalArgumentException("The number of series keys does not match the data.");
        } else
        {
            this.seriesKeys = seriesKeys;
            fireDatasetChanged();
            return;
        }
    }

    public int getCategoryCount()
    {
        int result = 0;
        if(startData != null && getSeriesCount() > 0)
            result = startData[0].length;
        return result;
    }

    public List getColumnKeys()
    {
        if(categoryKeys == null)
            return new ArrayList();
        else
            return Collections.unmodifiableList(Arrays.asList(categoryKeys));
    }

    public void setCategoryKeys(Comparable categoryKeys[])
    {
        if(categoryKeys == null)
            throw new IllegalArgumentException("Null 'categoryKeys' argument.");
        if(categoryKeys.length != getCategoryCount())
            throw new IllegalArgumentException("The number of categories does not match the data.");
        for(int i = 0; i < categoryKeys.length; i++)
            if(categoryKeys[i] == null)
                throw new IllegalArgumentException("DefaultIntervalCategoryDataset.setCategoryKeys(): null category not permitted.");

        this.categoryKeys = categoryKeys;
        fireDatasetChanged();
    }

    public Number getValue(Comparable series, Comparable category)
    {
        int seriesIndex = getSeriesIndex(series);
        if(seriesIndex < 0)
            throw new UnknownKeyException("Unknown 'series' key.");
        int itemIndex = getColumnIndex(category);
        if(itemIndex < 0)
            throw new UnknownKeyException("Unknown 'category' key.");
        else
            return getValue(seriesIndex, itemIndex);
    }

    public Number getValue(int series, int category)
    {
        return getEndValue(series, category);
    }

    public Number getStartValue(Comparable series, Comparable category)
    {
        int seriesIndex = getSeriesIndex(series);
        if(seriesIndex < 0)
            throw new UnknownKeyException("Unknown 'series' key.");
        int itemIndex = getColumnIndex(category);
        if(itemIndex < 0)
            throw new UnknownKeyException("Unknown 'category' key.");
        else
            return getStartValue(seriesIndex, itemIndex);
    }

    public Number getStartValue(int series, int category)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.getValue(): series index out of range.");
        if(category < 0 || category >= getCategoryCount())
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.getValue(): category index out of range.");
        else
            return startData[series][category];
    }

    public Number getEndValue(Comparable series, Comparable category)
    {
        int seriesIndex = getSeriesIndex(series);
        if(seriesIndex < 0)
            throw new UnknownKeyException("Unknown 'series' key.");
        int itemIndex = getColumnIndex(category);
        if(itemIndex < 0)
            throw new UnknownKeyException("Unknown 'category' key.");
        else
            return getEndValue(seriesIndex, itemIndex);
    }

    public Number getEndValue(int series, int category)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.getValue(): series index out of range.");
        if(category < 0 || category >= getCategoryCount())
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.getValue(): category index out of range.");
        else
            return endData[series][category];
    }

    public void setStartValue(int series, Comparable category, Number value)
    {
        if(series < 0 || series > getSeriesCount() - 1)
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.setValue: series outside valid range.");
        int categoryIndex = getCategoryIndex(category);
        if(categoryIndex < 0)
        {
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.setValue: unrecognised category.");
        } else
        {
            startData[series][categoryIndex] = value;
            fireDatasetChanged();
            return;
        }
    }

    public void setEndValue(int series, Comparable category, Number value)
    {
        if(series < 0 || series > getSeriesCount() - 1)
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.setValue: series outside valid range.");
        int categoryIndex = getCategoryIndex(category);
        if(categoryIndex < 0)
        {
            throw new IllegalArgumentException("DefaultIntervalCategoryDataset.setValue: unrecognised category.");
        } else
        {
            endData[series][categoryIndex] = value;
            fireDatasetChanged();
            return;
        }
    }

    public int getCategoryIndex(Comparable category)
    {
        int result = -1;
        int i = 0;
        do
        {
            if(i >= categoryKeys.length)
                break;
            if(category.equals(categoryKeys[i]))
            {
                result = i;
                break;
            }
            i++;
        } while(true);
        return result;
    }

    private Comparable[] generateKeys(int count, String prefix)
    {
        Comparable result[] = new Comparable[count];
        for(int i = 0; i < count; i++)
        {
            String name = prefix + (i + 1);
            result[i] = name;
        }

        return result;
    }

    public Comparable getColumnKey(int column)
    {
        return categoryKeys[column];
    }

    public int getColumnIndex(Comparable columnKey)
    {
        if(columnKey == null)
            throw new IllegalArgumentException("Null 'columnKey' argument.");
        else
            return getCategoryIndex(columnKey);
    }

    public int getRowIndex(Comparable rowKey)
    {
        return getSeriesIndex(rowKey);
    }

    public List getRowKeys()
    {
        if(seriesKeys == null)
            return new ArrayList();
        else
            return Collections.unmodifiableList(Arrays.asList(seriesKeys));
    }

    public Comparable getRowKey(int row)
    {
        if(row >= getRowCount() || row < 0)
            throw new IllegalArgumentException("The 'row' argument is out of bounds.");
        else
            return seriesKeys[row];
    }

    public int getColumnCount()
    {
        return categoryKeys.length;
    }

    public int getRowCount()
    {
        return seriesKeys.length;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DefaultIntervalCategoryDataset))
            return false;
        DefaultIntervalCategoryDataset that = (DefaultIntervalCategoryDataset)obj;
        if(!Arrays.equals(seriesKeys, that.seriesKeys))
            return false;
        if(!Arrays.equals(categoryKeys, that.categoryKeys))
            return false;
        if(!equal(startData, that.startData))
            return false;
        return equal(endData, that.endData);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultIntervalCategoryDataset clone = (DefaultIntervalCategoryDataset)super.clone();
        clone.categoryKeys = (Comparable[])(Comparable[])categoryKeys.clone();
        clone.seriesKeys = (Comparable[])(Comparable[])seriesKeys.clone();
        clone.startData = clone(startData);
        clone.endData = clone(endData);
        return clone;
    }

    private static boolean equal(Number array1[][], Number array2[][])
    {
        if(array1 == null)
            return array2 == null;
        if(array2 == null)
            return false;
        if(array1.length != array2.length)
            return false;
        for(int i = 0; i < array1.length; i++)
            if(!Arrays.equals(array1[i], array2[i]))
                return false;

        return true;
    }

    private static Number[][] clone(Number array[][])
    {
        if(array == null)
            throw new IllegalArgumentException("Null 'array' argument.");
        Number result[][] = new Number[array.length][];
        for(int i = 0; i < array.length; i++)
        {
            Number child[] = array[i];
            Number copychild[] = new Number[child.length];
            System.arraycopy(child, 0, copychild, 0, child.length);
            result[i] = copychild;
        }

        return result;
    }

    /**
     * @deprecated Method getSeries is deprecated
     */

    public List getSeries()
    {
        if(seriesKeys == null)
            return new ArrayList();
        else
            return Collections.unmodifiableList(Arrays.asList(seriesKeys));
    }

    /**
     * @deprecated Method getCategories is deprecated
     */

    public List getCategories()
    {
        return getColumnKeys();
    }

    /**
     * @deprecated Method getItemCount is deprecated
     */

    public int getItemCount()
    {
        return categoryKeys.length;
    }

    private Comparable seriesKeys[];
    private Comparable categoryKeys[];
    private Number startData[][];
    private Number endData[][];
}
