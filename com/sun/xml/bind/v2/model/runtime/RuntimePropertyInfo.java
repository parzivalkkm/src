// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimePropertyInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.PropertyInfo;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Type;
import java.util.Collection;

public interface RuntimePropertyInfo
    extends PropertyInfo
{

    public abstract Collection ref();

    public abstract Accessor getAccessor();

    public abstract boolean elementOnlyContent();

    public abstract Type getRawType();

    public abstract Type getIndividualType();
}
