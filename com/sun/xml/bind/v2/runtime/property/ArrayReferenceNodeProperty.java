// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayReferenceNodeProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.core.WildcardMode;
import com.sun.xml.bind.v2.model.runtime.RuntimeElement;
import com.sun.xml.bind.v2.model.runtime.RuntimeReferencePropertyInfo;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.*;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import javax.xml.bind.JAXBException;
import javax.xml.bind.annotation.DomHandler;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            ArrayERProperty, UnmarshallerChain

class ArrayReferenceNodeProperty extends ArrayERProperty
{
    private static final class MixedTextLoader extends Loader
    {

        public void text(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, CharSequence text)
            throws SAXException
        {
            if(text.length() != 0)
                recv.receive(state, text.toString());
        }

        private final Receiver recv;

        public MixedTextLoader(Receiver recv)
        {
            super(true);
            this.recv = recv;
        }
    }


    public ArrayReferenceNodeProperty(JAXBContextImpl p, RuntimeReferencePropertyInfo prop)
    {
        super(p, prop, prop.getXmlName(), prop.isCollectionNillable());
        RuntimeElement e;
        JaxBeanInfo bi;
        for(Iterator iterator = prop.getElements().iterator(); iterator.hasNext(); expectedElements.put(e.getElementName().getNamespaceURI(), e.getElementName().getLocalPart(), bi))
        {
            e = (RuntimeElement)iterator.next();
            bi = p.getOrCreate(e);
        }

        isMixed = prop.isMixed();
        if(prop.getWildcard() != null)
        {
            domHandler = (DomHandler)ClassFactory.create((Class)prop.getDOMHandler());
            wcMode = prop.getWildcard();
        } else
        {
            domHandler = null;
            wcMode = null;
        }
    }

    protected final void serializeListBody(Object o, XMLSerializer w, Object list)
        throws IOException, XMLStreamException, SAXException
    {
        ListIterator itr = lister.iterator(list, w);
        do
        {
            if(!itr.hasNext())
                break;
            try
            {
                Object item = itr.next();
                if(item != null)
                    if(isMixed && item.getClass() == java/lang/String)
                    {
                        w.text((String)item, null);
                    } else
                    {
                        JaxBeanInfo bi = w.grammar.getBeanInfo(item, true);
                        if(bi.jaxbType == java/lang/Object && domHandler != null)
                            w.writeDom(item, domHandler, o, fieldName);
                        else
                            bi.serializeRoot(item, w);
                    }
            }
            catch(JAXBException e)
            {
                w.reportError(fieldName, e);
            }
        } while(true);
    }

    public void createBodyUnmarshaller(UnmarshallerChain chain, QNameMap loaders)
    {
        int offset = chain.allocateOffset();
        Receiver recv = new ArrayERProperty.ReceiverImpl(this, offset);
        com.sun.xml.bind.v2.util.QNameMap.Entry n;
        JaxBeanInfo beanInfo;
        for(Iterator iterator = expectedElements.entrySet().iterator(); iterator.hasNext(); loaders.put(n.nsUri, n.localName, new ChildLoader(beanInfo.getLoader(chain.context, true), recv)))
        {
            n = (com.sun.xml.bind.v2.util.QNameMap.Entry)iterator.next();
            beanInfo = (JaxBeanInfo)n.getValue();
        }

        if(isMixed)
            loaders.put(TEXT_HANDLER, new ChildLoader(new MixedTextLoader(recv), null));
        if(domHandler != null)
            loaders.put(CATCH_ALL, new ChildLoader(new WildcardLoader(domHandler, wcMode), recv));
    }

    public PropertyKind getKind()
    {
        return PropertyKind.REFERENCE;
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
        if(wrapperTagName != null)
        {
            if(wrapperTagName.equals(nsUri, localName))
                return acc;
        } else
        if(expectedElements.containsKey(nsUri, localName))
            return acc;
        return null;
    }

    private final QNameMap expectedElements = new QNameMap();
    private final boolean isMixed;
    private final DomHandler domHandler;
    private final WildcardMode wcMode;
}
