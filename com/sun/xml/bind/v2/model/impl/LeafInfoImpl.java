// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeafInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.LeafInfo;
import com.sun.xml.bind.v2.runtime.Location;
import javax.xml.namespace.QName;

abstract class LeafInfoImpl
    implements LeafInfo, Location
{

    protected LeafInfoImpl(Object type, QName typeName)
    {
        if(!$assertionsDisabled && type == null)
        {
            throw new AssertionError();
        } else
        {
            this.type = type;
            this.typeName = typeName;
            return;
        }
    }

    public Object getType()
    {
        return type;
    }

    /**
     * @deprecated Method canBeReferencedByIDREF is deprecated
     */

    public final boolean canBeReferencedByIDREF()
    {
        return false;
    }

    public QName getTypeName()
    {
        return typeName;
    }

    public Locatable getUpstream()
    {
        return null;
    }

    public Location getLocation()
    {
        return this;
    }

    public boolean isSimpleType()
    {
        return true;
    }

    public String toString()
    {
        return type.toString();
    }

    private final Object type;
    private final QName typeName;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/LeafInfoImpl.desiredAssertionStatus();

}
