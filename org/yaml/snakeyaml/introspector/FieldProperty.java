// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldProperty.java

package org.yaml.snakeyaml.introspector;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.util.ArrayUtils;

// Referenced classes of package org.yaml.snakeyaml.introspector:
//            GenericProperty

public class FieldProperty extends GenericProperty
{

    public FieldProperty(Field field)
    {
        super(field.getName(), field.getType(), field.getGenericType());
        this.field = field;
        field.setAccessible(true);
    }

    public void set(Object object, Object value)
        throws Exception
    {
        field.set(object, value);
    }

    public Object get(Object object)
    {
        try
        {
            return field.get(object);
        }
        catch(Exception e)
        {
            throw new YAMLException((new StringBuilder()).append("Unable to access field ").append(field.getName()).append(" on object ").append(object).append(" : ").append(e).toString());
        }
    }

    public List getAnnotations()
    {
        return ArrayUtils.toUnmodifiableList(field.getAnnotations());
    }

    public Annotation getAnnotation(Class annotationType)
    {
        return field.getAnnotation(annotationType);
    }

    private final Field field;
}
