// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeSeriesURLGenerator.java

package org.jfree.chart.urls;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;
import org.jfree.data.xy.XYDataset;

// Referenced classes of package org.jfree.chart.urls:
//            XYURLGenerator, URLUtilities

public class TimeSeriesURLGenerator
    implements XYURLGenerator, Serializable
{

    public TimeSeriesURLGenerator()
    {
        dateFormat = DateFormat.getInstance();
        prefix = "index.html";
        seriesParameterName = "series";
        itemParameterName = "item";
    }

    public TimeSeriesURLGenerator(DateFormat dateFormat, String prefix, String seriesParameterName, String itemParameterName)
    {
        this.dateFormat = DateFormat.getInstance();
        this.prefix = "index.html";
        this.seriesParameterName = "series";
        this.itemParameterName = "item";
        if(dateFormat == null)
            throw new IllegalArgumentException("Null 'dateFormat' argument.");
        if(prefix == null)
            throw new IllegalArgumentException("Null 'prefix' argument.");
        if(seriesParameterName == null)
            throw new IllegalArgumentException("Null 'seriesParameterName' argument.");
        if(itemParameterName == null)
        {
            throw new IllegalArgumentException("Null 'itemParameterName' argument.");
        } else
        {
            this.dateFormat = (DateFormat)dateFormat.clone();
            this.prefix = prefix;
            this.seriesParameterName = seriesParameterName;
            this.itemParameterName = itemParameterName;
            return;
        }
    }

    public DateFormat getDateFormat()
    {
        return (DateFormat)dateFormat.clone();
    }

    public String getPrefix()
    {
        return prefix;
    }

    public String getSeriesParameterName()
    {
        return seriesParameterName;
    }

    public String getItemParameterName()
    {
        return itemParameterName;
    }

    public String generateURL(XYDataset dataset, int series, int item)
    {
        String result = prefix;
        boolean firstParameter = result.indexOf("?") == -1;
        Comparable seriesKey = dataset.getSeriesKey(series);
        if(seriesKey != null)
        {
            result = result + (firstParameter ? "?" : "&amp;");
            result = result + seriesParameterName + "=" + URLUtilities.encode(seriesKey.toString(), "UTF-8");
            firstParameter = false;
        }
        long x = (long)dataset.getXValue(series, item);
        String xValue = dateFormat.format(new Date(x));
        result = result + (firstParameter ? "?" : "&amp;");
        result = result + itemParameterName + "=" + URLUtilities.encode(xValue, "UTF-8");
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TimeSeriesURLGenerator))
            return false;
        TimeSeriesURLGenerator that = (TimeSeriesURLGenerator)obj;
        if(!dateFormat.equals(that.dateFormat))
            return false;
        if(!itemParameterName.equals(that.itemParameterName))
            return false;
        if(!prefix.equals(that.prefix))
            return false;
        return seriesParameterName.equals(that.seriesParameterName);
    }

    private static final long serialVersionUID = 0x8165662199a82b93L;
    private DateFormat dateFormat;
    private String prefix;
    private String seriesParameterName;
    private String itemParameterName;
}
