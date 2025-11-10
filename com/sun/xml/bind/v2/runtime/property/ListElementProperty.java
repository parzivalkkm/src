// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListElementProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.runtime.RuntimeElementPropertyInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeTypeRef;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.*;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            ArrayProperty, UnmarshallerChain

final class ListElementProperty extends ArrayProperty
{

    public ListElementProperty(JAXBContextImpl grammar, RuntimeElementPropertyInfo prop)
    {
        super(grammar, prop);
        if(!$assertionsDisabled && !prop.isValueList())
            throw new AssertionError();
        if(!$assertionsDisabled && prop.getTypes().size() != 1)
        {
            throw new AssertionError();
        } else
        {
            RuntimeTypeRef ref = (RuntimeTypeRef)prop.getTypes().get(0);
            tagName = grammar.nameBuilder.createElementName(ref.getTagName());
            defaultValue = ref.getDefaultValue();
            com.sun.xml.bind.v2.runtime.Transducer xducer = ref.getTransducer();
            xacc = new ListTransducedAccessorImpl(xducer, acc, lister);
            return;
        }
    }

    public PropertyKind getKind()
    {
        return PropertyKind.ELEMENT;
    }

    public void buildChildElementUnmarshallers(UnmarshallerChain chain, QNameMap handlers)
    {
        com.sun.xml.bind.v2.runtime.unmarshaller.Loader l = new LeafPropertyLoader(xacc);
        l = new DefaultValueLoaderDecorator(l, defaultValue);
        handlers.put(tagName, new ChildLoader(l, null));
    }

    public void serializeBody(Object o, XMLSerializer w, Object outerPeer)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        Object list = acc.get(o);
        if(list != null)
            if(xacc.useNamespace())
            {
                w.startElement(tagName, null);
                xacc.declareNamespace(o, w);
                w.endNamespaceDecls(list);
                w.endAttributes();
                xacc.writeText(w, o, fieldName);
                w.endElement();
            } else
            {
                xacc.writeLeafElement(w, tagName, o, fieldName);
            }
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
        if(tagName != null && tagName.equals(nsUri, localName))
            return acc;
        else
            return null;
    }

    private final Name tagName;
    private final String defaultValue;
    private final TransducedAccessor xacc;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/property/ListElementProperty.desiredAssertionStatus();

}
