// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MetricData.java

package soot.toolkits.astmetrics;


public class MetricData
{

    public MetricData(String name, Object val)
    {
        metricName = name;
        value = val;
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append("<Metric>\n");
        b.append((new StringBuilder()).append("  <MetricName>").append(metricName).append("</MetricName>\n").toString());
        b.append((new StringBuilder()).append("  <Value>").append(value.toString()).append("</Value>\n").toString());
        b.append("</Metric>\n");
        return b.toString();
    }

    String metricName;
    Object value;
}
