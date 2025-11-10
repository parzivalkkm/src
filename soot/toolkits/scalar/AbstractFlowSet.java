// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFlowSet.java

package soot.toolkits.scalar;

import java.util.Iterator;
import java.util.List;

// Referenced classes of package soot.toolkits.scalar:
//            FlowSet

public abstract class AbstractFlowSet
    implements FlowSet
{

    public AbstractFlowSet()
    {
    }

    public abstract AbstractFlowSet clone();

    public FlowSet emptySet()
    {
        FlowSet t = clone();
        t.clear();
        return t;
    }

    public void copy(FlowSet dest)
    {
        if(this == dest)
            return;
        dest.clear();
        Object t;
        for(Iterator iterator1 = iterator(); iterator1.hasNext(); dest.add(t))
            t = iterator1.next();

    }

    public void clear()
    {
        Object t;
        for(Iterator iterator1 = iterator(); iterator1.hasNext(); remove(t))
            t = iterator1.next();

    }

    public void union(FlowSet other)
    {
        if(this == other)
        {
            return;
        } else
        {
            union(other, ((FlowSet) (this)));
            return;
        }
    }

    public void union(FlowSet other, FlowSet dest)
    {
        if(dest != this && dest != other)
            dest.clear();
        if(dest != null && dest != this)
        {
            Object t;
            for(Iterator iterator1 = iterator(); iterator1.hasNext(); dest.add(t))
                t = iterator1.next();

        }
        if(other != null && dest != other)
        {
            Object t;
            for(Iterator iterator2 = other.iterator(); iterator2.hasNext(); dest.add(t))
                t = iterator2.next();

        }
    }

    public void intersection(FlowSet other)
    {
        if(this == other)
        {
            return;
        } else
        {
            intersection(other, ((FlowSet) (this)));
            return;
        }
    }

    public void intersection(FlowSet other, FlowSet dest)
    {
        if(dest == this && dest == other)
            return;
        FlowSet elements = null;
        FlowSet flowSet = null;
        if(dest == this)
        {
            elements = this;
            flowSet = other;
        } else
        {
            elements = other;
            flowSet = this;
        }
        dest.clear();
        Iterator iterator1 = elements.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object t = iterator1.next();
            if(flowSet.contains(t))
                dest.add(t);
        } while(true);
    }

    public void difference(FlowSet other)
    {
        difference(other, ((FlowSet) (this)));
    }

    public void difference(FlowSet other, FlowSet dest)
    {
        if(dest == this && dest == other)
        {
            dest.clear();
            return;
        }
        FlowSet flowSet = other != dest ? other : other.clone();
        dest.clear();
        Iterator iterator1 = iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object t = iterator1.next();
            if(!flowSet.contains(t))
                dest.add(t);
        } while(true);
    }

    public abstract boolean isEmpty();

    public abstract int size();

    public abstract void add(Object obj);

    public void add(Object obj, FlowSet dest)
    {
        if(dest != this)
            copy(dest);
        dest.add(obj);
    }

    public abstract void remove(Object obj);

    public void remove(Object obj, FlowSet dest)
    {
        if(dest != this)
            copy(dest);
        dest.remove(obj);
    }

    public boolean isSubSet(FlowSet other)
    {
        if(other == this)
            return true;
        for(Iterator iterator1 = other.iterator(); iterator1.hasNext();)
        {
            Object t = iterator1.next();
            if(!contains(t))
                return false;
        }

        return true;
    }

    public abstract boolean contains(Object obj);

    public abstract Iterator iterator();

    public abstract List toList();

    public boolean equals(Object o)
    {
        if(!(o instanceof FlowSet))
            return false;
        FlowSet other = (FlowSet)o;
        if(size() != other.size())
            return false;
        for(Iterator iterator1 = iterator(); iterator1.hasNext();)
        {
            Object t = iterator1.next();
            if(!other.contains(t))
                return false;
        }

        return true;
    }

    public int hashCode()
    {
        int result = 1;
        for(Iterator iterator1 = iterator(); iterator1.hasNext();)
        {
            Object t = iterator1.next();
            result += t.hashCode();
        }

        return result;
    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer("{");
        boolean isFirst = true;
        Object t;
        for(Iterator iterator1 = iterator(); iterator1.hasNext(); buffer.append(t))
        {
            t = iterator1.next();
            if(!isFirst)
                buffer.append(", ");
            isFirst = false;
        }

        buffer.append("}");
        return buffer.toString();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile FlowSet clone()
    {
        return clone();
    }
}
