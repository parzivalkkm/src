// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAnnotation.java

package org.jfree.chart.annotations;

import java.io.*;
import java.util.*;
import javax.swing.event.EventListenerList;
import org.jfree.chart.event.AnnotationChangeEvent;
import org.jfree.chart.event.AnnotationChangeListener;

// Referenced classes of package org.jfree.chart.annotations:
//            Annotation

public abstract class AbstractAnnotation
    implements Annotation, Cloneable, Serializable
{

    protected AbstractAnnotation()
    {
        notify = true;
        listenerList = new EventListenerList();
    }

    public void addChangeListener(AnnotationChangeListener listener)
    {
        listenerList.add(org.jfree.chart.event.AnnotationChangeListener.class, listener);
    }

    public void removeChangeListener(AnnotationChangeListener listener)
    {
        listenerList.remove(org.jfree.chart.event.AnnotationChangeListener.class, listener);
    }

    public boolean hasListener(EventListener listener)
    {
        List list = Arrays.asList(listenerList.getListenerList());
        return list.contains(listener);
    }

    protected void fireAnnotationChanged()
    {
        if(notify)
            notifyListeners(new AnnotationChangeEvent(this, this));
    }

    protected void notifyListeners(AnnotationChangeEvent event)
    {
        Object listeners[] = listenerList.getListenerList();
        for(int i = listeners.length - 2; i >= 0; i -= 2)
            if(listeners[i] == (org.jfree.chart.event.AnnotationChangeListener.class))
                ((AnnotationChangeListener)listeners[i + 1]).annotationChanged(event);

    }

    public boolean getNotify()
    {
        return notify;
    }

    public void setNotify(boolean flag)
    {
        notify = flag;
        if(notify)
            fireAnnotationChanged();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        AbstractAnnotation clone = (AbstractAnnotation)super.clone();
        clone.listenerList = new EventListenerList();
        return clone;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        listenerList = new EventListenerList();
    }

    private transient EventListenerList listenerList;
    private boolean notify;
}
