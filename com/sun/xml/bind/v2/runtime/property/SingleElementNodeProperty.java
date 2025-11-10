// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleElementNodeProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.core.TypeRef;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.*;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            PropertyImpl, TagAndType, UnmarshallerChain

final class SingleElementNodeProperty extends PropertyImpl
{

    public SingleElementNodeProperty(JAXBContextImpl context, RuntimeElementPropertyInfo prop)
    {
        super(context, prop);
        acc = prop.getAccessor().optimize(context);
        this.prop = prop;
        QName nt = null;
        boolean nil = false;
        acceptedElements = new QName[prop.getTypes().size()];
        for(int i = 0; i < acceptedElements.length; i++)
            acceptedElements[i] = ((RuntimeTypeRef)prop.getTypes().get(i)).getTagName();

        for(Iterator iterator = prop.getTypes().iterator(); iterator.hasNext();)
        {
            RuntimeTypeRef e = (RuntimeTypeRef)iterator.next();
            JaxBeanInfo beanInfo = context.getOrCreate(e.getTarget());
            if(nt == null)
                nt = e.getTagName();
            typeNames.put(beanInfo.jaxbType, new TagAndType(context.nameBuilder.createElementName(e.getTagName()), beanInfo));
            nil |= e.isNillable();
        }

        nullTagName = context.nameBuilder.createElementName(nt);
        nillable = nil;
    }

    public void wrapUp()
    {
        super.wrapUp();
        prop = null;
    }

    public void reset(Object bean)
        throws AccessorException
    {
        acc.set(bean, null);
    }

    public String getIdValue(Object beanT)
    {
        return null;
    }

    public void serializeBody(Object o, XMLSerializer w, Object outerPeer)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
label0:
        {
label1:
            {
                Object v;
                TagAndType tt;
label2:
                {
                    v = acc.get(o);
                    if(v == null)
                        break label1;
                    Class vtype = v.getClass();
                    tt = (TagAndType)typeNames.get(vtype);
                    if(tt != null)
                        break label2;
                    Iterator iterator = typeNames.entrySet().iterator();
                    java.util.Map.Entry e;
                    do
                    {
                        if(!iterator.hasNext())
                            break label2;
                        e = (java.util.Map.Entry)iterator.next();
                    } while(!((Class)e.getKey()).isAssignableFrom(vtype));
                    tt = (TagAndType)e.getValue();
                }
                boolean addNilDecl = (o instanceof JAXBElement) && ((JAXBElement)o).isNil();
                if(tt == null)
                {
                    w.startElement(((TagAndType)typeNames.values().iterator().next()).tagName, null);
                    w.childAsXsiType(v, fieldName, w.grammar.getBeanInfo(java/lang/Object), addNilDecl && nillable);
                } else
                {
                    w.startElement(tt.tagName, null);
                    w.childAsXsiType(v, fieldName, tt.beanInfo, addNilDecl && nillable);
                }
                w.endElement();
                break label0;
            }
            if(nillable)
            {
                w.startElement(nullTagName, null);
                w.writeXsiNilTrue();
                w.endElement();
            }
        }
    }

    public void buildChildElementUnmarshallers(UnmarshallerChain chain, QNameMap handlers)
    {
        JAXBContextImpl context = chain.context;
        TypeRef e;
        Loader l;
        for(Iterator iterator = prop.getTypes().iterator(); iterator.hasNext(); handlers.put(e.getTagName(), new ChildLoader(l, acc)))
        {
            e = (TypeRef)iterator.next();
            JaxBeanInfo bi = context.getOrCreate((RuntimeTypeInfo)e.getTarget());
            l = bi.getLoader(context, !Modifier.isFinal(bi.jaxbType.getModifiers()));
            if(e.getDefaultValue() != null)
                l = new DefaultValueLoaderDecorator(l, e.getDefaultValue());
            if(nillable || chain.context.allNillable)
                l = new com.sun.xml.bind.v2.runtime.unmarshaller.XsiNilLoader.Single(l, acc);
        }

    }

    public PropertyKind getKind()
    {
        return PropertyKind.ELEMENT;
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
        QName aqname[] = acceptedElements;
        int i = aqname.length;
        for(int j = 0; j < i; j++)
        {
            QName n = aqname[j];
            if(n.getNamespaceURI().equals(nsUri) && n.getLocalPart().equals(localName))
                return acc;
        }

        return null;
    }

    private final Accessor acc;
    private final boolean nillable;
    private final QName acceptedElements[];
    private final Map typeNames = new HashMap();
    private RuntimeElementPropertyInfo prop;
    private final Name nullTagName;
}
