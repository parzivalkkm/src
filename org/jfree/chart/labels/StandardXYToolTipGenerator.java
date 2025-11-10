// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardXYToolTipGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.NumberFormat;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            AbstractXYItemLabelGenerator, XYToolTipGenerator

public class StandardXYToolTipGenerator extends AbstractXYItemLabelGenerator
    implements XYToolTipGenerator, Cloneable, PublicCloneable, Serializable
{

    public static StandardXYToolTipGenerator getTimeSeriesInstance()
    {
        return new StandardXYToolTipGenerator("{0}: ({1}, {2})", DateFormat.getInstance(), NumberFormat.getInstance());
    }

    public StandardXYToolTipGenerator()
    {
        this("{0}: ({1}, {2})", NumberFormat.getNumberInstance(), NumberFormat.getNumberInstance());
    }

    public StandardXYToolTipGenerator(String formatString, NumberFormat xFormat, NumberFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public StandardXYToolTipGenerator(String formatString, DateFormat xFormat, NumberFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public StandardXYToolTipGenerator(String formatString, NumberFormat xFormat, DateFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public StandardXYToolTipGenerator(String formatString, DateFormat xFormat, DateFormat yFormat)
    {
        super(formatString, xFormat, yFormat);
    }

    public String generateToolTip(XYDataset dataset, int series, int item)
    {
        return generateLabelString(dataset, series, item);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardXYToolTipGenerator))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0xce898b4ee9e039d0L;
    public static final String DEFAULT_TOOL_TIP_FORMAT = "{0}: ({1}, {2})";
}
