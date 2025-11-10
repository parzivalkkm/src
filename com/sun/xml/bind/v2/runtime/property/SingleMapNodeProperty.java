// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleMapNodeProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.RuntimeMapPropertyInfo;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.util.*;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            PropertyImpl, Utils, UnmarshallerChain

final class SingleMapNodeProperty extends PropertyImpl
{
    private static final class Stack
    {

        private static void push(ThreadLocal holder, Object value)
        {
            Stack parent = (Stack)holder.get();
            if(parent == null)
                holder.set(new Stack(value));
            else
                holder.set(new Stack(parent, value));
        }

        private static Object pop(ThreadLocal holder)
        {
            Stack current = (Stack)holder.get();
            if(current.parent == null)
                holder.remove();
            else
                holder.set(current.parent);
            return current.value;
        }

        private Stack parent;
        private Object value;



        private Stack(Stack parent, Object value)
        {
            this.parent = parent;
            this.value = value;
        }

        private Stack(Object value)
        {
            this.value = value;
        }
    }

    private static final class ReceiverImpl
        implements Receiver
    {

        public void receive(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, Object o)
        {
            ((Object[])state.getTarget())[index] = o;
        }

        private final int index;

        public ReceiverImpl(int index)
        {
            this.index = index;
        }
    }


    public SingleMapNodeProperty(JAXBContextImpl context, RuntimeMapPropertyInfo prop)
    {
        super(context, prop);
        acc = prop.getAccessor().optimize(context);
        tagName = context.nameBuilder.createElementName(prop.getXmlName());
        entryTag = context.nameBuilder.createElementName("", "entry");
        keyTag = context.nameBuilder.createElementName("", "key");
        valueTag = context.nameBuilder.createElementName("", "value");
        nillable = prop.isCollectionNillable();
        keyBeanInfo = context.getOrCreate(prop.getKeyType());
        valueBeanInfo = context.getOrCreate(prop.getValueType());
        Class sig = (Class)Utils.REFLECTION_NAVIGATOR.erasure(prop.getRawType());
        mapImplClass = ClassFactory.inferImplClass(sig, knownImplClasses);
    }

    public void reset(Object bean)
        throws AccessorException
    {
        acc.set(bean, null);
    }

    public String getIdValue(Object bean)
    {
        return null;
    }

    public PropertyKind getKind()
    {
        return PropertyKind.MAP;
    }

    public void buildChildElementUnmarshallers(UnmarshallerChain chain, QNameMap handlers)
    {
        keyLoader = keyBeanInfo.getLoader(chain.context, true);
        valueLoader = valueBeanInfo.getLoader(chain.context, true);
        handlers.put(tagName, new ChildLoader(itemsLoader, null));
    }

    public void serializeBody(Object o, XMLSerializer w, Object outerPeer)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        Map v = (Map)acc.get(o);
        if(v != null)
        {
            bareStartTag(w, tagName, v);
            for(Iterator iterator = v.entrySet().iterator(); iterator.hasNext(); w.endElement())
            {
                java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
                bareStartTag(w, entryTag, null);
                Object key = e.getKey();
                if(key != null)
                {
                    w.startElement(keyTag, key);
                    w.childAsXsiType(key, fieldName, keyBeanInfo, false);
                    w.endElement();
                }
                Object value = e.getValue();
                if(value != null)
                {
                    w.startElement(valueTag, value);
                    w.childAsXsiType(value, fieldName, valueBeanInfo, false);
                    w.endElement();
                }
            }

            w.endElement();
        } else
        if(nillable)
        {
            w.startElement(tagName, null);
            w.writeXsiNilTrue();
            w.endElement();
        }
    }

    private void bareStartTag(XMLSerializer w, Name tagName, Object peer)
        throws IOException, XMLStreamException, SAXException
    {
        w.startElement(tagName, peer);
        w.endNamespaceDecls(peer);
        w.endAttributes();
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
        if(tagName.equals(nsUri, localName))
            return acc;
        else
            return null;
    }

    private final Accessor acc;
    private final Name tagName;
    private final Name entryTag;
    private final Name keyTag;
    private final Name valueTag;
    private final boolean nillable;
    private JaxBeanInfo keyBeanInfo;
    private JaxBeanInfo valueBeanInfo;
    private final Class mapImplClass;
    private static final Class knownImplClasses[] = {
        java/util/HashMap, java/util/TreeMap, java/util/LinkedHashMap
    };
    private Loader keyLoader;
    private Loader valueLoader;
    private final Loader itemsLoader = new Loader(false) {

        public void startElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            try
            {
                Object target = state.getPrev().getTarget();
                Map mapValue = (Map)acc.get(target);
                if(mapValue == null)
                    mapValue = (Map)ClassFactory.create(mapImplClass);
                else
                    mapValue.clear();
                Stack.push(this.target, target);
                Stack.push(map, mapValue);
                state.setTarget(mapValue);
            }
            catch(AccessorException e)
            {
                handleGenericException(e, true);
                state.setTarget(new HashMap());
            }
        }

        public void leaveElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            super.leaveElement(state, ea);
            try
            {
                acc.set(Stack.pop(target), Stack.pop(map));
            }
            catch(AccessorException ex)
            {
                handleGenericException(ex, true);
            }
        }

        public void childElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            if(ea.matches(entryTag))
                state.setLoader(entryLoader);
            else
                super.childElement(state, ea);
        }

        public Collection getExpectedChildElements()
        {
            return Collections.singleton(entryTag.toQName());
        }

        private ThreadLocal target;
        private ThreadLocal map;
        final SingleMapNodeProperty this$0;

            
            {
                this.this$0 = SingleMapNodeProperty.this;
                super(expectText);
                target = new ThreadLocal();
                map = new ThreadLocal();
            }
    }
;
    private final Loader entryLoader = new Loader(false) {

        public void startElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
        {
            state.setTarget(((Object) (new Object[2])));
        }

        public void leaveElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
        {
            Object keyValue[] = (Object[])state.getTarget();
            Map map = (Map)state.getPrev().getTarget();
            map.put(keyValue[0], keyValue[1]);
        }

        public void childElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            if(ea.matches(keyTag))
            {
                state.setLoader(keyLoader);
                state.setReceiver(SingleMapNodeProperty.keyReceiver);
                return;
            }
            if(ea.matches(valueTag))
            {
                state.setLoader(valueLoader);
                state.setReceiver(SingleMapNodeProperty.valueReceiver);
                return;
            } else
            {
                super.childElement(state, ea);
                return;
            }
        }

        public Collection getExpectedChildElements()
        {
            return Arrays.asList(new QName[] {
                keyTag.toQName(), valueTag.toQName()
            });
        }

        final SingleMapNodeProperty this$0;

            
            {
                this.this$0 = SingleMapNodeProperty.this;
                super(expectText);
            }
    }
;
    private static final Receiver keyReceiver = new ReceiverImpl(0);
    private static final Receiver valueReceiver = new ReceiverImpl(1);











}
