// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValuePropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.core.ValuePropertyInfo;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            SingleTypePropertyInfoImpl, ClassInfoImpl, PropertySeed

class ValuePropertyInfoImpl extends SingleTypePropertyInfoImpl
    implements ValuePropertyInfo
{

    ValuePropertyInfoImpl(ClassInfoImpl parent, PropertySeed seed)
    {
        super(parent, seed);
    }

    public PropertyKind kind()
    {
        return PropertyKind.VALUE;
    }
}
