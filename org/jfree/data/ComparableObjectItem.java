// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComparableObjectItem.java

package org.jfree.data;

import java.io.Serializable;
import org.jfree.util.ObjectUtilities;

public class ComparableObjectItem
    implements Cloneable, Comparable, Serializable
{

    public ComparableObjectItem(Comparable x, Object y)
    {
        if(x == null)
        {
            throw new IllegalArgumentException("Null 'x' argument.");
        } else
        {
            this.x = x;
            obj = y;
            return;
        }
    }

    protected Comparable getComparable()
    {
        return x;
    }

    protected Object getObject()
    {
        return obj;
    }

    protected void setObject(Object y)
    {
        obj = y;
    }

    public int compareTo(Object o1)
    {
        if(o1 instanceof ComparableObjectItem)
        {
            ComparableObjectItem that = (ComparableObjectItem)o1;
            return x.compareTo(that.x);
        } else
        {
            int result = 1;
            return result;
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ComparableObjectItem))
            return false;
        ComparableObjectItem that = (ComparableObjectItem)obj;
        if(!x.equals(that.x))
            return false;
        return ObjectUtilities.equal(this.obj, that.obj);
    }

    public int hashCode()
    {
        int result = x.hashCode();
        result = 29 * result + (obj == null ? 0 : obj.hashCode());
        return result;
    }

    private static final long serialVersionUID = 0x262f56ec5174146aL;
    private Comparable x;
    private Object obj;
}
