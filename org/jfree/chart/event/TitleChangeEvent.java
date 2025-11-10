// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TitleChangeEvent.java

package org.jfree.chart.event;

import org.jfree.chart.title.Title;

// Referenced classes of package org.jfree.chart.event:
//            ChartChangeEvent

public class TitleChangeEvent extends ChartChangeEvent
{

    public TitleChangeEvent(Title title)
    {
        super(title);
        this.title = title;
    }

    public Title getTitle()
    {
        return title;
    }

    private Title title;
}
