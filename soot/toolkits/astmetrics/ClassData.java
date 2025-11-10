// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassData.java

package soot.toolkits.astmetrics;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package soot.toolkits.astmetrics:
//            MetricData

public class ClassData
{

    public ClassData(String name)
    {
        className = name;
        metricData = new ArrayList();
    }

    public String getClassName()
    {
        return className;
    }

    public boolean classNameEquals(String className)
    {
        return this.className.equals(className);
    }

    public void addMetric(MetricData data)
    {
        for(Iterator it = metricData.iterator(); it.hasNext();)
        {
            MetricData temp = (MetricData)it.next();
            if(temp.metricName.equals(data.metricName))
                return;
        }

        metricData.add(data);
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append("<Class>\n");
        b.append((new StringBuilder()).append("<ClassName>").append(className).append("</ClassName>\n").toString());
        for(Iterator it = metricData.iterator(); it.hasNext(); b.append(((MetricData)it.next()).toString()));
        b.append("</Class>");
        return b.toString();
    }

    String className;
    ArrayList metricData;
}
