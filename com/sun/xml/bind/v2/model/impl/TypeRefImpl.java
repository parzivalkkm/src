// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeRefImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ElementPropertyInfoImpl, ClassInfoImpl, ModelBuilder

class TypeRefImpl
    implements TypeRef
{

    public TypeRefImpl(ElementPropertyInfoImpl owner, QName elementName, Object type, boolean isNillable, String defaultValue)
    {
        this.owner = owner;
        this.elementName = elementName;
        this.type = type;
        this.isNillable = isNillable;
        this.defaultValue = defaultValue;
        if(!$assertionsDisabled && owner == null)
            throw new AssertionError();
        if(!$assertionsDisabled && elementName == null)
            throw new AssertionError();
        if(!$assertionsDisabled && type == null)
            throw new AssertionError();
        else
            return;
    }

    public NonElement getTarget()
    {
        if(ref == null)
            calcRef();
        return ref;
    }

    public QName getTagName()
    {
        return elementName;
    }

    public boolean isNillable()
    {
        return isNillable;
    }

    public String getDefaultValue()
    {
        return defaultValue;
    }

    protected void link()
    {
        calcRef();
    }

    private void calcRef()
    {
        ref = owner.parent.builder.getTypeInfo(type, owner);
        if(!$assertionsDisabled && ref == null)
            throw new AssertionError();
        else
            return;
    }

    public PropertyInfo getSource()
    {
        return owner;
    }

    private final QName elementName;
    private final Object type;
    protected final ElementPropertyInfoImpl owner;
    private NonElement ref;
    private final boolean isNillable;
    private String defaultValue;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/TypeRefImpl.desiredAssertionStatus();

}
