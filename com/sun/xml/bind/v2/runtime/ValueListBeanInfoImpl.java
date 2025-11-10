// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueListBeanInfoImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.WhiteSpaceProcessor;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.List;
import javax.xml.bind.JAXBException;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JaxBeanInfo, JAXBContextImpl, XMLSerializer, Transducer, 
//            Messages

final class ValueListBeanInfoImpl extends JaxBeanInfo
{

    public ValueListBeanInfoImpl(JAXBContextImpl owner, Class arrayType)
        throws JAXBException
    {
        super(owner, null, arrayType, false, true, false);
        itemType = jaxbType.getComponentType();
        xducer = owner.getBeanInfo(arrayType.getComponentType(), true).getTransducer();
        if(!$assertionsDisabled && xducer == null)
            throw new AssertionError();
        else
            return;
    }

    private Object toArray(List list)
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
            try
            {
                xducer.writeText(target, item, "arrayItem");
            }
            catch(AccessorException e)
            {
                target.reportError("arrayItem", e);
            }
        }

    }

    public final void serializeURIs(Object array, XMLSerializer target)
        throws SAXException
    {
        if(xducer.useNamespace())
        {
            int len = Array.getLength(array);
            for(int i = 0; i < len; i++)
            {
                Object item = Array.get(array, i);
                try
                {
                    xducer.declareNamespace(item, target);
                }
                catch(AccessorException e)
                {
                    target.reportError("arrayItem", e);
                }
            }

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
        throw new UnsupportedOperationException();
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
        throws SAXException
    {
        target.reportError(new ValidationEventImpl(1, Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(new Object[] {
            array.getClass().getName()
        }), null, null));
    }

    public final Transducer getTransducer()
    {
        return null;
    }

    public final Loader getLoader(JAXBContextImpl context, boolean typeSubstitutionCapable)
    {
        return loader;
    }

    private final Class itemType;
    private final Transducer xducer;
    private final Loader loader = new Loader(true) {

        public void text(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, CharSequence text)
            throws SAXException
        {
            List r = new FinalArrayList();
            int idx = 0;
            int len = text.length();
            do
            {
                int p;
                for(p = idx; p < len && !WhiteSpaceProcessor.isWhiteSpace(text.charAt(p)); p++);
                CharSequence token = text.subSequence(idx, p);
                if(!token.equals(""))
                    try
                    {
                        r.add(xducer.parse(token));
                    }
                    catch(AccessorException e)
                    {
                        handleGenericException(e, true);
                        continue;
                    }
                if(p == len)
                    break;
                for(; p < len && WhiteSpaceProcessor.isWhiteSpace(text.charAt(p)); p++);
                if(p == len)
                    break;
                idx = p;
            } while(true);
            state.setTarget(toArray(r));
        }

        final ValueListBeanInfoImpl this$0;

            
            {
                this.this$0 = ValueListBeanInfoImpl.this;
                super(expectText);
            }
    }
;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/ValueListBeanInfoImpl.desiredAssertionStatus();



}
