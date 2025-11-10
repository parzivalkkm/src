// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlotState.java

package org.jfree.chart.plot;

import java.util.HashMap;
import java.util.Map;

public class PlotState
{

    public PlotState()
    {
        sharedAxisStates = new HashMap();
    }

    public Map getSharedAxisStates()
    {
        return sharedAxisStates;
    }

    private Map sharedAxisStates;
}
