// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDataset.java

package org.jfree.data.general;

import java.io.*;
import java.util.*;
import javax.swing.event.EventListenerList;

// Referenced classes of package org.jfree.data.general:
//            DatasetGroup, DatasetChangeEvent, DatasetChangeListener, Dataset

public abstract class AbstractDataset
    implements Dataset, Cloneable, Serializable, ObjectInputValidation
{

    protected AbstractDataset()
    {
        group = new DatasetGroup();
        listenerList = new EventListenerList();
    }

    public DatasetGroup getGroup()
    {
        return group;
    }

    public void setGroup(DatasetGroup group)
    {
        if(group == null)
        {
            throw new IllegalArgumentException("Null 'group' argument.");
        } else
        {
            this.group = group;
            return;
        }
    }

    public void addChangeListener(DatasetChangeListener listener)
    {
        listenerList.add(org.jfree.data.general.DatasetChangeListener.class, listener);
    }

    public void removeChangeListener(DatasetChangeListener listener)
    {
        listenerList.remove(org.jfree.data.general.DatasetChangeListener.class, listener);
    }

    public boolean hasListener(EventListener listener)
    {
        List list = Arrays.asList(listenerList.getListenerList());
        return list.contains(listener);
    }

    protected void fireDatasetChanged()
    {
        notifyListeners(new DatasetChangeEvent(this, this));
    }

    protected void notifyListeners(DatasetChangeEvent event)
    {
        Object listeners[] = listenerList.getListenerList();
        for(int i = listeners.length - 2; i >= 0; i -= 2)
            if(listeners[i] == (org.jfree.data.general.DatasetChangeListener.class))
                ((DatasetChangeListener)listeners[i + 1]).datasetChanged(event);

    }

    public Object clone()
        throws CloneNotSupportedException
    {
        AbstractDataset clone = (AbstractDataset)super.clone();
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
        stream.registerValidation(this, 10);
    }

    public void validateObject()
        throws InvalidObjectException
    {
        fireDatasetChanged();
    }

    private static final long serialVersionUID = 0x1aa0d62f4af55698L;
    private DatasetGroup group;
    private transient EventListenerList listenerList;
}
