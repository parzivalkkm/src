// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardEntityCollection.java

package org.jfree.chart.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity, EntityCollection

public class StandardEntityCollection
    implements EntityCollection, Cloneable, PublicCloneable, Serializable
{

    public StandardEntityCollection()
    {
        entities = new ArrayList();
    }

    public int getEntityCount()
    {
        return entities.size();
    }

    public ChartEntity getEntity(int index)
    {
        return (ChartEntity)entities.get(index);
    }

    public void clear()
    {
        entities.clear();
    }

    public void add(ChartEntity entity)
    {
        if(entity == null)
        {
            throw new IllegalArgumentException("Null 'entity' argument.");
        } else
        {
            entities.add(entity);
            return;
        }
    }

    public void addAll(EntityCollection collection)
    {
        entities.addAll(collection.getEntities());
    }

    public ChartEntity getEntity(double x, double y)
    {
        int entityCount = entities.size();
        for(int i = entityCount - 1; i >= 0; i--)
        {
            ChartEntity entity = (ChartEntity)entities.get(i);
            if(entity.getArea().contains(x, y))
                return entity;
        }

        return null;
    }

    public Collection getEntities()
    {
        return Collections.unmodifiableCollection(entities);
    }

    public Iterator iterator()
    {
        return entities.iterator();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof StandardEntityCollection)
        {
            StandardEntityCollection that = (StandardEntityCollection)obj;
            return ObjectUtilities.equal(entities, that.entities);
        } else
        {
            return false;
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        StandardEntityCollection clone = (StandardEntityCollection)super.clone();
        clone.entities = new ArrayList(entities.size());
        for(int i = 0; i < entities.size(); i++)
        {
            ChartEntity entity = (ChartEntity)entities.get(i);
            clone.entities.add(entity.clone());
        }

        return clone;
    }

    private static final long serialVersionUID = 0x4aba8e8ac7e11417L;
    private List entities;
}
