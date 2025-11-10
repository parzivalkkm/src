// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeNonElementRef.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.NonElementRef;
import com.sun.xml.bind.v2.runtime.Transducer;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeNonElement, RuntimePropertyInfo

public interface RuntimeNonElementRef
    extends NonElementRef
{

    public abstract RuntimeNonElement getTarget();

    public abstract RuntimePropertyInfo getSource();

    public abstract Transducer getTransducer();
}
