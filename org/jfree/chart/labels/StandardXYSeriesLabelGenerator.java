// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardXYSeriesLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.MessageFormat;
import org.jfree.chart.HashUtilities;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            XYSeriesLabelGenerator

public class StandardXYSeriesLabelGenerator
    implements XYSeriesLabelGenerator, Cloneable, PublicCloneable, Serializable
{

    public StandardXYSeriesLabelGenerator()
    {
        this("{0}");
    }

    public StandardXYSeriesLabelGenerator(String format)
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

    public String generateLabel(XYDataset dataset, int series)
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

    protected Object[] createItemArray(XYDataset dataset, int series)
    {
        Object result[] = new Object[1];
        result[0] = dataset.getSeriesKey(series).toString();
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
        if(!(obj instanceof StandardXYSeriesLabelGenerator))
            return false;
        StandardXYSeriesLabelGenerator that = (StandardXYSeriesLabelGenerator)obj;
        return formatPattern.equals(that.formatPattern);
    }

    public int hashCode()
    {
        int result = 127;
        result = HashUtilities.hashCode(result, formatPattern);
        return result;
    }

    private static final long serialVersionUID = 0x1a970f626b278898L;
    public static final String DEFAULT_LABEL_FORMAT = "{0}";
    private String formatPattern;
}
