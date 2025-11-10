// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardXYItemLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.NumberFormat;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            AbstractXYItemLabelGenerator, XYItemLabelGenerator

public class StandardXYItemLabelGenerator extends AbstractXYItemLabelGenerator
    implements XYItemLabelGenerator, Cloneable, PublicCloneable, Serializable
{

    public StandardXYItemLabelGenerator()
    {
        this("{2}", NumberFormat.getNumberInstance(), NumberFormat.getNumberInstance());
    }

    public StandardXYItemLabelGenerator(String formatString)
    {
        this(formatString, NumberFormat.getNumberInstance(), NumberFormat.getNumberInstance());
    }

    public StandardXYItemLabelGenerator(String formatString, NumberFormat xFormat, NumberFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public StandardXYItemLabelGenerator(String formatString, DateFormat xFormat, NumberFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public StandardXYItemLabelGenerator(String formatString, NumberFormat xFormat, DateFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public StandardXYItemLabelGenerator(String formatString, DateFormat xFormat, DateFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public String generateLabel(XYDataset dataset, int series, int item)
    {
        return generateLabelString(dataset, series, item);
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
        if(!(obj instanceof StandardXYItemLabelGenerator))
            return false;
        else
            return super.equals(obj);
    }

    private static final long serialVersionUID = 0x6c5a68ba41791be5L;
    public static final String DEFAULT_ITEM_LABEL_FORMAT = "{2}";
}
