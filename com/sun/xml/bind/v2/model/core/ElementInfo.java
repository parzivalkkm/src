// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementInfo.java

package com.sun.xml.bind.v2.model.core;

import java.util.Collection;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            Element, ElementPropertyInfo, NonElement

public interface ElementInfo
    extends Element
{

    public abstract ElementPropertyInfo getProperty();

    public abstract NonElement getContentType();

    public abstract Object getContentInMemoryType();

    public abstract Object getType();

    public abstract ElementInfo getSubstitutionHead();

    public abstract Collection getSubstitutionMembers();
}
