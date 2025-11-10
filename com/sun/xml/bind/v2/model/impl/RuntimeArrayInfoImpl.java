// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeArrayInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.runtime.RuntimeArrayInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeNonElement;
import com.sun.xml.bind.v2.runtime.Transducer;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ArrayInfoImpl, RuntimeModelBuilder

final class RuntimeArrayInfoImpl extends ArrayInfoImpl
    implements RuntimeArrayInfo
{

    RuntimeArrayInfoImpl(RuntimeModelBuilder builder, Locatable upstream, Class arrayType)
    {
        super(builder, upstream, arrayType);
    }

    public Class getType()
    {
        return (Class)super.getType();
    }

    public RuntimeNonElement getItemType()
    {
        return (RuntimeNonElement)super.getItemType();
    }

    public Transducer getTransducer()
    {
        return null;
    }

    public volatile Object getType()
    {
        return getType();
    }

    public volatile NonElement getItemType()
    {
        return getItemType();
    }
}
