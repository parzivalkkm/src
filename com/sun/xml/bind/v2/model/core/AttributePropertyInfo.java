// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributePropertyInfo.java

package com.sun.xml.bind.v2.model.core;

import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            PropertyInfo, NonElementRef, NonElement, Adapter

public interface AttributePropertyInfo
    extends PropertyInfo, NonElementRef
{

    public abstract NonElement getTarget();

    public abstract boolean isRequired();

    public abstract QName getXmlName();

    public abstract Adapter getAdapter();
}
