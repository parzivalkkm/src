// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlotChangeListener.java

package org.jfree.chart.event;

import java.util.EventListener;

// Referenced classes of package org.jfree.chart.event:
//            PlotChangeEvent

public interface PlotChangeListener
    extends EventListener
{

    public abstract void plotChanged(PlotChangeEvent plotchangeevent);
}
