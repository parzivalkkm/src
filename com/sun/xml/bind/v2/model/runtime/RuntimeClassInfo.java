// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeClassInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.ClassInfo;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Method;
import java.util.List;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeNonElement, RuntimePropertyInfo

public interface RuntimeClassInfo
    extends ClassInfo, RuntimeNonElement
{

    public abstract RuntimeClassInfo getBaseClass();

    public abstract List getProperties();

    public abstract RuntimePropertyInfo getProperty(String s);

    public abstract Method getFactoryMethod();

    public abstract Accessor getAttributeWildcard();

    public abstract Accessor getLocatorField();
}
