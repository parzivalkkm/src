// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalCategoryToolTipGenerator.java

package org.jfree.chart.labels;

import java.text.DateFormat;
import java.text.NumberFormat;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.IntervalCategoryDataset;

// Referenced classes of package org.jfree.chart.labels:
//            StandardCategoryToolTipGenerator

public class IntervalCategoryToolTipGenerator extends StandardCategoryToolTipGenerator
{

    public IntervalCategoryToolTipGenerator()
    {
        super("({0}, {1}) = {3} - {4}", NumberFormat.getInstance());
    }

    public IntervalCategoryToolTipGenerator(String labelFormat, NumberFormat formatter)
    {
        super(labelFormat, formatter);
    }

    public IntervalCategoryToolTipGenerator(String labelFormat, DateFormat formatter)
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

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof IntervalCategoryToolTipGenerator))
            return false;
        else
            return super.equals(obj);
    }

    private static final long serialVersionUID = 0xca847697dbee5383L;
    public static final String DEFAULT_TOOL_TIP_FORMAT_STRING = "({0}, {1}) = {3} - {4}";
}
