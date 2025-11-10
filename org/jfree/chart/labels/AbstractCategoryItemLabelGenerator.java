// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCategoryItemLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.*;
import org.jfree.chart.HashUtilities;
import org.jfree.data.DataUtilities;
import org.jfree.data.category.CategoryDataset;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

public abstract class AbstractCategoryItemLabelGenerator
    implements PublicCloneable, Cloneable, Serializable
{

    protected AbstractCategoryItemLabelGenerator(String labelFormat, NumberFormat formatter)
    {
        this(labelFormat, formatter, NumberFormat.getPercentInstance());
    }

    protected AbstractCategoryItemLabelGenerator(String labelFormat, NumberFormat formatter, NumberFormat percentFormatter)
    {
        if(labelFormat == null)
            throw new IllegalArgumentException("Null 'labelFormat' argument.");
        if(formatter == null)
            throw new IllegalArgumentException("Null 'formatter' argument.");
        if(percentFormatter == null)
        {
            throw new IllegalArgumentException("Null 'percentFormatter' argument.");
        } else
        {
            this.labelFormat = labelFormat;
            numberFormat = formatter;
            percentFormat = percentFormatter;
            dateFormat = null;
            nullValueString = "-";
            return;
        }
    }

    protected AbstractCategoryItemLabelGenerator(String labelFormat, DateFormat formatter)
    {
        if(labelFormat == null)
            throw new IllegalArgumentException("Null 'labelFormat' argument.");
        if(formatter == null)
        {
            throw new IllegalArgumentException("Null 'formatter' argument.");
        } else
        {
            this.labelFormat = labelFormat;
            numberFormat = null;
            percentFormat = NumberFormat.getPercentInstance();
            dateFormat = formatter;
            nullValueString = "-";
            return;
        }
    }

    public String generateRowLabel(CategoryDataset dataset, int row)
    {
        return dataset.getRowKey(row).toString();
    }

    public String generateColumnLabel(CategoryDataset dataset, int column)
    {
        return dataset.getColumnKey(column).toString();
    }

    public String getLabelFormat()
    {
        return labelFormat;
    }

    public NumberFormat getNumberFormat()
    {
        return numberFormat;
    }

    public DateFormat getDateFormat()
    {
        return dateFormat;
    }

    protected String generateLabelString(CategoryDataset dataset, int row, int column)
    {
        if(dataset == null)
        {
            throw new IllegalArgumentException("Null 'dataset' argument.");
        } else
        {
            String result = null;
            Object items[] = createItemArray(dataset, row, column);
            result = MessageFormat.format(labelFormat, items);
            return result;
        }
    }

    protected Object[] createItemArray(CategoryDataset dataset, int row, int column)
    {
        Object result[] = new Object[4];
        result[0] = dataset.getRowKey(row).toString();
        result[1] = dataset.getColumnKey(column).toString();
        Number value = dataset.getValue(row, column);
        if(value != null)
        {
            if(numberFormat != null)
                result[2] = numberFormat.format(value);
            else
            if(dateFormat != null)
                result[2] = dateFormat.format(value);
        } else
        {
            result[2] = nullValueString;
        }
        if(value != null)
        {
            double total = DataUtilities.calculateColumnTotal(dataset, column);
            double percent = value.doubleValue() / total;
            result[3] = percentFormat.format(percent);
        }
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof AbstractCategoryItemLabelGenerator))
            return false;
        AbstractCategoryItemLabelGenerator that = (AbstractCategoryItemLabelGenerator)obj;
        if(!labelFormat.equals(that.labelFormat))
            return false;
        if(!ObjectUtilities.equal(dateFormat, that.dateFormat))
            return false;
        return ObjectUtilities.equal(numberFormat, that.numberFormat);
    }

    public int hashCode()
    {
        int result = 127;
        result = HashUtilities.hashCode(result, labelFormat);
        result = HashUtilities.hashCode(result, nullValueString);
        result = HashUtilities.hashCode(result, dateFormat);
        result = HashUtilities.hashCode(result, numberFormat);
        result = HashUtilities.hashCode(result, percentFormat);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        AbstractCategoryItemLabelGenerator clone = (AbstractCategoryItemLabelGenerator)super.clone();
        if(numberFormat != null)
            clone.numberFormat = (NumberFormat)numberFormat.clone();
        if(dateFormat != null)
            clone.dateFormat = (DateFormat)dateFormat.clone();
        return clone;
    }

    private static final long serialVersionUID = 0x9d5935e968f1b8f3L;
    private String labelFormat;
    private String nullValueString;
    private NumberFormat numberFormat;
    private DateFormat dateFormat;
    private NumberFormat percentFormat;
}
