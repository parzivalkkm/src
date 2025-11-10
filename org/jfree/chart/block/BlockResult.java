// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockResult.java

package org.jfree.chart.block;

import org.jfree.chart.entity.EntityCollection;

// Referenced classes of package org.jfree.chart.block:
//            EntityBlockResult

public class BlockResult
    implements EntityBlockResult
{

    public BlockResult()
    {
        entities = null;
    }

    public EntityCollection getEntityCollection()
    {
        return entities;
    }

    public void setEntityCollection(EntityCollection entities)
    {
        this.entities = entities;
    }

    private EntityCollection entities;
}
