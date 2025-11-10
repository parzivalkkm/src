// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnyTypeImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;
import javax.xml.namespace.QName;

class AnyTypeImpl
    implements NonElement
{

    public AnyTypeImpl(Navigator nav)
    {
        type = nav.ref(java/lang/Object);
        this.nav = nav;
    }

    public QName getTypeName()
    {
        return ANYTYPE_NAME;
    }

    public Object getType()
    {
        return type;
    }

    public Locatable getUpstream()
    {
        return null;
    }

    public boolean isSimpleType()
    {
        return false;
    }

    public Location getLocation()
    {
        return nav.getClassLocation(nav.asDecl(java/lang/Object));
    }

    /**
     * @deprecated Method canBeReferencedByIDREF is deprecated
     */

    public final boolean canBeReferencedByIDREF()
    {
        return true;
    }

    private final Object type;
    private final Navigator nav;
}
