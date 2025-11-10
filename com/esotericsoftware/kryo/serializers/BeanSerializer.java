// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.minlog.Log;
import com.esotericsoftware.reflectasm.MethodAccess;
import java.beans.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

public class BeanSerializer extends Serializer
{
    class CachedProperty
    {

        public String toString()
        {
            return name;
        }

        Object get(Object object)
            throws IllegalAccessException, InvocationTargetException
        {
            if(access != null)
                return ((MethodAccess)access).invoke(object, getterAccessIndex, new Object[0]);
            else
                return getMethod.invoke(object, BeanSerializer.noArgs);
        }

        void set(Object object, Object value)
            throws IllegalAccessException, InvocationTargetException
        {
            if(access != null)
            {
                ((MethodAccess)access).invoke(object, setterAccessIndex, new Object[] {
                    value
                });
                return;
            } else
            {
                setMethod.invoke(object, new Object[] {
                    value
                });
                return;
            }
        }

        String name;
        Method getMethod;
        Method setMethod;
        Class setMethodType;
        Serializer serializer;
        int getterAccessIndex;
        int setterAccessIndex;
        final BeanSerializer this$0;

        CachedProperty()
        {
            this.this$0 = BeanSerializer.this;
            super();
        }
    }


    public BeanSerializer(Kryo kryo, Class type)
    {
        BeanInfo info;
        try
        {
            info = Introspector.getBeanInfo(type);
        }
        catch(IntrospectionException ex)
        {
            throw new KryoException("Error getting bean info.", ex);
        }
        PropertyDescriptor descriptors[] = info.getPropertyDescriptors();
        Arrays.sort(descriptors, new Comparator() {

            public int compare(PropertyDescriptor o1, PropertyDescriptor o2)
            {
                return o1.getName().compareTo(o2.getName());
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((PropertyDescriptor)obj, (PropertyDescriptor)obj1);
            }

            final BeanSerializer this$0;

            
            {
                this.this$0 = BeanSerializer.this;
                super();
            }
        }
);
        ArrayList cachedProperties = new ArrayList(descriptors.length);
        int i = 0;
        for(int n = descriptors.length; i < n; i++)
        {
            PropertyDescriptor property = descriptors[i];
            String name = property.getName();
            if(name.equals("class"))
                continue;
            Method getMethod = property.getReadMethod();
            Method setMethod = property.getWriteMethod();
            if(getMethod == null || setMethod == null)
                continue;
            Serializer serializer = null;
            Class returnType = getMethod.getReturnType();
            if(kryo.isFinal(returnType))
                serializer = kryo.getRegistration(returnType).getSerializer();
            CachedProperty cachedProperty = new CachedProperty();
            cachedProperty.name = name;
            cachedProperty.getMethod = getMethod;
            cachedProperty.setMethod = setMethod;
            cachedProperty.serializer = serializer;
            cachedProperty.setMethodType = setMethod.getParameterTypes()[0];
            cachedProperties.add(cachedProperty);
        }

        properties = (CachedProperty[])cachedProperties.toArray(new CachedProperty[cachedProperties.size()]);
        try
        {
            access = MethodAccess.get(type);
            i = 0;
            for(int n = properties.length; i < n; i++)
            {
                CachedProperty property = properties[i];
                property.getterAccessIndex = ((MethodAccess)access).getIndex(property.getMethod.getName(), property.getMethod.getParameterTypes());
                property.setterAccessIndex = ((MethodAccess)access).getIndex(property.setMethod.getName(), property.setMethod.getParameterTypes());
            }

        }
        catch(Throwable throwable) { }
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        Class type = object.getClass();
        int i = 0;
        for(int n = properties.length; i < n; i++)
        {
            CachedProperty property = properties[i];
            KryoException ex;
            try
            {
                if(Log.TRACE)
                    Log.trace("kryo", (new StringBuilder()).append("Write property: ").append(property).append(" (").append(type.getName()).append(")").toString());
                Object value = property.get(object);
                Serializer serializer = property.serializer;
                if(serializer != null)
                    kryo.writeObjectOrNull(output, value, serializer);
                else
                    kryo.writeClassAndObject(output, value);
                continue;
            }
            catch(IllegalAccessException ex)
            {
                throw new KryoException((new StringBuilder()).append("Error accessing getter method: ").append(property).append(" (").append(type.getName()).append(")").toString(), ex);
            }
            catch(InvocationTargetException ex)
            {
                throw new KryoException((new StringBuilder()).append("Error invoking getter method: ").append(property).append(" (").append(type.getName()).append(")").toString(), ex);
            }
            catch(KryoException ex)
            {
                ex.addTrace((new StringBuilder()).append(property).append(" (").append(type.getName()).append(")").toString());
                throw ex;
            }
            catch(Throwable t)
            {
                ex = new KryoException(t);
            }
            ex.addTrace((new StringBuilder()).append(property).append(" (").append(type.getName()).append(")").toString());
            throw ex;
        }

    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        Object object = kryo.newInstance(type);
        kryo.reference(object);
        int i = 0;
        for(int n = properties.length; i < n; i++)
        {
            CachedProperty property = properties[i];
            try
            {
                if(Log.TRACE)
                    Log.trace("kryo", (new StringBuilder()).append("Read property: ").append(property).append(" (").append(object.getClass()).append(")").toString());
                Serializer serializer = property.serializer;
                Object value;
                if(serializer != null)
                    value = kryo.readObjectOrNull(input, property.setMethodType, serializer);
                else
                    value = kryo.readClassAndObject(input);
                property.set(object, value);
            }
            catch(IllegalAccessException ex)
            {
                throw new KryoException((new StringBuilder()).append("Error accessing setter method: ").append(property).append(" (").append(object.getClass().getName()).append(")").toString(), ex);
            }
            catch(InvocationTargetException ex)
            {
                throw new KryoException((new StringBuilder()).append("Error invoking setter method: ").append(property).append(" (").append(object.getClass().getName()).append(")").toString(), ex);
            }
            catch(KryoException ex)
            {
                ex.addTrace((new StringBuilder()).append(property).append(" (").append(object.getClass().getName()).append(")").toString());
                throw ex;
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(property).append(" (").append(object.getClass().getName()).append(")").toString());
                throw ex;
            }
        }

        return object;
    }

    public Object copy(Kryo kryo, Object original)
    {
        Object copy = kryo.newInstance(original.getClass());
        int i = 0;
        for(int n = properties.length; i < n; i++)
        {
            CachedProperty property = properties[i];
            try
            {
                Object value = property.get(original);
                property.set(copy, value);
            }
            catch(KryoException ex)
            {
                ex.addTrace((new StringBuilder()).append(property).append(" (").append(copy.getClass().getName()).append(")").toString());
                throw ex;
            }
            catch(Exception ex)
            {
                throw new KryoException((new StringBuilder()).append("Error copying bean property: ").append(property).append(" (").append(copy.getClass().getName()).append(")").toString(), ex);
            }
            catch(Throwable t)
            {
                KryoException ex = new KryoException(t);
                ex.addTrace((new StringBuilder()).append(property).append(" (").append(copy.getClass().getName()).append(")").toString());
                throw ex;
            }
        }

        return copy;
    }

    static final Object noArgs[] = new Object[0];
    private CachedProperty properties[];
    Object access;

}
