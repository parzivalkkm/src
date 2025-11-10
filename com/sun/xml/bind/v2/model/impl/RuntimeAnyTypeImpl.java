// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeAnyTypeImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.runtime.RuntimeNonElement;
import com.sun.xml.bind.v2.runtime.Transducer;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            AnyTypeImpl, Utils

final class RuntimeAnyTypeImpl extends AnyTypeImpl
    implements RuntimeNonElement
{

    private RuntimeAnyTypeImpl()
    {
        super(Utils.REFLECTION_NAVIGATOR);
    }

    public Transducer getTransducer()
    {
        return null;
    }

    static final RuntimeNonElement theInstance = new RuntimeAnyTypeImpl();

}
