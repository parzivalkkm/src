// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskSeries.java

package org.jfree.data.gantt;

import java.util.*;
import org.jfree.data.general.Series;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.gantt:
//            Task

public class TaskSeries extends Series
{

    public TaskSeries(String name)
    {
        super(name);
        tasks = new ArrayList();
    }

    public void add(Task task)
    {
        if(task == null)
        {
            throw new IllegalArgumentException("Null 'task' argument.");
        } else
        {
            tasks.add(task);
            fireSeriesChanged();
            return;
        }
    }

    public void remove(Task task)
    {
        tasks.remove(task);
        fireSeriesChanged();
    }

    public void removeAll()
    {
        tasks.clear();
        fireSeriesChanged();
    }

    public int getItemCount()
    {
        return tasks.size();
    }

    public Task get(int index)
    {
        return (Task)tasks.get(index);
    }

    public Task get(String description)
    {
        Task result = null;
        int count = tasks.size();
        int i = 0;
        do
        {
            if(i >= count)
                break;
            Task t = (Task)tasks.get(i);
            if(t.getDescription().equals(description))
            {
                result = t;
                break;
            }
            i++;
        } while(true);
        return result;
    }

    public List getTasks()
    {
        return Collections.unmodifiableList(tasks);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TaskSeries))
            return false;
        if(!super.equals(obj))
            return false;
        TaskSeries that = (TaskSeries)obj;
        return tasks.equals(that.tasks);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        TaskSeries clone = (TaskSeries)super.clone();
        clone.tasks = (List)ObjectUtilities.deepClone(tasks);
        return clone;
    }

    private List tasks;
}
