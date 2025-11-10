// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialLayerChangeListener.java

package org.jfree.chart.plot.dial;

import java.util.EventListener;

// Referenced classes of package org.jfree.chart.plot.dial:
//            DialLayerChangeEvent

public interface DialLayerChangeListener
    extends EventListener
{

    public abstract void dialLayerChanged(DialLayerChangeEvent diallayerchangeevent);
}
