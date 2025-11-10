// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapPropertyInfo.java

package com.sun.xml.bind.v2.model.core;

import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            PropertyInfo, NonElement

public interface MapPropertyInfo
    extends PropertyInfo
{

    public abstract QName getXmlName();

    public abstract boolean isCollectionNillable();

    public abstract NonElement getKeyType();

    public abstract NonElement getValueType();
}
