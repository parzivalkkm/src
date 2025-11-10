// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Series.java

package org.jfree.data.general;

import java.beans.*;
import java.io.Serializable;
import javax.swing.event.EventListenerList;
import org.jfree.chart.util.ParamChecks;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.general:
//            SeriesChangeEvent, SeriesChangeListener

public abstract class Series
    implements Cloneable, Serializable
{

    protected Series(Comparable key)
    {
        this(key, null);
    }

    protected Series(Comparable key, String description)
    {
        if(key == null)
        {
            throw new IllegalArgumentException("Null 'key' argument.");
        } else
        {
            this.key = key;
            this.description = description;
            listeners = new EventListenerList();
            propertyChangeSupport = new PropertyChangeSupport(this);
            vetoableChangeSupport = new VetoableChangeSupport(this);
            notify = true;
            return;
        }
    }

    public Comparable getKey()
    {
        return key;
    }

    public void setKey(Comparable key)
    {
        ParamChecks.nullNotPermitted(key, "key");
        Comparable old = this.key;
        try
        {
            vetoableChangeSupport.fireVetoableChange("Key", old, key);
            this.key = key;
            propertyChangeSupport.firePropertyChange("Key", old, key);
        }
        catch(PropertyVetoException e)
        {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        String old = this.description;
        this.description = description;
        propertyChangeSupport.firePropertyChange("Description", old, description);
    }

    public boolean getNotify()
    {
        return notify;
    }

    public void setNotify(boolean notify)
    {
        if(this.notify != notify)
        {
            this.notify = notify;
            fireSeriesChanged();
        }
    }

    public boolean isEmpty()
    {
        return getItemCount() == 0;
    }

    public abstract int getItemCount();

    public Object clone()
        throws CloneNotSupportedException
    {
        Series clone = (Series)super.clone();
        clone.listeners = new EventListenerList();
        clone.propertyChangeSupport = new PropertyChangeSupport(clone);
        clone.vetoableChangeSupport = new VetoableChangeSupport(clone);
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Series))
            return false;
        Series that = (Series)obj;
        if(!getKey().equals(that.getKey()))
            return false;
        return ObjectUtilities.equal(getDescription(), that.getDescription());
    }

    public int hashCode()
    {
        int result = key.hashCode();
        result = 29 * result + (description == null ? 0 : description.hashCode());
        return result;
    }

    public void addChangeListener(SeriesChangeListener listener)
    {
        listeners.add(org.jfree.data.general.SeriesChangeListener.class, listener);
    }

    public void removeChangeListener(SeriesChangeListener listener)
    {
        listeners.remove(org.jfree.data.general.SeriesChangeListener.class, listener);
    }

    public void fireSeriesChanged()
    {
        if(notify)
            notifyListeners(new SeriesChangeEvent(this));
    }

    protected void notifyListeners(SeriesChangeEvent event)
    {
        Object listenerList[] = listeners.getListenerList();
        for(int i = listenerList.length - 2; i >= 0; i -= 2)
            if(listenerList[i] == (org.jfree.data.general.SeriesChangeListener.class))
                ((SeriesChangeListener)listenerList[i + 1]).seriesChanged(event);

    }

    public void addPropertyChangeListener(PropertyChangeListener listener)
    {
        propertyChangeSupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener)
    {
        propertyChangeSupport.removePropertyChangeListener(listener);
    }

    protected void firePropertyChange(String property, Object oldValue, Object newValue)
    {
        propertyChangeSupport.firePropertyChange(property, oldValue, newValue);
    }

    public void addVetoableChangeListener(VetoableChangeListener listener)
    {
        vetoableChangeSupport.addVetoableChangeListener(listener);
    }

    public void removeVetoableChangeListener(VetoableChangeListener listener)
    {
        vetoableChangeSupport.removeVetoableChangeListener(listener);
    }

    protected void fireVetoableChange(String property, Object oldValue, Object newValue)
        throws PropertyVetoException
    {
        vetoableChangeSupport.fireVetoableChange(property, oldValue, newValue);
    }

    private static final long serialVersionUID = 0xa026f6f710187543L;
    private Comparable key;
    private String description;
    private EventListenerList listeners;
    private PropertyChangeSupport propertyChangeSupport;
    private VetoableChangeSupport vetoableChangeSupport;
    private boolean notify;
}
