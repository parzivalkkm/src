// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Accessor.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.Util;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.Adapter;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.Receiver;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.awt.Image;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.net.URL;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.activation.DataHandler;
import javax.xml.bind.JAXBElement;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.transform.Source;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            AdaptedAccessor, Utils, Messages

public abstract class Accessor
    implements Receiver
{
    public static class SetterOnlyReflection extends GetterSetterReflection
    {

        public Object get(Object bean)
            throws AccessorException
        {
            throw new AccessorException(Messages.NO_GETTER.format(new Object[] {
                setter.toString()
            }));
        }

        public SetterOnlyReflection(Method setter)
        {
            super(null, setter);
        }
    }

    public static class GetterOnlyReflection extends GetterSetterReflection
    {

        public void set(Object bean, Object value)
            throws AccessorException
        {
            throw new AccessorException(Messages.NO_SETTER.format(new Object[] {
                getter.toString()
            }));
        }

        public GetterOnlyReflection(Method getter)
        {
            super(getter, null);
        }
    }

    public static class GetterSetterReflection extends Accessor
    {

        private void makeAccessible(Method m)
        {
            if(!Modifier.isPublic(m.getModifiers()) || !Modifier.isPublic(m.getDeclaringClass().getModifiers()))
                try
                {
                    m.setAccessible(true);
                }
                catch(SecurityException e)
                {
                    if(!Accessor.accessWarned)
                        logger.log(Level.WARNING, Messages.UNABLE_TO_ACCESS_NON_PUBLIC_FIELD.format(new Object[] {
                            m.getDeclaringClass().getName(), m.getName()
                        }), e);
                    Accessor.accessWarned = true;
                }
        }

        public Object get(Object bean)
            throws AccessorException
        {
            try
            {
                return getter.invoke(bean, new Object[0]);
            }
            catch(IllegalAccessException e)
            {
                throw new IllegalAccessError(e.getMessage());
            }
            catch(InvocationTargetException e)
            {
                throw handleInvocationTargetException(e);
            }
        }

        public void set(Object bean, Object value)
            throws AccessorException
        {
            try
            {
                if(value == null)
                    value = Accessor.uninitializedValues.get(valueType);
                setter.invoke(bean, new Object[] {
                    value
                });
            }
            catch(IllegalAccessException e)
            {
                throw new IllegalAccessError(e.getMessage());
            }
            catch(InvocationTargetException e)
            {
                throw handleInvocationTargetException(e);
            }
        }

        private AccessorException handleInvocationTargetException(InvocationTargetException e)
        {
            Throwable t = e.getTargetException();
            if(t instanceof RuntimeException)
                throw (RuntimeException)t;
            if(t instanceof Error)
                throw (Error)t;
            else
                return new AccessorException(t);
        }

        public Accessor optimize(JAXBContextImpl context)
        {
            return this;
        }

        public final Method getter;
        public final Method setter;
        private static final Logger logger = Util.getClassLogger();


        public GetterSetterReflection(Method getter, Method setter)
        {
            super(getter == null ? setter.getParameterTypes()[0] : getter.getReturnType());
            this.getter = getter;
            this.setter = setter;
            if(getter != null)
                makeAccessible(getter);
            if(setter != null)
                makeAccessible(setter);
        }
    }

    public static final class ReadOnlyFieldReflection extends FieldReflection
    {

        public void set(Object obj, Object obj1)
        {
        }

        public Accessor optimize(JAXBContextImpl context)
        {
            return this;
        }

        public ReadOnlyFieldReflection(Field f, boolean supressAccessorWarnings)
        {
            super(f, supressAccessorWarnings);
        }

        public ReadOnlyFieldReflection(Field f)
        {
            super(f);
        }
    }

    public static class FieldReflection extends Accessor
    {

        public Object get(Object bean)
        {
            try
            {
                return f.get(bean);
            }
            catch(IllegalAccessException e)
            {
                throw new IllegalAccessError(e.getMessage());
            }
        }

        public void set(Object bean, Object value)
        {
            try
            {
                if(value == null)
                    value = Accessor.uninitializedValues.get(valueType);
                f.set(bean, value);
            }
            catch(IllegalAccessException e)
            {
                throw new IllegalAccessError(e.getMessage());
            }
        }

        public Accessor optimize(JAXBContextImpl context)
        {
            return this;
        }

        public final Field f;
        private static final Logger logger = Util.getClassLogger();


        public FieldReflection(Field f)
        {
            this(f, false);
        }

        public FieldReflection(Field f, boolean supressAccessorWarnings)
        {
            super(f.getType());
            this.f = f;
            int mod = f.getModifiers();
            if(!Modifier.isPublic(mod) || Modifier.isFinal(mod) || !Modifier.isPublic(f.getDeclaringClass().getModifiers()))
                try
                {
                    f.setAccessible(true);
                }
                catch(SecurityException e)
                {
                    if(!Accessor.accessWarned && !supressAccessorWarnings)
                        logger.log(Level.WARNING, Messages.UNABLE_TO_ACCESS_NON_PUBLIC_FIELD.format(new Object[] {
                            f.getDeclaringClass().getName(), f.getName()
                        }), e);
                    Accessor.accessWarned = true;
                }
        }
    }


    public Class getValueType()
    {
        return valueType;
    }

    protected Accessor(Class valueType)
    {
        this.valueType = valueType;
    }

    public Accessor optimize(JAXBContextImpl context)
    {
        return this;
    }

    public abstract Object get(Object obj)
        throws AccessorException;

    public abstract void set(Object obj, Object obj1)
        throws AccessorException;

    public Object getUnadapted(Object bean)
        throws AccessorException
    {
        return get(bean);
    }

    public boolean isAdapted()
    {
        return false;
    }

    public void setUnadapted(Object bean, Object value)
        throws AccessorException
    {
        set(bean, value);
    }

    public void receive(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, Object o)
        throws SAXException
    {
        try
        {
            set(state.getTarget(), o);
        }
        catch(AccessorException e)
        {
            Loader.handleGenericException(e, true);
        }
        catch(IllegalAccessError iae)
        {
            Loader.handleGenericError(iae);
        }
    }

    public boolean isValueTypeAbstractable()
    {
        return !nonAbstractableClasses.contains(getValueType());
    }

    public boolean isAbstractable(Class clazz)
    {
        return !nonAbstractableClasses.contains(clazz);
    }

    public final Accessor adapt(Class targetType, Class adapter)
    {
        return new AdaptedAccessor(targetType, this, adapter);
    }

    public final Accessor adapt(Adapter adapter)
    {
        return new AdaptedAccessor((Class)Utils.REFLECTION_NAVIGATOR.erasure(adapter.defaultType), this, (Class)adapter.adapterType);
    }

    public static Accessor getErrorInstance()
    {
        return ERROR;
    }

    public final Class valueType;
    private static java.util.List nonAbstractableClasses = Arrays.asList(new Class[] {
        java/lang/Object, java/util/Calendar, javax/xml/datatype/Duration, javax/xml/datatype/XMLGregorianCalendar, java/awt/Image, javax/activation/DataHandler, javax/xml/transform/Source, java/util/Date, java/io/File, java/net/URI, 
        java/net/URL, java/lang/Class, java/lang/String, javax/xml/transform/Source
    });
    private static boolean accessWarned = false;
    private static final Accessor ERROR = new Accessor(java/lang/Object) {

        public Object get(Object o)
        {
            return null;
        }

        public void set(Object obj, Object obj1)
        {
        }

    }
;
    public static final Accessor JAXB_ELEMENT_VALUE = new Accessor(java/lang/Object) {

        public Object get(JAXBElement jaxbElement)
        {
            return jaxbElement.getValue();
        }

        public void set(JAXBElement jaxbElement, Object o)
        {
            jaxbElement.setValue(o);
        }

        public volatile void set(Object obj, Object obj1)
            throws AccessorException
        {
            set((JAXBElement)obj, obj1);
        }

        public volatile Object get(Object obj)
            throws AccessorException
        {
            return get((JAXBElement)obj);
        }

    }
;
    private static final Map uninitializedValues;

    static 
    {
        uninitializedValues = new HashMap();
        uninitializedValues.put(Byte.TYPE, Byte.valueOf((byte)0));
        uninitializedValues.put(Boolean.TYPE, Boolean.valueOf(false));
        uninitializedValues.put(Character.TYPE, Character.valueOf('\0'));
        uninitializedValues.put(Float.TYPE, Float.valueOf(0.0F));
        uninitializedValues.put(Double.TYPE, Double.valueOf(0.0D));
        uninitializedValues.put(Integer.TYPE, Integer.valueOf(0));
        uninitializedValues.put(Long.TYPE, Long.valueOf(0L));
        uninitializedValues.put(Short.TYPE, Short.valueOf((short)0));
    }



}
