// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeElementInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.ElementInfo;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeElement, RuntimeClassInfo, RuntimeElementPropertyInfo, RuntimeNonElement

public interface RuntimeElementInfo
    extends ElementInfo, RuntimeElement
{

    public abstract RuntimeClassInfo getScope();

    public abstract RuntimeElementPropertyInfo getProperty();

    public abstract Class getType();

    public abstract RuntimeNonElement getContentType();
}
