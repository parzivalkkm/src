// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayElementProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.*;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.util.*;
import javax.xml.bind.JAXBException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            ArrayERProperty, TagAndType, UnmarshallerChain, PropertyFactory

abstract class ArrayElementProperty extends ArrayERProperty
{

    protected ArrayElementProperty(JAXBContextImpl grammar, RuntimeElementPropertyInfo prop)
    {
        super(grammar, prop, prop.getXmlName(), prop.isCollectionNillable());
        refs = new HashMap();
        this.prop = prop;
        List types = prop.getTypes();
        Name n = null;
        Iterator iterator = types.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            RuntimeTypeRef typeRef = (RuntimeTypeRef)iterator.next();
            Class type = (Class)typeRef.getTarget().getType();
            if(type.isPrimitive())
                type = (Class)RuntimeUtil.primitiveToBox.get(type);
            JaxBeanInfo beanInfo = grammar.getOrCreate(typeRef.getTarget());
            TagAndType tt = new TagAndType(grammar.nameBuilder.createElementName(typeRef.getTagName()), beanInfo);
            typeMap.put(type, tt);
            refs.put(typeRef, beanInfo);
            if(typeRef.isNillable() && n == null)
                n = tt.tagName;
        } while(true);
        nillableTagName = n;
    }

    public void wrapUp()
    {
        super.wrapUp();
        refs = null;
        prop = null;
    }

    protected void serializeListBody(Object beanT, XMLSerializer w, Object list)
        throws IOException, XMLStreamException, SAXException, AccessorException
    {
        ListIterator itr = lister.iterator(list, w);
        boolean isIdref = itr instanceof com.sun.xml.bind.v2.runtime.reflect.Lister.IDREFSIterator;
        do
        {
            if(!itr.hasNext())
                break;
            try
            {
                Object item = itr.next();
                if(item != null)
                {
                    Class itemType = item.getClass();
                    if(isIdref)
                        itemType = ((com.sun.xml.bind.v2.runtime.reflect.Lister.IDREFSIterator)itr).last().getClass();
                    TagAndType tt;
                    for(tt = (TagAndType)typeMap.get(itemType); tt == null && itemType != null; tt = (TagAndType)typeMap.get(itemType))
                        itemType = itemType.getSuperclass();

                    if(tt == null)
                    {
                        w.startElement(((TagAndType)typeMap.values().iterator().next()).tagName, null);
                        w.childAsXsiType(item, fieldName, w.grammar.getBeanInfo(java/lang/Object), false);
                    } else
                    {
                        w.startElement(tt.tagName, null);
                        serializeItem(tt.beanInfo, item, w);
                    }
                    w.endElement();
                } else
                if(nillableTagName != null)
                {
                    w.startElement(nillableTagName, null);
                    w.writeXsiNilTrue();
                    w.endElement();
                }
            }
            catch(JAXBException e)
            {
                w.reportError(fieldName, e);
            }
        } while(true);
    }

    protected abstract void serializeItem(JaxBeanInfo jaxbeaninfo, Object obj, XMLSerializer xmlserializer)
        throws SAXException, AccessorException, IOException, XMLStreamException;

    public void createBodyUnmarshaller(UnmarshallerChain chain, QNameMap loaders)
    {
        int offset = chain.allocateOffset();
        Receiver recv = new ArrayERProperty.ReceiverImpl(this, offset);
        Name tagName;
        Loader item;
        for(Iterator iterator = prop.getTypes().iterator(); iterator.hasNext(); loaders.put(tagName, new ChildLoader(item, recv)))
        {
            RuntimeTypeRef typeRef = (RuntimeTypeRef)iterator.next();
            tagName = chain.context.nameBuilder.createElementName(typeRef.getTagName());
            item = createItemUnmarshaller(chain, typeRef);
            if(typeRef.isNillable() || chain.context.allNillable)
                item = new com.sun.xml.bind.v2.runtime.unmarshaller.XsiNilLoader.Array(item);
            if(typeRef.getDefaultValue() != null)
                item = new DefaultValueLoaderDecorator(item, typeRef.getDefaultValue());
        }

    }

    public final PropertyKind getKind()
    {
        return PropertyKind.ELEMENT;
    }

    private Loader createItemUnmarshaller(UnmarshallerChain chain, RuntimeTypeRef typeRef)
    {
        if(PropertyFactory.isLeaf(typeRef.getSource()))
        {
            com.sun.xml.bind.v2.runtime.Transducer xducer = typeRef.getTransducer();
            return new TextLoader(xducer);
        } else
        {
            return ((JaxBeanInfo)refs.get(typeRef)).getLoader(chain.context, true);
        }
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
label0:
        {
            if(wrapperTagName != null)
            {
                if(wrapperTagName.equals(nsUri, localName))
                    return acc;
                break label0;
            }
            Iterator iterator = typeMap.values().iterator();
            TagAndType tt;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                tt = (TagAndType)iterator.next();
            } while(!tt.tagName.equals(nsUri, localName));
            return new NullSafeAccessor(acc, lister);
        }
        return null;
    }

    private final Map typeMap = new HashMap();
    private Map refs;
    protected RuntimeElementPropertyInfo prop;
    private final Name nillableTagName;
}
