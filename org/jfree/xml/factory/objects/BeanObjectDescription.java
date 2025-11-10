// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanObjectDescription.java

package org.jfree.xml.factory.objects;

import java.beans.*;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import org.jfree.util.Log;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class BeanObjectDescription extends AbstractObjectDescription
{

    public BeanObjectDescription(Class className)
    {
        this(className, true);
    }

    public BeanObjectDescription(Class className, boolean init)
    {
        super(className);
        ignoredParameters = new TreeSet();
        readBeanDescription(className, init);
    }

    private boolean isValidMethod(Method method, int parCount)
    {
        if(method == null)
            return false;
        if(!Modifier.isPublic(method.getModifiers()))
            return false;
        if(Modifier.isStatic(method.getModifiers()))
            return false;
        return method.getParameterTypes().length == parCount;
    }

    public Object createObject()
    {
        Object o;
        o = getObjectClass().newInstance();
        Iterator it = getParameterNames();
        do
        {
            if(!it.hasNext())
                break;
            String name = (String)it.next();
            if(!isParameterIgnored(name))
            {
                Method method = findSetMethod(name);
                Object parameterValue = getParameter(name);
                if(parameterValue != null)
                    method.invoke(o, new Object[] {
                        parameterValue
                    });
            }
        } while(true);
        return o;
        Exception e;
        e;
        Log.error("Unable to invoke bean method", e);
        return null;
    }

    private Method findSetMethod(String parameterName)
    {
        PropertyDescriptor descriptor = (PropertyDescriptor)properties.get(parameterName);
        return descriptor.getWriteMethod();
    }

    private Method findGetMethod(String parameterName)
    {
        PropertyDescriptor descriptor = (PropertyDescriptor)properties.get(parameterName);
        return descriptor.getReadMethod();
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(o == null)
            throw new NullPointerException("Given object is null");
        Class c = getObjectClass();
        if(!c.isInstance(o))
            throw new ObjectFactoryException("Object is no instance of " + c + "(is " + o.getClass() + ")");
        Iterator it = getParameterNames();
        do
        {
            if(!it.hasNext())
                break;
            String propertyName = (String)it.next();
            if(!isParameterIgnored(propertyName))
                try
                {
                    Method method = findGetMethod(propertyName);
                    Object retval = method.invoke(o, (Object[])null);
                    if(retval != null)
                        setParameter(propertyName, retval);
                }
                catch(Exception e)
                {
                    Log.info("Exception on method invokation.", e);
                }
        } while(true);
    }

    protected void ignoreParameter(String parameter)
    {
        ignoredParameters.add(parameter);
    }

    protected boolean isParameterIgnored(String parameter)
    {
        return ignoredParameters.contains(parameter);
    }

    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        in.defaultReadObject();
        readBeanDescription(getObjectClass(), false);
    }

    private void readBeanDescription(Class className, boolean init)
    {
        try
        {
            properties = new HashMap();
            BeanInfo bi = Introspector.getBeanInfo(className);
            PropertyDescriptor propertyDescriptors[] = bi.getPropertyDescriptors();
            for(int i = 0; i < propertyDescriptors.length; i++)
            {
                PropertyDescriptor propertyDescriptor = propertyDescriptors[i];
                Method readMethod = propertyDescriptor.getReadMethod();
                Method writeMethod = propertyDescriptor.getWriteMethod();
                if(isValidMethod(readMethod, 0) && isValidMethod(writeMethod, 1))
                {
                    String name = propertyDescriptor.getName();
                    properties.put(name, propertyDescriptor);
                    if(init)
                        super.setParameterDefinition(name, propertyDescriptor.getPropertyType());
                }
            }

        }
        catch(IntrospectionException e)
        {
            Log.error("Unable to build bean description", e);
        }
    }

    private TreeSet ignoredParameters;
    private transient HashMap properties;
}
