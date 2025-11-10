// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicMarker.java

package org.slf4j.helpers;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Marker;

public class BasicMarker
    implements Marker
{

    BasicMarker(String name)
    {
        if(name == null)
        {
            throw new IllegalArgumentException("A marker name cannot be null");
        } else
        {
            this.name = name;
            return;
        }
    }

    public String getName()
    {
        return name;
    }

    public void add(Marker reference)
    {
        if(reference == null)
            throw new IllegalArgumentException("A null value cannot be added to a Marker as reference.");
        if(contains(reference))
            return;
        if(reference.contains(this))
        {
            return;
        } else
        {
            referenceList.add(reference);
            return;
        }
    }

    public boolean hasReferences()
    {
        return referenceList.size() > 0;
    }

    /**
     * @deprecated Method hasChildren is deprecated
     */

    public boolean hasChildren()
    {
        return hasReferences();
    }

    public Iterator iterator()
    {
        return referenceList.iterator();
    }

    public boolean remove(Marker referenceToRemove)
    {
        return referenceList.remove(referenceToRemove);
    }

    public boolean contains(Marker other)
    {
label0:
        {
            if(other == null)
                throw new IllegalArgumentException("Other cannot be null");
            if(equals(other))
                return true;
            if(!hasReferences())
                break label0;
            Iterator iterator1 = referenceList.iterator();
            Marker ref;
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                ref = (Marker)iterator1.next();
            } while(!ref.contains(other));
            return true;
        }
        return false;
    }

    public boolean contains(String name)
    {
label0:
        {
            if(name == null)
                throw new IllegalArgumentException("Other cannot be null");
            if(this.name.equals(name))
                return true;
            if(!hasReferences())
                break label0;
            Iterator iterator1 = referenceList.iterator();
            Marker ref;
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                ref = (Marker)iterator1.next();
            } while(!ref.contains(name));
            return true;
        }
        return false;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(!(obj instanceof Marker))
        {
            return false;
        } else
        {
            Marker other = (Marker)obj;
            return name.equals(other.getName());
        }
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    public String toString()
    {
        if(!hasReferences())
            return getName();
        Iterator it = iterator();
        StringBuilder sb = new StringBuilder(getName());
        sb.append(' ').append("[ ");
        do
        {
            if(!it.hasNext())
                break;
            Marker reference = (Marker)it.next();
            sb.append(reference.getName());
            if(it.hasNext())
                sb.append(", ");
        } while(true);
        sb.append(" ]");
        return sb.toString();
    }

    private static final long serialVersionUID = 0xd8744d59e9e85cefL;
    private final String name;
    private final List referenceList = new CopyOnWriteArrayList();
    private static final String OPEN = "[ ";
    private static final String CLOSE = " ]";
    private static final String SEP = ", ";
}
