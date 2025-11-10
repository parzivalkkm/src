// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartProgressListener.java

package org.jfree.chart.event;

import java.util.EventListener;

// Referenced classes of package org.jfree.chart.event:
//            ChartProgressEvent

public interface ChartProgressListener
    extends EventListener
{

    public abstract void chartProgress(ChartProgressEvent chartprogressevent);
}
