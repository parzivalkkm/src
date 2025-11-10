// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryItemEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.Serializable;
import org.jfree.data.category.CategoryDataset;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class CategoryItemEntity extends ChartEntity
    implements Cloneable, Serializable
{

    /**
     * @deprecated Method CategoryItemEntity is deprecated
     */

    public CategoryItemEntity(Shape area, String toolTipText, String urlText, CategoryDataset dataset, int series, Object category, int categoryIndex)
    {
        super(area, toolTipText, urlText);
        if(dataset == null)
        {
            throw new IllegalArgumentException("Null 'dataset' argument.");
        } else
        {
            this.dataset = dataset;
            this.series = series;
            this.category = category;
            this.categoryIndex = categoryIndex;
            rowKey = dataset.getRowKey(series);
            columnKey = dataset.getColumnKey(categoryIndex);
            return;
        }
    }

    public CategoryItemEntity(Shape area, String toolTipText, String urlText, CategoryDataset dataset, Comparable rowKey, Comparable columnKey)
    {
        super(area, toolTipText, urlText);
        if(dataset == null)
        {
            throw new IllegalArgumentException("Null 'dataset' argument.");
        } else
        {
            this.dataset = dataset;
            this.rowKey = rowKey;
            this.columnKey = columnKey;
            series = dataset.getRowIndex(rowKey);
            category = columnKey;
            categoryIndex = dataset.getColumnIndex(columnKey);
            return;
        }
    }

    public CategoryDataset getDataset()
    {
        return dataset;
    }

    public void setDataset(CategoryDataset dataset)
    {
        if(dataset == null)
        {
            throw new IllegalArgumentException("Null 'dataset' argument.");
        } else
        {
            this.dataset = dataset;
            return;
        }
    }

    public Comparable getRowKey()
    {
        return rowKey;
    }

    public void setRowKey(Comparable rowKey)
    {
        this.rowKey = rowKey;
        series = dataset.getRowIndex(rowKey);
    }

    public Comparable getColumnKey()
    {
        return columnKey;
    }

    public void setColumnKey(Comparable columnKey)
    {
        this.columnKey = columnKey;
        category = columnKey;
        categoryIndex = dataset.getColumnIndex(columnKey);
    }

    /**
     * @deprecated Method getSeries is deprecated
     */

    public int getSeries()
    {
        return series;
    }

    /**
     * @deprecated Method setSeries is deprecated
     */

    public void setSeries(int series)
    {
        this.series = series;
    }

    /**
     * @deprecated Method getCategory is deprecated
     */

    public Object getCategory()
    {
        return category;
    }

    /**
     * @deprecated Method setCategory is deprecated
     */

    public void setCategory(Object category)
    {
        this.category = category;
    }

    /**
     * @deprecated Method getCategoryIndex is deprecated
     */

    public int getCategoryIndex()
    {
        return categoryIndex;
    }

    /**
     * @deprecated Method setCategoryIndex is deprecated
     */

    public void setCategoryIndex(int index)
    {
        categoryIndex = index;
    }

    public String toString()
    {
        return "CategoryItemEntity: rowKey=" + rowKey + ", columnKey=" + columnKey + ", dataset=" + dataset;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof CategoryItemEntity))
            return false;
        CategoryItemEntity that = (CategoryItemEntity)obj;
        if(!rowKey.equals(that.rowKey))
            return false;
        if(!columnKey.equals(that.columnKey))
            return false;
        if(!ObjectUtilities.equal(dataset, that.dataset))
            return false;
        if(categoryIndex != that.categoryIndex)
            return false;
        if(series != that.series)
            return false;
        if(!ObjectUtilities.equal(category, that.category))
            return false;
        else
            return super.equals(obj);
    }

    private static final long serialVersionUID = 0x87db457c71c9c2bbL;
    private CategoryDataset dataset;
    /**
     * @deprecated Field series is deprecated
     */
    private int series;
    /**
     * @deprecated Field category is deprecated
     */
    private Object category;
    /**
     * @deprecated Field categoryIndex is deprecated
     */
    private int categoryIndex;
    private Comparable rowKey;
    private Comparable columnKey;
}
