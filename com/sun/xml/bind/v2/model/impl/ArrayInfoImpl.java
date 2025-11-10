// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.ArrayInfo;
import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.util.ArrayInfoUtil;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import com.sun.xml.bind.v2.runtime.Location;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            TypeInfoImpl, ModelBuilder, Messages

public class ArrayInfoImpl extends TypeInfoImpl
    implements ArrayInfo, Location
{

    public ArrayInfoImpl(ModelBuilder builder, Locatable upstream, Object arrayType)
    {
        super(builder, upstream);
        this.arrayType = arrayType;
        Object componentType = nav().getComponentType(arrayType);
        itemType = builder.getTypeInfo(componentType, this);
        QName n = itemType.getTypeName();
        if(n == null)
        {
            builder.reportError(new IllegalAnnotationException(Messages.ANONYMOUS_ARRAY_ITEM.format(new Object[] {
                nav().getTypeName(componentType)
            }), this));
            n = new QName("#dummy");
        }
        typeName = ArrayInfoUtil.calcArrayTypeName(n);
    }

    public NonElement getItemType()
    {
        return itemType;
    }

    public QName getTypeName()
    {
        return typeName;
    }

    public boolean isSimpleType()
    {
        return false;
    }

    public Object getType()
    {
        return arrayType;
    }

    /**
     * @deprecated Method canBeReferencedByIDREF is deprecated
     */

    public final boolean canBeReferencedByIDREF()
    {
        return false;
    }

    public Location getLocation()
    {
        return this;
    }

    public String toString()
    {
        return nav().getTypeName(arrayType);
    }

    public volatile Locatable getUpstream()
    {
        return super.getUpstream();
    }

    private final NonElement itemType;
    private final QName typeName;
    private final Object arrayType;
}
