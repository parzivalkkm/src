// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransducedAccessor.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.istack.SAXException2;
import com.sun.xml.bind.WhiteSpaceProcessor;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.ID;
import com.sun.xml.bind.v2.model.impl.RuntimeModelBuilder;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.RuntimeNonElementRef;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.Callable;
import javax.xml.bind.JAXBException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            ListTransducedAccessorImpl, Utils, Lister, DefaultTransducedAccessor, 
//            Accessor, Messages

public abstract class TransducedAccessor
{
    private static final class IDREFTransducedAccessorImpl extends DefaultTransducedAccessor
    {

        public String print(Object bean)
            throws AccessorException, SAXException
        {
            Object target = acc.get(bean);
            if(target == null)
                return null;
            XMLSerializer w = XMLSerializer.getInstance();
            try
            {
                String id = w.grammar.getBeanInfo(target, true).getId(target, w);
                if(id == null)
                    w.errorMissingId(target);
                return id;
            }
            catch(JAXBException e)
            {
                w.reportError(null, e);
            }
            return null;
        }

        private void assign(Object bean, Object t, UnmarshallingContext context)
            throws AccessorException
        {
            if(!targetType.isInstance(t))
                context.handleError(Messages.UNASSIGNABLE_TYPE.format(new Object[] {
                    targetType, t.getClass()
                }));
            else
                acc.set(bean, t);
        }

        public void parse(final Object bean, CharSequence lexical)
            throws AccessorException, SAXException
        {
            final String idref = WhiteSpaceProcessor.trim(lexical).toString();
            final UnmarshallingContext context = UnmarshallingContext.getInstance();
            final Callable callable = context.getObjectFromId(idref, acc.valueType);
            if(callable == null)
            {
                context.errorUnresolvedIDREF(bean, idref, context.getLocator());
                return;
            }
            Object t;
            try
            {
                t = callable.call();
            }
            catch(SAXException e)
            {
                throw e;
            }
            catch(RuntimeException e)
            {
                throw e;
            }
            catch(Exception e)
            {
                throw new SAXException2(e);
            }
            if(t != null)
            {
                assign(bean, t, context);
            } else
            {
                final LocatorEx loc = new com.sun.xml.bind.v2.runtime.unmarshaller.LocatorEx.Snapshot(context.getLocator());
                context.addPatcher(new Patcher() {

                    public void run()
                        throws SAXException
                    {
                        try
                        {
                            Object t = callable.call();
                            if(t == null)
                                context.errorUnresolvedIDREF(bean, idref, loc);
                            else
                                assign(bean, t, context);
                        }
                        catch(AccessorException e)
                        {
                            context.handleError(e);
                        }
                        catch(SAXException e)
                        {
                            throw e;
                        }
                        catch(RuntimeException e)
                        {
                            throw e;
                        }
                        catch(Exception e)
                        {
                            throw new SAXException2(e);
                        }
                    }

                    final Callable val$callable;
                    final UnmarshallingContext val$context;
                    final Object val$bean;
                    final String val$idref;
                    final LocatorEx val$loc;
                    final IDREFTransducedAccessorImpl this$0;

                
                {
                    this.this$0 = IDREFTransducedAccessorImpl.this;
                    callable = callable1;
                    context = unmarshallingcontext;
                    bean = obj;
                    idref = s;
                    loc = locatorex;
                    super();
                }
                }
);
            }
        }

        public boolean hasValue(Object bean)
            throws AccessorException
        {
            return acc.get(bean) != null;
        }

        public volatile CharSequence print(Object obj)
            throws AccessorException, SAXException
        {
            return print(obj);
        }

        private final Accessor acc;
        private final Class targetType;


        public IDREFTransducedAccessorImpl(Accessor acc)
        {
            this.acc = acc;
            targetType = acc.getValueType();
        }
    }

    public static class CompositeTransducedAccessorImpl extends TransducedAccessor
    {

        public CharSequence print(Object bean)
            throws AccessorException
        {
            Object o = acc.get(bean);
            if(o == null)
                return null;
            else
                return xducer.print(o);
        }

        public void parse(Object bean, CharSequence lexical)
            throws AccessorException, SAXException
        {
            acc.set(bean, xducer.parse(lexical));
        }

        public boolean hasValue(Object bean)
            throws AccessorException
        {
            return acc.getUnadapted(bean) != null;
        }

        public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
            throws SAXException, AccessorException, IOException, XMLStreamException
        {
            xducer.writeLeafElement(w, tagName, acc.get(o), fieldName);
        }

        public void writeText(XMLSerializer w, Object o, String fieldName)
            throws AccessorException, SAXException, IOException, XMLStreamException
        {
            xducer.writeText(w, acc.get(o), fieldName);
        }

        protected final Transducer xducer;
        protected final Accessor acc;

        public CompositeTransducedAccessorImpl(JAXBContextImpl context, Transducer xducer, Accessor acc)
        {
            this.xducer = xducer;
            this.acc = acc.optimize(context);
        }
    }

    static class CompositeContextDependentTransducedAccessorImpl extends CompositeTransducedAccessorImpl
    {

        public boolean useNamespace()
        {
            return true;
        }

        public void declareNamespace(Object bean, XMLSerializer w)
            throws AccessorException
        {
            Object o = acc.get(bean);
            if(o != null)
                xducer.declareNamespace(o, w);
        }

        public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
            throws SAXException, AccessorException, IOException, XMLStreamException
        {
            w.startElement(tagName, null);
            declareNamespace(o, w);
            w.endNamespaceDecls(null);
            w.endAttributes();
            xducer.writeText(w, acc.get(o), fieldName);
            w.endElement();
        }

        static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/reflect/TransducedAccessor.desiredAssertionStatus();


        public CompositeContextDependentTransducedAccessorImpl(JAXBContextImpl context, Transducer xducer, Accessor acc)
        {
            super(context, xducer, acc);
            if(!$assertionsDisabled && !xducer.useNamespace())
                throw new AssertionError();
            else
                return;
        }
    }


    public TransducedAccessor()
    {
    }

    public boolean useNamespace()
    {
        return false;
    }

    public void declareNamespace(Object obj, XMLSerializer xmlserializer)
        throws AccessorException, SAXException
    {
    }

    public abstract CharSequence print(Object obj)
        throws AccessorException, SAXException;

    public abstract void parse(Object obj, CharSequence charsequence)
        throws AccessorException, SAXException;

    public abstract boolean hasValue(Object obj)
        throws AccessorException;

    public static TransducedAccessor get(JAXBContextImpl context, RuntimeNonElementRef ref)
    {
        Transducer xducer = RuntimeModelBuilder.createTransducer(ref);
        RuntimePropertyInfo prop = ref.getSource();
        if(prop.isCollection())
            return new ListTransducedAccessorImpl(xducer, prop.getAccessor(), Lister.create((Type)Utils.REFLECTION_NAVIGATOR.erasure(prop.getRawType()), prop.id(), prop.getAdapter()));
        if(prop.id() == ID.IDREF)
            return new IDREFTransducedAccessorImpl(prop.getAccessor());
        if(xducer.useNamespace())
            return new CompositeContextDependentTransducedAccessorImpl(context, xducer, prop.getAccessor());
        else
            return new CompositeTransducedAccessorImpl(context, xducer, prop.getAccessor());
    }

    public abstract void writeLeafElement(XMLSerializer xmlserializer, Name name, Object obj, String s)
        throws SAXException, AccessorException, IOException, XMLStreamException;

    public abstract void writeText(XMLSerializer xmlserializer, Object obj, String s)
        throws AccessorException, SAXException, IOException, XMLStreamException;
}
