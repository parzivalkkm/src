// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Task.java

package org.jfree.data.gantt;

import java.io.Serializable;
import java.util.*;
import org.jfree.data.time.SimpleTimePeriod;
import org.jfree.data.time.TimePeriod;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

public class Task
    implements Cloneable, PublicCloneable, Serializable
{

    public Task(String description, TimePeriod duration)
    {
        if(description == null)
        {
            throw new IllegalArgumentException("Null 'description' argument.");
        } else
        {
            this.description = description;
            this.duration = duration;
            percentComplete = null;
            subtasks = new ArrayList();
            return;
        }
    }

    public Task(String description, Date start, Date end)
    {
        this(description, ((TimePeriod) (new SimpleTimePeriod(start, end))));
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        if(description == null)
        {
            throw new IllegalArgumentException("Null 'description' argument.");
        } else
        {
            this.description = description;
            return;
        }
    }

    public TimePeriod getDuration()
    {
        return duration;
    }

    public void setDuration(TimePeriod duration)
    {
        this.duration = duration;
    }

    public Double getPercentComplete()
    {
        return percentComplete;
    }

    public void setPercentComplete(Double percent)
    {
        percentComplete = percent;
    }

    public void setPercentComplete(double percent)
    {
        setPercentComplete(new Double(percent));
    }

    public void addSubtask(Task subtask)
    {
        if(subtask == null)
        {
            throw new IllegalArgumentException("Null 'subtask' argument.");
        } else
        {
            subtasks.add(subtask);
            return;
        }
    }

    public void removeSubtask(Task subtask)
    {
        subtasks.remove(subtask);
    }

    public int getSubtaskCount()
    {
        return subtasks.size();
    }

    public Task getSubtask(int index)
    {
        return (Task)subtasks.get(index);
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof Task))
            return false;
        Task that = (Task)object;
        if(!ObjectUtilities.equal(description, that.description))
            return false;
        if(!ObjectUtilities.equal(duration, that.duration))
            return false;
        if(!ObjectUtilities.equal(percentComplete, that.percentComplete))
            return false;
        return ObjectUtilities.equal(subtasks, that.subtasks);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        Task clone = (Task)super.clone();
        return clone;
    }

    private static final long serialVersionUID = 0xf2fbf7eb1f8fb5eL;
    private String description;
    private TimePeriod duration;
    private Double percentComplete;
    private List subtasks;
}
