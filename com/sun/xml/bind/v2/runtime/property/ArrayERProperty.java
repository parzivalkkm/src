// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayERProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.Lister;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.util.Collection;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            ArrayProperty, UnmarshallerChain, StructureLoaderBuilder

abstract class ArrayERProperty extends ArrayProperty
{
    protected final class ReceiverImpl
        implements Receiver
    {

        public void receive(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, Object o)
            throws SAXException
        {
            state.getContext().getScope(offset).add(acc, lister, o);
        }

        private final int offset;
        final ArrayERProperty this$0;

        protected ReceiverImpl(int offset)
        {
            this.this$0 = ArrayERProperty.this;
            super();
            this.offset = offset;
        }
    }

    private static final class ItemsLoader extends Loader
    {

        public void startElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            UnmarshallingContext context = state.getContext();
            context.startScope(1);
            state.setTarget(state.getPrev().getTarget());
            context.getScope(0).start(acc, lister);
        }

        public void childElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            ChildLoader child = (ChildLoader)children.get(ea.uri, ea.local);
            if(child == null)
                child = (ChildLoader)children.get(StructureLoaderBuilder.CATCH_ALL);
            if(child == null)
            {
                super.childElement(state, ea);
                return;
            } else
            {
                state.setLoader(child.loader);
                state.setReceiver(child.receiver);
                return;
            }
        }

        public void leaveElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            state.getContext().endScope(1);
        }

        public Collection getExpectedChildElements()
        {
            return children.keySet();
        }

        private final Accessor acc;
        private final Lister lister;
        private final QNameMap children;

        public ItemsLoader(Accessor acc, Lister lister, QNameMap children)
        {
            super(false);
            this.acc = acc;
            this.lister = lister;
            this.children = children;
        }
    }


    protected ArrayERProperty(JAXBContextImpl grammar, RuntimePropertyInfo prop, QName tagName, boolean isWrapperNillable)
    {
        super(grammar, prop);
        if(tagName == null)
            wrapperTagName = null;
        else
            wrapperTagName = grammar.nameBuilder.createElementName(tagName);
        this.isWrapperNillable = isWrapperNillable;
    }

    public final void serializeBody(Object o, XMLSerializer w, Object outerPeer)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        Object list = acc.get(o);
        if(list != null)
        {
            if(wrapperTagName != null)
            {
                w.startElement(wrapperTagName, null);
                w.endNamespaceDecls(list);
                w.endAttributes();
            }
            serializeListBody(o, w, list);
            if(wrapperTagName != null)
                w.endElement();
        } else
        if(isWrapperNillable)
        {
            w.startElement(wrapperTagName, null);
            w.writeXsiNilTrue();
            w.endElement();
        }
    }

    protected abstract void serializeListBody(Object obj, XMLSerializer xmlserializer, Object obj1)
        throws IOException, XMLStreamException, SAXException, AccessorException;

    protected abstract void createBodyUnmarshaller(UnmarshallerChain unmarshallerchain, QNameMap qnamemap);

    public final void buildChildElementUnmarshallers(UnmarshallerChain chain, QNameMap loaders)
    {
        if(wrapperTagName != null)
        {
            UnmarshallerChain c = new UnmarshallerChain(chain.context);
            QNameMap m = new QNameMap();
            createBodyUnmarshaller(c, m);
            Loader loader = new ItemsLoader(acc, lister, m);
            if(isWrapperNillable || chain.context.allNillable)
                loader = new XsiNilLoader(loader);
            loaders.put(wrapperTagName, new ChildLoader(loader, null));
        } else
        {
            createBodyUnmarshaller(chain, loaders);
        }
    }

    protected final Name wrapperTagName;
    protected final boolean isWrapperNillable;
}
