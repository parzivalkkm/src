// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertySubstitute.java

package org.yaml.snakeyaml.introspector;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.*;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.internal.Logger;

// Referenced classes of package org.yaml.snakeyaml.introspector:
//            Property

public class PropertySubstitute extends Property
{

    public transient PropertySubstitute(String name, Class type, String readMethod, String writeMethod, Class params[])
    {
        super(name, type);
        this.readMethod = readMethod;
        this.writeMethod = writeMethod;
        setActualTypeArguments(params);
        filler = false;
    }

    public transient PropertySubstitute(String name, Class type, Class params[])
    {
        this(name, type, null, null, params);
    }

    public Class[] getActualTypeArguments()
    {
        if(parameters == null && _flddelegate != null)
            return _flddelegate.getActualTypeArguments();
        else
            return parameters;
    }

    public transient void setActualTypeArguments(Class args[])
    {
        if(args != null && args.length > 0)
            parameters = args;
        else
            parameters = null;
    }

    public void set(Object object, Object value)
        throws Exception
    {
        if(write != null)
        {
            if(!filler)
                write.invoke(object, new Object[] {
                    value
                });
            else
            if(value != null)
                if(value instanceof Collection)
                {
                    Collection collection = (Collection)value;
                    Object val;
                    for(Iterator iterator = collection.iterator(); iterator.hasNext(); write.invoke(object, new Object[] {
    val
}))
                        val = iterator.next();

                } else
                if(value instanceof Map)
                {
                    Map map = (Map)value;
                    java.util.Map.Entry entry;
                    for(Iterator iterator1 = map.entrySet().iterator(); iterator1.hasNext(); write.invoke(object, new Object[] {
    entry.getKey(), entry.getValue()
}))
                        entry = (java.util.Map.Entry)iterator1.next();

                } else
                if(value.getClass().isArray())
                {
                    int len = Array.getLength(value);
                    for(int i = 0; i < len; i++)
                        write.invoke(object, new Object[] {
                            Array.get(value, i)
                        });

                }
        } else
        if(field != null)
            field.set(object, value);
        else
        if(_flddelegate != null)
            _flddelegate.set(object, value);
        else
            log.warn((new StringBuilder()).append("No setter/delegate for '").append(getName()).append("' on object ").append(object).toString());
    }

    public Object get(Object object)
    {
        try
        {
            if(read != null)
                return read.invoke(object, new Object[0]);
        }
        catch(Exception e)
        {
            throw new YAMLException((new StringBuilder()).append("Unable to find getter for property '").append(getName()).append("' on object ").append(object).append(":").append(e).toString());
        }
        if(field != null)
            return field.get(object);
        if(_flddelegate != null)
            return _flddelegate.get(object);
        else
            throw new YAMLException((new StringBuilder()).append("No getter or delegate for property '").append(getName()).append("' on object ").append(object).toString());
    }

    public List getAnnotations()
    {
        Annotation annotations[] = null;
        if(read != null)
            annotations = read.getAnnotations();
        else
        if(field != null)
            annotations = field.getAnnotations();
        return annotations == null ? _flddelegate.getAnnotations() : Arrays.asList(annotations);
    }

    public Annotation getAnnotation(Class annotationType)
    {
        Annotation annotation;
        if(read != null)
            annotation = read.getAnnotation(annotationType);
        else
        if(field != null)
            annotation = field.getAnnotation(annotationType);
        else
            annotation = _flddelegate.getAnnotation(annotationType);
        return annotation;
    }

    public void setTargetType(Class targetType)
    {
        if(this.targetType != targetType)
        {
            this.targetType = targetType;
            String name = getName();
label0:
            for(Class c = targetType; c != null; c = c.getSuperclass())
            {
                Field afield[] = c.getDeclaredFields();
                int i = afield.length;
                int j = 0;
                do
                {
                    if(j >= i)
                        continue label0;
                    Field f = afield[j];
                    if(f.getName().equals(name))
                    {
                        int modifiers = f.getModifiers();
                        if(!Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers))
                        {
                            f.setAccessible(true);
                            field = f;
                        }
                        continue label0;
                    }
                    j++;
                } while(true);
            }

            if(field == null && log.isLoggable(org.yaml.snakeyaml.internal.Logger.Level.WARNING))
                log.warn(String.format("Failed to find field for %s.%s", new Object[] {
                    targetType.getName(), getName()
                }));
            if(readMethod != null)
                read = discoverMethod(targetType, readMethod, new Class[0]);
            if(writeMethod != null)
            {
                filler = false;
                write = discoverMethod(targetType, writeMethod, new Class[] {
                    getType()
                });
                if(write == null && parameters != null)
                {
                    filler = true;
                    write = discoverMethod(targetType, writeMethod, parameters);
                }
            }
        }
    }

    private transient Method discoverMethod(Class type, String name, Class params[])
    {
        for(Class c = type; c != null; c = c.getSuperclass())
        {
            Method amethod[] = c.getDeclaredMethods();
            int j = amethod.length;
            for(int k = 0; k < j; k++)
            {
                Method method = amethod[k];
                if(!name.equals(method.getName()))
                    continue;
                Class parameterTypes[] = method.getParameterTypes();
                if(parameterTypes.length != params.length)
                    continue;
                boolean found = true;
                for(int i = 0; i < parameterTypes.length; i++)
                    if(!parameterTypes[i].isAssignableFrom(params[i]))
                        found = false;

                if(found)
                {
                    method.setAccessible(true);
                    return method;
                }
            }

        }

        if(log.isLoggable(org.yaml.snakeyaml.internal.Logger.Level.WARNING))
            log.warn(String.format("Failed to find [%s(%d args)] for %s.%s", new Object[] {
                name, Integer.valueOf(params.length), targetType.getName(), getName()
            }));
        return null;
    }

    public String getName()
    {
        String n = super.getName();
        if(n != null)
            return n;
        else
            return _flddelegate == null ? null : _flddelegate.getName();
    }

    public Class getType()
    {
        Class t = super.getType();
        if(t != null)
            return t;
        else
            return _flddelegate == null ? null : _flddelegate.getType();
    }

    public boolean isReadable()
    {
        return read != null || field != null || _flddelegate != null && _flddelegate.isReadable();
    }

    public boolean isWritable()
    {
        return write != null || field != null || _flddelegate != null && _flddelegate.isWritable();
    }

    public void setDelegate(Property delegate)
    {
        _flddelegate = delegate;
        if(writeMethod != null && write == null && !filler)
        {
            filler = true;
            write = discoverMethod(targetType, writeMethod, getActualTypeArguments());
        }
    }

    private static final Logger log = Logger.getLogger(org/yaml/snakeyaml/introspector/PropertySubstitute.getPackage().getName());
    protected Class targetType;
    private final String readMethod;
    private final String writeMethod;
    private transient Method read;
    private transient Method write;
    private Field field;
    protected Class parameters[];
    private Property _flddelegate;
    private boolean filler;

}
