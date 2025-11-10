// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultipleXYSeriesLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.MessageFormat;
import java.util.*;
import org.jfree.chart.HashUtilities;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            XYSeriesLabelGenerator

public class MultipleXYSeriesLabelGenerator
    implements XYSeriesLabelGenerator, Cloneable, PublicCloneable, Serializable
{

    public MultipleXYSeriesLabelGenerator()
    {
        this("{0}");
    }

    public MultipleXYSeriesLabelGenerator(String format)
    {
        if(format == null)
        {
            throw new IllegalArgumentException("Null 'format' argument.");
        } else
        {
            formatPattern = format;
            additionalFormatPattern = "\n{0}";
            seriesLabelLists = new HashMap();
            return;
        }
    }

    public void addSeriesLabel(int series, String label)
    {
        Integer key = new Integer(series);
        List labelList = (List)seriesLabelLists.get(key);
        if(labelList == null)
        {
            labelList = new ArrayList();
            seriesLabelLists.put(key, labelList);
        }
        labelList.add(label);
    }

    public void clearSeriesLabels(int series)
    {
        Integer key = new Integer(series);
        seriesLabelLists.put(key, null);
    }

    public String generateLabel(XYDataset dataset, int series)
    {
        if(dataset == null)
            throw new IllegalArgumentException("Null 'dataset' argument.");
        StringBuffer label = new StringBuffer();
        label.append(MessageFormat.format(formatPattern, createItemArray(dataset, series)));
        Integer key = new Integer(series);
        List extraLabels = (List)seriesLabelLists.get(key);
        if(extraLabels != null)
        {
            Object temp[] = new Object[1];
            for(int i = 0; i < extraLabels.size(); i++)
            {
                temp[0] = extraLabels.get(i);
                String labelAddition = MessageFormat.format(additionalFormatPattern, temp);
                label.append(labelAddition);
            }

        }
        return label.toString();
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
        MultipleXYSeriesLabelGenerator clone = (MultipleXYSeriesLabelGenerator)super.clone();
        clone.seriesLabelLists = new HashMap();
        Set keys = seriesLabelLists.keySet();
        Object key;
        Object toAdd;
        for(Iterator iterator = keys.iterator(); iterator.hasNext(); clone.seriesLabelLists.put(key, toAdd))
        {
            key = iterator.next();
            Object entry = seriesLabelLists.get(key);
            toAdd = entry;
            if(entry instanceof PublicCloneable)
            {
                PublicCloneable pc = (PublicCloneable)entry;
                toAdd = pc.clone();
            }
        }

        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof MultipleXYSeriesLabelGenerator))
            return false;
        MultipleXYSeriesLabelGenerator that = (MultipleXYSeriesLabelGenerator)obj;
        if(!formatPattern.equals(that.formatPattern))
            return false;
        if(!additionalFormatPattern.equals(that.additionalFormatPattern))
            return false;
        return seriesLabelLists.equals(that.seriesLabelLists);
    }

    public int hashCode()
    {
        int result = 127;
        result = HashUtilities.hashCode(result, formatPattern);
        result = HashUtilities.hashCode(result, additionalFormatPattern);
        result = HashUtilities.hashCode(result, seriesLabelLists);
        return result;
    }

    private static final long serialVersionUID = 0x1edbe26b3247340L;
    public static final String DEFAULT_LABEL_FORMAT = "{0}";
    private String formatPattern;
    private String additionalFormatPattern;
    private Map seriesLabelLists;
}
