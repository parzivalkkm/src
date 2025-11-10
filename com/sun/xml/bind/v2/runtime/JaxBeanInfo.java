// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JaxBeanInfo.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.Util;
import com.sun.xml.bind.v2.model.runtime.RuntimeTypeInfo;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallerImpl;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            LifecycleMethods, JAXBContextImpl, Messages, XMLSerializer, 
//            Transducer

public abstract class JaxBeanInfo
{

    protected JaxBeanInfo(JAXBContextImpl grammar, RuntimeTypeInfo rti, Class jaxbType, QName typeNames[], boolean isElement, boolean isImmutable, boolean hasLifecycleEvents)
    {
        this(grammar, rti, jaxbType, typeNames, isElement, isImmutable, hasLifecycleEvents);
    }

    protected JaxBeanInfo(JAXBContextImpl grammar, RuntimeTypeInfo rti, Class jaxbType, QName typeName, boolean isElement, boolean isImmutable, boolean hasLifecycleEvents)
    {
        this(grammar, rti, jaxbType, typeName, isElement, isImmutable, hasLifecycleEvents);
    }

    protected JaxBeanInfo(JAXBContextImpl grammar, RuntimeTypeInfo rti, Class jaxbType, boolean isElement, boolean isImmutable, boolean hasLifecycleEvents)
    {
        this(grammar, rti, jaxbType, null, isElement, isImmutable, hasLifecycleEvents);
    }

    private JaxBeanInfo(JAXBContextImpl grammar, RuntimeTypeInfo rti, Class jaxbType, Object typeName, boolean isElement, boolean isImmutable, boolean hasLifecycleEvents)
    {
        isNilIncluded = false;
        lcm = null;
        grammar.beanInfos.put(rti, this);
        this.jaxbType = jaxbType;
        this.typeName = typeName;
        flag = (short)((isElement ? 1 : 0) | (isImmutable ? 2 : 0) | (hasLifecycleEvents ? 0x80 : 0));
    }

    public final boolean hasBeforeUnmarshalMethod()
    {
        return (flag & 8) != 0;
    }

    public final boolean hasAfterUnmarshalMethod()
    {
        return (flag & 0x10) != 0;
    }

    public final boolean hasBeforeMarshalMethod()
    {
        return (flag & 0x20) != 0;
    }

    public final boolean hasAfterMarshalMethod()
    {
        return (flag & 0x40) != 0;
    }

    public final boolean isElement()
    {
        return (flag & 1) != 0;
    }

    public final boolean isImmutable()
    {
        return (flag & 2) != 0;
    }

    public final boolean hasElementOnlyContentModel()
    {
        return (flag & 4) != 0;
    }

    protected final void hasElementOnlyContentModel(boolean value)
    {
        if(value)
            flag |= 4;
        else
            flag &= 0xfffb;
    }

    public boolean isNilIncluded()
    {
        return isNilIncluded;
    }

    public boolean lookForLifecycleMethods()
    {
        return (flag & 0x80) != 0;
    }

    public abstract String getElementNamespaceURI(Object obj);

    public abstract String getElementLocalName(Object obj);

    public Collection getTypeNames()
    {
        if(typeName == null)
            return Collections.emptyList();
        if(typeName instanceof QName)
            return Collections.singletonList((QName)typeName);
        else
            return Arrays.asList((QName[])typeName);
    }

    public QName getTypeName(Object instance)
    {
        if(typeName == null)
            return null;
        if(typeName instanceof QName)
            return (QName)typeName;
        else
            return ((QName[])typeName)[0];
    }

    public abstract Object createInstance(UnmarshallingContext unmarshallingcontext)
        throws IllegalAccessException, InvocationTargetException, InstantiationException, SAXException;

    public abstract boolean reset(Object obj, UnmarshallingContext unmarshallingcontext)
        throws SAXException;

    public abstract String getId(Object obj, XMLSerializer xmlserializer)
        throws SAXException;

