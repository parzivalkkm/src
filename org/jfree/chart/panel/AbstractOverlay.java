// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractOverlay.java

package org.jfree.chart.panel;

import javax.swing.event.EventListenerList;
import org.jfree.chart.event.OverlayChangeEvent;
import org.jfree.chart.event.OverlayChangeListener;

public class AbstractOverlay
{

    public AbstractOverlay()
    {
        changeListeners = new EventListenerList();
    }

    public void addChangeListener(OverlayChangeListener listener)
    {
        if(listener == null)
        {
            throw new IllegalArgumentException("Null 'listener' argument.");
        } else
        {
            changeListeners.add(org.jfree.chart.event.OverlayChangeListener.class, listener);
            return;
        }
    }

    public void removeChangeListener(OverlayChangeListener listener)
    {
        if(listener == null)
        {
            throw new IllegalArgumentException("Null 'listener' argument.");
        } else
        {
            changeListeners.remove(org.jfree.chart.event.OverlayChangeListener.class, listener);
            return;
        }
    }

    public void fireOverlayChanged()
    {
        OverlayChangeEvent event = new OverlayChangeEvent(this);
        notifyListeners(event);
    }

    protected void notifyListeners(OverlayChangeEvent event)
    {
        Object listeners[] = changeListeners.getListenerList();
        for(int i = listeners.length - 2; i >= 0; i -= 2)
            if(listeners[i] == (org.jfree.chart.event.OverlayChangeListener.class))
                ((OverlayChangeListener)listeners[i + 1]).overlayChanged(event);

    }

    private transient EventListenerList changeListeners;
}
