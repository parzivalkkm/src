// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementPropertyInfo.java

package com.sun.xml.bind.v2.model.core;

import java.util.List;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            PropertyInfo, Adapter

public interface ElementPropertyInfo
    extends PropertyInfo
{

    public abstract List getTypes();

    public abstract QName getXmlName();

    public abstract boolean isCollectionRequired();

    public abstract boolean isCollectionNillable();

    public abstract boolean isValueList();

    public abstract boolean isRequired();

    public abstract Adapter getAdapter();
}
