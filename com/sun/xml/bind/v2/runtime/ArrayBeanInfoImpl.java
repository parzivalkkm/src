// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBeanInfoImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.v2.model.runtime.RuntimeArrayInfo;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.Receiver;
import com.sun.xml.bind.v2.runtime.unmarshaller.TagName;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.*;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JaxBeanInfo, JAXBContextImpl, XMLSerializer, Messages, 
//            Transducer

final class ArrayBeanInfoImpl extends JaxBeanInfo
{
    private final class ArrayLoader extends Loader
        implements Receiver
    {

        public void startElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
        {
            state.setTarget(new ArrayList());
        }

        public void leaveElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
        {
            state.setTarget(toArray((List)state.getTarget()));
        }

        public void childElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            if(ea.matches("", "item"))
            {
                state.setLoader(itemLoader);
                state.setReceiver(this);
            } else
            {
                super.childElement(state, ea);
            }
        }

        public Collection getExpectedChildElements()
        {
            return Collections.singleton(new QName("", "item"));
        }

        public void receive(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, Object o)
        {
            ((List)state.getTarget()).add(o);
        }

        private final Loader itemLoader;
        final ArrayBeanInfoImpl this$0;

        public ArrayLoader(JAXBContextImpl owner)
        {
            this$0 = ArrayBeanInfoImpl.this;
            super(false);
            itemLoader = itemBeanInfo.getLoader(owner, true);
        }
    }


    public ArrayBeanInfoImpl(JAXBContextImpl owner, RuntimeArrayInfo rai)
    {
        super(owner, rai, rai.getType(), rai.getTypeName(), false, true, false);
        itemType = jaxbType.getComponentType();
        itemBeanInfo = owner.getOrCreate(rai.getItemType());
    }

    protected void link(JAXBContextImpl grammar)
    {
        getLoader(grammar, false);
        super.link(grammar);
    }

    protected Object toArray(List list)
    {
        int len = list.size();
        Object array = Array.newInstance(itemType, len);
        for(int i = 0; i < len; i++)
            Array.set(array, i, list.get(i));

        return array;
    }

    public void serializeBody(Object array, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        int len = Array.getLength(array);
        for(int i = 0; i < len; i++)
        {
            Object item = Array.get(array, i);
            target.startElement("", "item", null, null);
            if(item == null)
                target.writeXsiNilTrue();
            else
                target.childAsXsiType(item, "arrayItem", itemBeanInfo, false);
            target.endElement();
        }

    }

    public final String getElementNamespaceURI(Object array)
    {
        throw new UnsupportedOperationException();
    }

    public final String getElementLocalName(Object array)
    {
        throw new UnsupportedOperationException();
    }

    public final Object createInstance(UnmarshallingContext context)
    {
        return new ArrayList();
    }

    public final boolean reset(Object array, UnmarshallingContext context)
    {
        return false;
    }

    public final String getId(Object array, XMLSerializer target)
    {
        return null;
    }

    public final void serializeAttributes(Object obj, XMLSerializer xmlserializer)
    {
    }

    public final void serializeRoot(Object array, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        target.reportError(new ValidationEventImpl(1, Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(new Object[] {
            array.getClass().getName()
        }), null, null));
    }

    public final void serializeURIs(Object obj, XMLSerializer xmlserializer)
    {
    }

    public final Transducer getTransducer()
    {
        return null;
    }

    public final Loader getLoader(JAXBContextImpl context, boolean typeSubstitutionCapable)
    {
        if(loader == null)
            loader = new ArrayLoader(context);
        return loader;
    }

    private final Class itemType;
    private final JaxBeanInfo itemBeanInfo;
    private Loader loader;

}
