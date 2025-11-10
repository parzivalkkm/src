// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassInfo.java

package com.sun.xml.bind.v2.model.core;

import java.util.List;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            MaybeElement, PropertyInfo

public interface ClassInfo
    extends MaybeElement
{

    public abstract ClassInfo getBaseClass();

    public abstract Object getClazz();

    public abstract String getName();

    public abstract List getProperties();

    public abstract boolean hasValueProperty();

    public abstract PropertyInfo getProperty(String s);

    public abstract boolean hasProperties();

    public abstract boolean isAbstract();

    public abstract boolean isOrdered();

    public abstract boolean isFinal();

    public abstract boolean hasSubClasses();

    public abstract boolean hasAttributeWildcard();

    public abstract boolean inheritsAttributeWildcard();

    public abstract boolean declaresAttributeWildcard();
}
