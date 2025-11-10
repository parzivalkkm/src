// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartDeleter.java

package org.jfree.chart.servlet;

import java.io.File;
import java.io.Serializable;
import java.util.*;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;

public class ChartDeleter
    implements HttpSessionBindingListener, Serializable
{

    public ChartDeleter()
    {
        chartNames = new ArrayList();
    }

    public void addChart(String filename)
    {
        chartNames.add(filename);
    }

    public boolean isChartAvailable(String filename)
    {
        return chartNames.contains(filename);
    }

    public void valueBound(HttpSessionBindingEvent httpsessionbindingevent)
    {
    }

    public void valueUnbound(HttpSessionBindingEvent event)
    {
        Iterator iter = chartNames.listIterator();
        do
        {
            if(!iter.hasNext())
                break;
            String filename = (String)iter.next();
            File file = new File(System.getProperty("java.io.tmpdir"), filename);
            if(file.exists())
                file.delete();
        } while(true);
    }

    private List chartNames;
}
