// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ToppedSet.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.List;
import soot.toolkits.scalar.*;

public class ToppedSet extends AbstractFlowSet
{

    public ToppedSet(FlowSet under)
    {
        underlyingSet = under;
    }

    public ToppedSet clone()
    {
        ToppedSet newSet = new ToppedSet(underlyingSet.clone());
        newSet.setTop(isTop());
        return newSet;
    }

    public void copy(FlowSet d)
    {
        if(this != d)
        {
            ToppedSet dest = (ToppedSet)d;
            dest.isTop = isTop;
            if(!isTop())
                underlyingSet.copy(dest.underlyingSet);
        }
    }

    public FlowSet emptySet()
    {
        return new ToppedSet(underlyingSet.emptySet());
    }

    public void clear()
    {
        isTop = false;
        underlyingSet.clear();
    }

    public void union(FlowSet o, FlowSet d)
    {
        if((o instanceof ToppedSet) && (d instanceof ToppedSet))
        {
            ToppedSet other = (ToppedSet)o;
            ToppedSet dest = (ToppedSet)d;
            if(isTop())
                copy(dest);
            else
            if(other.isTop())
            {
                other.copy(dest);
            } else
            {
                underlyingSet.union(other.underlyingSet, dest.underlyingSet);
                dest.setTop(false);
            }
        } else
        {
            super.union(o, d);
        }
    }

    public void intersection(FlowSet o, FlowSet d)
    {
        if(isTop())
        {
            o.copy(d);
            return;
        }
        ToppedSet other = (ToppedSet)o;
        ToppedSet dest = (ToppedSet)d;
        if(other.isTop())
        {
            copy(dest);
        } else
        {
            underlyingSet.intersection(other.underlyingSet, dest.underlyingSet);
            dest.setTop(false);
        }
    }

    public void difference(FlowSet o, FlowSet d)
    {
        ToppedSet other = (ToppedSet)o;
        ToppedSet dest = (ToppedSet)d;
        if(isTop())
        {
            if(other.isTop())
                dest.clear();
            else
            if(other.underlyingSet instanceof BoundedFlowSet)
                ((BoundedFlowSet)other.underlyingSet).complement(dest);
            else
                throw new RuntimeException("can't take difference!");
        } else
        if(other.isTop())
            dest.clear();
        else
            underlyingSet.difference(other.underlyingSet, dest.underlyingSet);
    }

    public boolean isEmpty()
    {
        return isTop() ? false : underlyingSet.isEmpty();
    }

    public int size()
    {
        if(isTop())
            throw new UnsupportedOperationException();
        else
            return underlyingSet.size();
    }

    public void add(Object obj)
    {
        if(!isTop())
            underlyingSet.add(obj);
    }

    public void remove(Object obj)
    {
        if(!isTop())
            underlyingSet.remove(obj);
    }

    public boolean contains(Object obj)
    {
        return isTop() ? true : underlyingSet.contains(obj);
    }

    public List toList()
    {
        if(isTop())
            throw new UnsupportedOperationException();
        else
            return underlyingSet.toList();
    }

    public int hashCode()
    {
        int hash = 7;
        hash = 97 * hash + underlyingSet.hashCode();
        hash = 97 * hash + (isTop() ? 1 : 0);
        return hash;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            ToppedSet other = (ToppedSet)obj;
            return isTop() == other.isTop() && underlyingSet.equals(other.underlyingSet);
        }
    }

    public String toString()
    {
        return isTop() ? "{TOP}" : underlyingSet.toString();
    }

    public Iterator iterator()
    {
        if(isTop())
            throw new UnsupportedOperationException();
        else
            return underlyingSet.iterator();
    }

    public void setTop(boolean top)
    {
        isTop = top;
    }

    public boolean isTop()
    {
        return isTop;
    }

    public volatile AbstractFlowSet clone()
    {
        return clone();
    }

    public volatile FlowSet clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected final FlowSet underlyingSet;
    protected boolean isTop;
}
