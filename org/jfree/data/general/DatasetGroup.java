// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatasetGroup.java

package org.jfree.data.general;

import java.io.Serializable;

public class DatasetGroup
    implements Cloneable, Serializable
{

    public DatasetGroup()
    {
        id = "NOID";
    }

    public DatasetGroup(String id)
    {
        if(id == null)
        {
            throw new IllegalArgumentException("Null 'id' argument.");
        } else
        {
            this.id = id;
            return;
        }
    }

    public String getID()
    {
        return id;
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
        if(!(obj instanceof DatasetGroup))
            return false;
        DatasetGroup that = (DatasetGroup)obj;
        return id.equals(that.id);
    }

    private static final long serialVersionUID = 0xcd79d739fe376028L;
    private String id;
}
