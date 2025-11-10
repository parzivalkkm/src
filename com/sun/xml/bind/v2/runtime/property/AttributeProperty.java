// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributeProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.runtime.RuntimeAttributePropertyInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            PropertyImpl, UnmarshallerChain

public final class AttributeProperty extends PropertyImpl
    implements Comparable
{

    public AttributeProperty(JAXBContextImpl context, RuntimeAttributePropertyInfo prop)
    {
        super(context, prop);
        attName = context.nameBuilder.createAttributeName(prop.getXmlName());
        xacc = TransducedAccessor.get(context, prop);
        acc = prop.getAccessor();
    }

    public void serializeAttributes(Object o, XMLSerializer w)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        CharSequence value = xacc.print(o);
        if(value != null)
            w.attribute(attName, value.toString());
    }

    public void serializeURIs(Object o, XMLSerializer w)
        throws AccessorException, SAXException
    {
        xacc.declareNamespace(o, w);
    }

    public boolean hasSerializeURIAction()
    {
        return xacc.useNamespace();
    }

    public void buildChildElementUnmarshallers(UnmarshallerChain chainElem, QNameMap handlers)
    {
        throw new IllegalStateException();
    }

    public PropertyKind getKind()
    {
        return PropertyKind.ATTRIBUTE;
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

    public int compareTo(AttributeProperty that)
    {
        return attName.compareTo(that.attName);
    }

    public volatile String getFieldName()
    {
        return super.getFieldName();
    }

    public volatile void setHiddenByOverride(boolean flag)
    {
        super.setHiddenByOverride(flag);
    }

    public volatile boolean isHiddenByOverride()
    {
        return super.isHiddenByOverride();
    }

    public volatile void wrapUp()
    {
        super.wrapUp();
    }

    public volatile Accessor getElementPropertyAccessor(String s, String s1)
    {
        return super.getElementPropertyAccessor(s, s1);
    }

    public volatile void serializeBody(Object obj, XMLSerializer xmlserializer, Object obj1)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        super.serializeBody(obj, xmlserializer, obj1);
    }

    public volatile RuntimePropertyInfo getInfo()
    {
        return super.getInfo();
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((AttributeProperty)obj);
    }

    public final Name attName;
    public final TransducedAccessor xacc;
    private final Accessor acc;
}
