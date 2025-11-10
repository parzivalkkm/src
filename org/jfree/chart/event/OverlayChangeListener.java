// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OverlayChangeListener.java

package org.jfree.chart.event;

import java.util.EventListener;

// Referenced classes of package org.jfree.chart.event:
//            OverlayChangeEvent

public interface OverlayChangeListener
    extends EventListener
{

    public abstract void overlayChanged(OverlayChangeEvent overlaychangeevent);
}