    public abstract void serializeBody(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException;

    public abstract void serializeAttributes(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException;

    public abstract void serializeRoot(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException;

    public abstract void serializeURIs(Object obj, XMLSerializer xmlserializer)
        throws SAXException;

    public abstract Loader getLoader(JAXBContextImpl jaxbcontextimpl, boolean flag1);

    public abstract Transducer getTransducer();

    protected void link(JAXBContextImpl jaxbcontextimpl)
    {
    }

    public void wrapUp()
    {
    }

    private Method[] getDeclaredMethods(final Class c)
    {
        return (Method[])AccessController.doPrivileged(new PrivilegedAction() {

            public Method[] run()
            {
                return c.getDeclaredMethods();
            }

            public volatile Object run()
            {
                return run();
            }

            final Class val$c;
            final JaxBeanInfo this$0;

            
            {
                this.this$0 = JaxBeanInfo.this;
                c = class1;
                super();
            }
        }
);
    }

    protected final void setLifecycleFlags()
    {
        try
        {
            Class jt = jaxbType;
            if(lcm == null)
                lcm = new LifecycleMethods();
            for(; jt != null; jt = jt.getSuperclass())
            {
                Method amethod[] = getDeclaredMethods(jt);
                int i = amethod.length;
                for(int j = 0; j < i; j++)
                {
                    Method m = amethod[j];
                    String name = m.getName();
                    if(lcm.beforeUnmarshal == null && name.equals("beforeUnmarshal") && match(m, unmarshalEventParams))
                        cacheLifecycleMethod(m, (short)8);
                    if(lcm.afterUnmarshal == null && name.equals("afterUnmarshal") && match(m, unmarshalEventParams))
                        cacheLifecycleMethod(m, (short)16);
                    if(lcm.beforeMarshal == null && name.equals("beforeMarshal") && match(m, marshalEventParams))
                        cacheLifecycleMethod(m, (short)32);
                    if(lcm.afterMarshal == null && name.equals("afterMarshal") && match(m, marshalEventParams))
                        cacheLifecycleMethod(m, (short)64);
                }

            }

        }
        catch(SecurityException e)
        {
            logger.log(Level.WARNING, Messages.UNABLE_TO_DISCOVER_EVENTHANDLER.format(new Object[] {
                jaxbType.getName(), e
            }), e);
        }
    }

    private boolean match(Method m, Class params[])
    {
        return Arrays.equals(m.getParameterTypes(), params);
    }

    private void cacheLifecycleMethod(Method m, short lifecycleFlag)
    {
        if(lcm == null)
            lcm = new LifecycleMethods();
        m.setAccessible(true);
        flag |= lifecycleFlag;
        switch(lifecycleFlag)
        {
        case 8: // '\b'
            lcm.beforeUnmarshal = m;
            break;

        case 16: // '\020'
            lcm.afterUnmarshal = m;
            break;

        case 32: // ' '
            lcm.beforeMarshal = m;
            break;

        case 64: // '@'
            lcm.afterMarshal = m;
            break;
        }
    }

    public final LifecycleMethods getLifecycleMethods()
    {
        return lcm;
    }

    public final void invokeBeforeUnmarshalMethod(UnmarshallerImpl unm, Object child, Object parent)
        throws SAXException
    {
        Method m = getLifecycleMethods().beforeUnmarshal;
        invokeUnmarshallCallback(m, child, unm, parent);
    }

    public final void invokeAfterUnmarshalMethod(UnmarshallerImpl unm, Object child, Object parent)
        throws SAXException
    {
        Method m = getLifecycleMethods().afterUnmarshal;
        invokeUnmarshallCallback(m, child, unm, parent);
    }

    private void invokeUnmarshallCallback(Method m, Object child, UnmarshallerImpl unm, Object parent)
        throws SAXException
    {
        try
        {
            m.invoke(child, new Object[] {
                unm, parent
            });
        }
        catch(IllegalAccessException e)
        {
            UnmarshallingContext.getInstance().handleError(e, false);
        }
        catch(InvocationTargetException e)
        {
            UnmarshallingContext.getInstance().handleError(e, false);
        }
    }

    protected boolean isNilIncluded;
    protected short flag;
    private static final short FLAG_IS_ELEMENT = 1;
    private static final short FLAG_IS_IMMUTABLE = 2;
    private static final short FLAG_HAS_ELEMENT_ONLY_CONTENTMODEL = 4;
    private static final short FLAG_HAS_BEFORE_UNMARSHAL_METHOD = 8;
    private static final short FLAG_HAS_AFTER_UNMARSHAL_METHOD = 16;
    private static final short FLAG_HAS_BEFORE_MARSHAL_METHOD = 32;
    private static final short FLAG_HAS_AFTER_MARSHAL_METHOD = 64;
    private static final short FLAG_HAS_LIFECYCLE_EVENTS = 128;
    private LifecycleMethods lcm;
    public final Class jaxbType;
    private final Object typeName;
    private static final Class unmarshalEventParams[] = {
        javax/xml/bind/Unmarshaller, java/lang/Object
    };
    private static Class marshalEventParams[] = {
        javax/xml/bind/Marshaller
    };
    private static final Logger logger = Util.getClassLogger();

}
