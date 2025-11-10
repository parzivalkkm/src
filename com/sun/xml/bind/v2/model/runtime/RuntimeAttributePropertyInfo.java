// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeAttributePropertyInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.AttributePropertyInfo;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimePropertyInfo, RuntimeNonElementRef, RuntimeNonElement

public interface RuntimeAttributePropertyInfo
    extends AttributePropertyInfo, RuntimePropertyInfo, RuntimeNonElementRef
{

    public abstract RuntimeNonElement getTarget();
}
