// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EntityCollection.java

package org.jfree.chart.entity;

import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public interface EntityCollection
{

    public abstract void clear();

    public abstract void add(ChartEntity chartentity);

    public abstract void addAll(EntityCollection entitycollection);

    public abstract ChartEntity getEntity(double d, double d1);

    public abstract ChartEntity getEntity(int i);

    public abstract int getEntityCount();

    public abstract Collection getEntities();

    public abstract Iterator iterator();
}
