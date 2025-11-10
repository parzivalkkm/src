// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartMouseListener.java

package org.jfree.chart;

import java.util.EventListener;

// Referenced classes of package org.jfree.chart:
//            ChartMouseEvent

public interface ChartMouseListener
    extends EventListener
{

    public abstract void chartMouseClicked(ChartMouseEvent chartmouseevent);

    public abstract void chartMouseMoved(ChartMouseEvent chartmouseevent);
}
