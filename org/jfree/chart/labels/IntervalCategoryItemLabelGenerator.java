// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalCategoryItemLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.NumberFormat;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.IntervalCategoryDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            StandardCategoryItemLabelGenerator, CategoryItemLabelGenerator

public class IntervalCategoryItemLabelGenerator extends StandardCategoryItemLabelGenerator
    implements CategoryItemLabelGenerator, PublicCloneable, Cloneable, Serializable
{

    public IntervalCategoryItemLabelGenerator()
    {
        super("({0}, {1}) = {3} - {4}", NumberFormat.getInstance());
    }

    public IntervalCategoryItemLabelGenerator(String labelFormat, NumberFormat formatter)
    {
        super(labelFormat, formatter);
    }

    public IntervalCategoryItemLabelGenerator(String labelFormat, DateFormat formatter)
    {
        super(labelFormat, formatter);
    }

    protected Object[] createItemArray(CategoryDataset dataset, int row, int column)
    {
        Object result[] = new Object[5];
        result[0] = dataset.getRowKey(row).toString();
        result[1] = dataset.getColumnKey(column).toString();
        Number value = dataset.getValue(row, column);
        if(getNumberFormat() != null)
            result[2] = getNumberFormat().format(value);
        else
        if(getDateFormat() != null)
            result[2] = getDateFormat().format(value);
        if(dataset instanceof IntervalCategoryDataset)
        {
            IntervalCategoryDataset icd = (IntervalCategoryDataset)dataset;
            Number start = icd.getStartValue(row, column);
            Number end = icd.getEndValue(row, column);
            if(getNumberFormat() != null)
            {
                result[3] = getNumberFormat().format(start);
                result[4] = getNumberFormat().format(end);
            } else
            if(getDateFormat() != null)
            {
                result[3] = getDateFormat().format(start);
                result[4] = getDateFormat().format(end);
            }
        }
        return result;
    }

    private static final long serialVersionUID = 0x462dc025e5ead581L;
    public static final String DEFAULT_LABEL_FORMAT_STRING = "({0}, {1}) = {3} - {4}";
}
