// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegendItemCollection.java

package org.jfree.chart;

import java.io.Serializable;
import java.util.*;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart:
//            LegendItem

public class LegendItemCollection
    implements Cloneable, Serializable
{

    public LegendItemCollection()
    {
        items = new ArrayList();
    }

    public void add(LegendItem item)
    {
        items.add(item);
    }

    public void addAll(LegendItemCollection collection)
    {
        items.addAll(collection.items);
    }

    public LegendItem get(int index)
    {
        return (LegendItem)items.get(index);
    }

    public int getItemCount()
    {
        return items.size();
    }

    public Iterator iterator()
    {
        return items.iterator();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof LegendItemCollection))
            return false;
        LegendItemCollection that = (LegendItemCollection)obj;
        return items.equals(that.items);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        LegendItemCollection clone = (LegendItemCollection)super.clone();
        clone.items = (List)ObjectUtilities.deepClone(items);
        return clone;
    }

    private static final long serialVersionUID = 0x12f23852dcd0a291L;
    private List items;
}
