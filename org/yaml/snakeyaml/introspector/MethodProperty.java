// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodProperty.java

package org.yaml.snakeyaml.introspector;

import java.beans.PropertyDescriptor;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.util.ArrayUtils;

// Referenced classes of package org.yaml.snakeyaml.introspector:
//            GenericProperty

public class MethodProperty extends GenericProperty
{

    private static Type discoverGenericType(PropertyDescriptor property)
    {
        Method readMethod = property.getReadMethod();
        if(readMethod != null)
            return readMethod.getGenericReturnType();
        Method writeMethod = property.getWriteMethod();
        if(writeMethod != null)
        {
            Type paramTypes[] = writeMethod.getGenericParameterTypes();
            if(paramTypes.length > 0)
                return paramTypes[0];
        }
        return null;
    }

    public MethodProperty(PropertyDescriptor property)
    {
        super(property.getName(), property.getPropertyType(), discoverGenericType(property));
        this.property = property;
        readable = property.getReadMethod() != null;
        writable = property.getWriteMethod() != null;
    }

    public void set(Object object, Object value)
        throws Exception
    {
        if(!writable)
        {
            throw new YAMLException((new StringBuilder()).append("No writable property '").append(getName()).append("' on class: ").append(object.getClass().getName()).toString());
        } else
        {
            property.getWriteMethod().invoke(object, new Object[] {
                value
            });
            return;
        }
    }

    public Object get(Object object)
    {
        try
        {
            property.getReadMethod().setAccessible(true);
            return property.getReadMethod().invoke(object, new Object[0]);
        }
        catch(Exception e)
        {
            throw new YAMLException((new StringBuilder()).append("Unable to find getter for property '").append(property.getName()).append("' on object ").append(object).append(":").append(e).toString());
        }
    }

    public List getAnnotations()
    {
        List annotations;
        if(isReadable() && isWritable())
            annotations = ArrayUtils.toUnmodifiableCompositeList(property.getReadMethod().getAnnotations(), property.getWriteMethod().getAnnotations());
        else
        if(isReadable())
            annotations = ArrayUtils.toUnmodifiableList(property.getReadMethod().getAnnotations());
        else
            annotations = ArrayUtils.toUnmodifiableList(property.getWriteMethod().getAnnotations());
        return annotations;
    }

    public Annotation getAnnotation(Class annotationType)
    {
        Annotation annotation = null;
        if(isReadable())
            annotation = property.getReadMethod().getAnnotation(annotationType);
        if(annotation == null && isWritable())
            annotation = property.getWriteMethod().getAnnotation(annotationType);
        return annotation;
    }

    public boolean isWritable()
    {
        return writable;
    }

    public boolean isReadable()
    {
        return readable;
    }

    private final PropertyDescriptor property;
    private final boolean readable;
    private final boolean writable;
}
