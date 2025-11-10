// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDialLayer.java

package org.jfree.chart.plot.dial;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;
import javax.swing.event.EventListenerList;
import org.jfree.chart.HashUtilities;

// Referenced classes of package org.jfree.chart.plot.dial:
//            DialLayerChangeEvent, DialLayerChangeListener, DialLayer

public abstract class AbstractDialLayer
    implements DialLayer
{

    protected AbstractDialLayer()
    {
        visible = true;
        listenerList = new EventListenerList();
    }

    public boolean isVisible()
    {
        return visible;
    }

    public void setVisible(boolean visible)
    {
        this.visible = visible;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof AbstractDialLayer))
        {
            return false;
        } else
        {
            AbstractDialLayer that = (AbstractDialLayer)obj;
            return visible == that.visible;
        }
    }

    public int hashCode()
    {
        int result = 23;
        result = HashUtilities.hashCode(result, visible);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        AbstractDialLayer clone = (AbstractDialLayer)super.clone();
        clone.listenerList = new EventListenerList();
        return clone;
    }

    public void addChangeListener(DialLayerChangeListener listener)
    {
        listenerList.add(org.jfree.chart.plot.dial.DialLayerChangeListener.class, listener);
    }

    public void removeChangeListener(DialLayerChangeListener listener)
    {
        listenerList.remove(org.jfree.chart.plot.dial.DialLayerChangeListener.class, listener);
    }

    public boolean hasListener(EventListener listener)
    {
        List list = Arrays.asList(listenerList.getListenerList());
        return list.contains(listener);
    }

    protected void notifyListeners(DialLayerChangeEvent event)
    {
        Object listeners[] = listenerList.getListenerList();
        for(int i = listeners.length - 2; i >= 0; i -= 2)
            if(listeners[i] == (org.jfree.chart.plot.dial.DialLayerChangeListener.class))
                ((DialLayerChangeListener)listeners[i + 1]).dialLayerChanged(event);

    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        listenerList = new EventListenerList();
    }

    private boolean visible;
    private transient EventListenerList listenerList;
}
