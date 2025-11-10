// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryLabelEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import org.jfree.chart.HashUtilities;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.entity:
//            TickLabelEntity

public class CategoryLabelEntity extends TickLabelEntity
{

    public CategoryLabelEntity(Comparable key, Shape area, String toolTipText, String urlText)
    {
        super(area, toolTipText, urlText);
        this.key = key;
    }

    public Comparable getKey()
    {
        return key;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof CategoryLabelEntity))
            return false;
        CategoryLabelEntity that = (CategoryLabelEntity)obj;
        if(!ObjectUtilities.equal(key, that.key))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = HashUtilities.hashCode(result, key);
        return result;
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer("CategoryLabelEntity: ");
        buf.append("category=");
        buf.append(key);
        buf.append(", tooltip=" + getToolTipText());
        buf.append(", url=" + getURLText());
        return buf.toString();
    }

    private Comparable key;
}
