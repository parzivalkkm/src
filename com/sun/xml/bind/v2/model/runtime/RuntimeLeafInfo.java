// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeLeafInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.LeafInfo;
import com.sun.xml.bind.v2.runtime.Transducer;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeNonElement

public interface RuntimeLeafInfo
    extends LeafInfo, RuntimeNonElement
{

    public abstract Transducer getTransducer();

    public abstract Class getClazz();

    public abstract QName[] getTypeNames();
}
