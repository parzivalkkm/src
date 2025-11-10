// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardCategorySeriesLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.MessageFormat;
import org.jfree.chart.HashUtilities;
import org.jfree.data.category.CategoryDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            CategorySeriesLabelGenerator

public class StandardCategorySeriesLabelGenerator
    implements CategorySeriesLabelGenerator, Cloneable, PublicCloneable, Serializable
{

    public StandardCategorySeriesLabelGenerator()
    {
        this("{0}");
    }

    public StandardCategorySeriesLabelGenerator(String format)
    {
        if(format == null)
        {
            throw new IllegalArgumentException("Null 'format' argument.");
        } else
        {
            formatPattern = format;
            return;
        }
    }

    public String generateLabel(CategoryDataset dataset, int series)
    {
        if(dataset == null)
        {
            throw new IllegalArgumentException("Null 'dataset' argument.");
        } else
        {
            String label = MessageFormat.format(formatPattern, createItemArray(dataset, series));
            return label;
        }
    }

    protected Object[] createItemArray(CategoryDataset dataset, int series)
    {
        Object result[] = new Object[1];
        result[0] = dataset.getRowKey(series).toString();
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardCategorySeriesLabelGenerator))
            return false;
        StandardCategorySeriesLabelGenerator that = (StandardCategorySeriesLabelGenerator)obj;
        return formatPattern.equals(that.formatPattern);
    }

    public int hashCode()
    {
        int result = 127;
        result = HashUtilities.hashCode(result, formatPattern);
        return result;
    }

    private static final long serialVersionUID = 0x4043c3c4b75701d4L;
    public static final String DEFAULT_LABEL_FORMAT = "{0}";
    private String formatPattern;
}
