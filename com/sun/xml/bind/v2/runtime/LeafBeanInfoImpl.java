// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeafBeanInfoImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.runtime.RuntimeLeafInfo;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.TextLoader;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import com.sun.xml.bind.v2.runtime.unmarshaller.XsiTypeLoader;
import java.io.IOException;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JaxBeanInfo, JAXBContextImpl, NameBuilder, Transducer, 
//            Name, XMLSerializer, Messages

final class LeafBeanInfoImpl extends JaxBeanInfo
{

    public LeafBeanInfoImpl(JAXBContextImpl grammar, RuntimeLeafInfo li)
    {
        super(grammar, li, li.getClazz(), li.getTypeNames(), li.isElement(), true, false);
        xducer = li.getTransducer();
        loader = new TextLoader(xducer);
        if(isElement())
            tagName = grammar.nameBuilder.createElementName(li.getElementName());
        else
            tagName = null;
    }

    public QName getTypeName(Object instance)
    {
        QName tn = xducer.getTypeName(instance);
        if(tn != null)
            return tn;
        else
            return super.getTypeName(instance);
    }

    public final String getElementNamespaceURI(Object t)
    {
        return tagName.nsUri;
    }

    public final String getElementLocalName(Object t)
    {
        return tagName.localName;
    }

    public Object createInstance(UnmarshallingContext context)
    {
        throw new UnsupportedOperationException();
    }

    public final boolean reset(Object bean, UnmarshallingContext context)
    {
        return false;
    }

    public final String getId(Object bean, XMLSerializer target)
    {
        return null;
    }

    public final void serializeBody(Object bean, XMLSerializer w)
        throws SAXException, IOException, XMLStreamException
    {
        try
        {
            xducer.writeText(w, bean, null);
        }
        catch(AccessorException e)
        {
            w.reportError(null, e);
        }
    }

    public final void serializeAttributes(Object obj, XMLSerializer xmlserializer)
    {
    }

    public final void serializeRoot(Object bean, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        if(tagName == null)
        {
            target.reportError(new ValidationEventImpl(1, Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(new Object[] {
                bean.getClass().getName()
            }), null, null));
        } else
        {
            target.startElement(tagName, bean);
            target.childAsSoleContent(bean, null);
            target.endElement();
        }
    }

    public final void serializeURIs(Object bean, XMLSerializer target)
        throws SAXException
    {
        if(xducer.useNamespace())
            try
            {
                xducer.declareNamespace(bean, target);
            }
            catch(AccessorException e)
            {
                target.reportError(null, e);
            }
    }

    public final Loader getLoader(JAXBContextImpl context, boolean typeSubstitutionCapable)
    {
        if(typeSubstitutionCapable)
            return loaderWithSubst;
        else
            return loader;
    }

    public Transducer getTransducer()
    {
        return xducer;
    }

    private final Loader loader;
    private final Loader loaderWithSubst = new XsiTypeLoader(this);
    private final Transducer xducer;
    private final Name tagName;
}
