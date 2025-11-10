// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeNonElement.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.runtime.Transducer;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeTypeInfo

public interface RuntimeNonElement
    extends NonElement, RuntimeTypeInfo
{

    public abstract Transducer getTransducer();
}
