// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleElementLeafProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.ID;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.List;
import javax.xml.bind.JAXBElement;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            PropertyImpl, UnmarshallerChain

final class SingleElementLeafProperty extends PropertyImpl
{

    public SingleElementLeafProperty(JAXBContextImpl context, RuntimeElementPropertyInfo prop)
    {
        super(context, prop);
        RuntimeTypeRef ref = (RuntimeTypeRef)prop.getTypes().get(0);
        tagName = context.nameBuilder.createElementName(ref.getTagName());
        if(!$assertionsDisabled && tagName == null)
            throw new AssertionError();
        nillable = ref.isNillable();
        defaultValue = ref.getDefaultValue();
        acc = prop.getAccessor().optimize(context);
        xacc = TransducedAccessor.get(context, ref);
        if(!$assertionsDisabled && xacc == null)
        {
            throw new AssertionError();
        } else
        {
            improvedXsiTypeHandling = context.improvedXsiTypeHandling;
            idRef = ref.getSource().id() == ID.IDREF;
            return;
        }
    }

    public void reset(Object o)
        throws AccessorException
    {
        acc.set(o, null);
    }

    public String getIdValue(Object bean)
        throws AccessorException, SAXException
    {
        return xacc.print(bean).toString();
    }

    public void serializeBody(Object o, XMLSerializer w, Object outerPeer)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        boolean hasValue = xacc.hasValue(o);
        Object obj = null;
        try
        {
            obj = acc.getUnadapted(o);
        }
        catch(AccessorException accessorexception) { }
        Class valueType = acc.getValueType();
        if(xsiTypeNeeded(o, w, obj, valueType))
        {
            w.startElement(tagName, outerPeer);
            w.childAsXsiType(obj, fieldName, w.grammar.getBeanInfo(valueType), false);
            w.endElement();
        } else
        if(hasValue)
            xacc.writeLeafElement(w, tagName, o, fieldName);
        else
        if(nillable)
        {
            w.startElement(tagName, null);
            w.writeXsiNilTrue();
            w.endElement();
        }
    }

    private boolean xsiTypeNeeded(Object bean, XMLSerializer w, Object value, Class valueTypeClass)
    {
        if(!improvedXsiTypeHandling)
            return false;
        if(acc.isAdapted())
            return false;
        if(value == null)
            return false;
        if(value.getClass().equals(valueTypeClass))
            return false;
        if(idRef)
            return false;
        if(valueTypeClass.isPrimitive())
            return false;
        else
            return acc.isValueTypeAbstractable() || isNillableAbstract(bean, w.grammar, value, valueTypeClass);
    }

    private boolean isNillableAbstract(Object bean, JAXBContextImpl context, Object value, Class valueTypeClass)
    {
        if(!nillable)
            return false;
        if(valueTypeClass != java/lang/Object)
            return false;
        if(bean.getClass() != javax/xml/bind/JAXBElement)
            return false;
        JAXBElement jaxbElement = (JAXBElement)bean;
        Class valueClass = value.getClass();
        Class declaredTypeClass = jaxbElement.getDeclaredType();
        if(declaredTypeClass.equals(valueClass))
            return false;
        if(!declaredTypeClass.isAssignableFrom(valueClass))
            return false;
        if(!Modifier.isAbstract(declaredTypeClass.getModifiers()))
            return false;
        else
            return acc.isAbstractable(declaredTypeClass);
    }

    public void buildChildElementUnmarshallers(UnmarshallerChain chain, QNameMap handlers)
    {
        Loader l = new LeafPropertyLoader(xacc);
        if(defaultValue != null)
            l = new DefaultValueLoaderDecorator(l, defaultValue);
        if(nillable || chain.context.allNillable)
            l = new com.sun.xml.bind.v2.runtime.unmarshaller.XsiNilLoader.Single(l, acc);
        if(improvedXsiTypeHandling)
            l = new LeafPropertyXsiLoader(l, xacc, acc);
        handlers.put(tagName, new ChildLoader(l, null));
    }

    public PropertyKind getKind()
    {
        return PropertyKind.ELEMENT;
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
        if(tagName.equals(nsUri, localName))
            return acc;
        else
            return null;
    }

    private final Name tagName;
    private final boolean nillable;
    private final Accessor acc;
    private final String defaultValue;
    private final TransducedAccessor xacc;
    private final boolean improvedXsiTypeHandling;
    private final boolean idRef;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/property/SingleElementLeafProperty.desiredAssertionStatus();

}
