// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyFactory.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.v2.model.core.ID;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            AttributeProperty, ValueProperty, ListElementProperty, Property, 
//            SingleElementLeafProperty, ArrayElementLeafProperty, SingleElementNodeProperty, SingleReferenceNodeProperty, 
//            SingleMapNodeProperty, ArrayElementNodeProperty, ArrayReferenceNodeProperty

public abstract class PropertyFactory
{

    private PropertyFactory()
    {
    }

    public static Property create(JAXBContextImpl grammar, RuntimePropertyInfo info)
    {
        PropertyKind kind = info.kind();
        static class _cls1
        {

            static final int $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[];

            static 
            {
                $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind = new int[PropertyKind.values().length];
                try
                {
                    $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ATTRIBUTE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.VALUE.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ELEMENT.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.REFERENCE.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.MAP.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        switch(_cls1..SwitchMap.com.sun.xml.bind.v2.model.core.PropertyKind[kind.ordinal()])
        {
        case 1: // '\001'
            return new AttributeProperty(grammar, (RuntimeAttributePropertyInfo)info);

        case 4: // '\004'
        case 5: // '\005'
            break;

        case 2: // '\002'
            return new ValueProperty(grammar, (RuntimeValuePropertyInfo)info);

        case 3: // '\003'
            if(((RuntimeElementPropertyInfo)info).isValueList())
                return new ListElementProperty(grammar, (RuntimeElementPropertyInfo)info);
            break;

        default:
            if(!$assertionsDisabled)
                throw new AssertionError();
            break;
        }
        boolean isCollection = info.isCollection();
        boolean isLeaf = isLeaf(info);
        Constructor c = propImpls[(isLeaf ? 0 : 6) + (isCollection ? 3 : 0) + kind.propertyIndex];
        try
        {
            return (Property)c.newInstance(new Object[] {
                grammar, info
            });
        }
        catch(InstantiationException e)
        {
            throw new InstantiationError(e.getMessage());
        }
        catch(IllegalAccessException e)
        {
            throw new IllegalAccessError(e.getMessage());
        }
        catch(InvocationTargetException e)
        {
            Throwable t = e.getCause();
            if(t instanceof Error)
                throw (Error)t;
            if(t instanceof RuntimeException)
                throw (RuntimeException)t;
            else
                throw new AssertionError(t);
        }
    }

    static boolean isLeaf(RuntimePropertyInfo info)
    {
        Collection types = info.ref();
        if(types.size() != 1)
            return false;
        RuntimeTypeInfo rti = (RuntimeTypeInfo)types.iterator().next();
        if(!(rti instanceof RuntimeNonElement))
            return false;
        if(info.id() == ID.IDREF)
            return true;
        if(((RuntimeNonElement)rti).getTransducer() == null)
            return false;
        return info.getIndividualType().equals(rti.getType());
    }

    private static final Constructor propImpls[];
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/property/PropertyFactory.desiredAssertionStatus();

    static 
    {
        Class implClasses[] = {
            com/sun/xml/bind/v2/runtime/property/SingleElementLeafProperty, null, null, com/sun/xml/bind/v2/runtime/property/ArrayElementLeafProperty, null, null, com/sun/xml/bind/v2/runtime/property/SingleElementNodeProperty, com/sun/xml/bind/v2/runtime/property/SingleReferenceNodeProperty, com/sun/xml/bind/v2/runtime/property/SingleMapNodeProperty, com/sun/xml/bind/v2/runtime/property/ArrayElementNodeProperty, 
            com/sun/xml/bind/v2/runtime/property/ArrayReferenceNodeProperty, null
        };
        propImpls = new Constructor[implClasses.length];
        for(int i = 0; i < propImpls.length; i++)
            if(implClasses[i] != null)
                propImpls[i] = implClasses[i].getConstructors()[0];

    }
}
