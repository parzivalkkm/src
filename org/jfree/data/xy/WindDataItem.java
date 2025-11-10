// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultWindDataset.java

package org.jfree.data.xy;

import java.io.Serializable;

class WindDataItem
    implements Comparable, Serializable
{

    public WindDataItem(Number x, Number windDir, Number windForce)
    {
        this.x = x;
        this.windDir = windDir;
        this.windForce = windForce;
    }

    public Number getX()
    {
        return x;
    }

    public Number getWindDirection()
    {
        return windDir;
    }

    public Number getWindForce()
    {
        return windForce;
    }

    public int compareTo(Object object)
    {
        if(object instanceof WindDataItem)
        {
            WindDataItem item = (WindDataItem)object;
            if(x.doubleValue() > item.x.doubleValue())
                return 1;
            return !x.equals(item.x) ? -1 : 0;
        } else
        {
            throw new ClassCastException("WindDataItem.compareTo(error)");
        }
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return false;
        if(!(obj instanceof WindDataItem))
            return false;
        WindDataItem that = (WindDataItem)obj;
        if(!x.equals(that.x))
            return false;
        if(!windDir.equals(that.windDir))
            return false;
        return windForce.equals(that.windForce);
    }

    private Number x;
    private Number windDir;
    private Number windForce;
}
