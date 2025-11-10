// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeValuePropertyInfo;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.ChildLoader;
import com.sun.xml.bind.v2.runtime.unmarshaller.ValuePropertyLoader;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            PropertyImpl, StructureLoaderBuilder, UnmarshallerChain

public final class ValueProperty extends PropertyImpl
{

    public ValueProperty(JAXBContextImpl context, RuntimeValuePropertyInfo prop)
    {
        super(context, prop);
        xacc = TransducedAccessor.get(context, prop);
        acc = prop.getAccessor();
    }

    public final void serializeBody(Object o, XMLSerializer w, Object outerPeer)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        if(xacc.hasValue(o))
            xacc.writeText(w, o, fieldName);
    }

    public void serializeURIs(Object o, XMLSerializer w)
        throws SAXException, AccessorException
    {
        xacc.declareNamespace(o, w);
    }

    public boolean hasSerializeURIAction()
    {
        return xacc.useNamespace();
    }

    public void buildChildElementUnmarshallers(UnmarshallerChain chainElem, QNameMap handlers)
    {
        handlers.put(StructureLoaderBuilder.TEXT_HANDLER, new ChildLoader(new ValuePropertyLoader(xacc), null));
    }

    public PropertyKind getKind()
    {
        return PropertyKind.VALUE;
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

    public volatile RuntimePropertyInfo getInfo()
    {
        return super.getInfo();
    }

    private final TransducedAccessor xacc;
    private final Accessor acc;
}
