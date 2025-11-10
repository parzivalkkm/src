// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JFreeChartResources.java

package org.jfree.chart.resources;

import java.util.ListResourceBundle;

public class JFreeChartResources extends ListResourceBundle
{

    public JFreeChartResources()
    {
    }

    public Object[][] getContents()
    {
        return CONTENTS;
    }

    private static final Object CONTENTS[][] = {
        {
            "project.name", "JFreeChart"
        }, {
            "project.version", "1.0.13"
        }, {
            "project.info", "http://www.jfree.org/jfreechart/index.html"
        }, {
            "project.copyright", "(C)opyright 2000-2009, by Object Refinery Limited and Contributors"
        }
    };

}
