// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferencePropertyInfo.java

package com.sun.xml.bind.v2.model.core;

import java.util.Collection;
import java.util.Set;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            PropertyInfo, WildcardMode, Adapter

public interface ReferencePropertyInfo
    extends PropertyInfo
{

    public abstract Set getElements();

    public abstract Collection ref();

    public abstract QName getXmlName();

    public abstract boolean isCollectionNillable();

    public abstract boolean isCollectionRequired();

    public abstract boolean isMixed();

    public abstract WildcardMode getWildcard();

    public abstract Object getDOMHandler();

    public abstract boolean isRequired();

    public abstract Adapter getAdapter();
}
