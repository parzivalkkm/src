// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Excluder.java

package com.google.gson.internal;

import com.google.gson.*;
import com.google.gson.annotations.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;

public final class Excluder
    implements TypeAdapterFactory, Cloneable
{

    public Excluder()
    {
        version = -1D;
        modifiers = 136;
        serializeInnerClasses = true;
        serializationStrategies = Collections.emptyList();
        deserializationStrategies = Collections.emptyList();
    }

    protected Excluder clone()
    {
        try
        {
            return (Excluder)super.clone();
        }
        catch(CloneNotSupportedException e)
        {
            throw new AssertionError(e);
        }
    }

    public Excluder withVersion(double ignoreVersionsAfter)
    {
        Excluder result = clone();
        result.version = ignoreVersionsAfter;
        return result;
    }

    public transient Excluder withModifiers(int modifiers[])
    {
        Excluder result = clone();
        result.modifiers = 0;
        int ai[] = modifiers;
        int i = ai.length;
        for(int j = 0; j < i; j++)
        {
            int modifier = ai[j];
            result.modifiers |= modifier;
        }

        return result;
    }

    public Excluder disableInnerClassSerialization()
    {
        Excluder result = clone();
        result.serializeInnerClasses = false;
        return result;
    }

    public Excluder excludeFieldsWithoutExposeAnnotation()
    {
        Excluder result = clone();
        result.requireExpose = true;
        return result;
    }

    public Excluder withExclusionStrategy(ExclusionStrategy exclusionStrategy, boolean serialization, boolean deserialization)
    {
        Excluder result = clone();
        if(serialization)
        {
            result.serializationStrategies = new ArrayList(serializationStrategies);
            result.serializationStrategies.add(exclusionStrategy);
        }
        if(deserialization)
        {
            result.deserializationStrategies = new ArrayList(deserializationStrategies);
            result.deserializationStrategies.add(exclusionStrategy);
        }
        return result;
    }

    public TypeAdapter create(final Gson gson, final TypeToken type)
    {
        Class rawType = type.getRawType();
        boolean excludeClass = excludeClassChecks(rawType);
        final boolean skipSerialize = excludeClass || excludeClassInStrategy(rawType, true);
        final boolean skipDeserialize = excludeClass || excludeClassInStrategy(rawType, false);
        if(!skipSerialize && !skipDeserialize)
            return null;
        else
            return new TypeAdapter() {

                public Object read(JsonReader in)
                    throws IOException
                {
                    if(skipDeserialize)
                    {
                        in.skipValue();
                        return null;
                    } else
                    {
                        return _mthdelegate().read(in);
                    }
                }

                public void write(JsonWriter out, Object value)
                    throws IOException
                {
                    if(skipSerialize)
                    {
                        out.nullValue();
                        return;
                    } else
                    {
                        _mthdelegate().write(out, value);
                        return;
                    }
                }

                private TypeAdapter _mthdelegate()
                {
                    TypeAdapter d = _flddelegate;
                    return d == null ? (_flddelegate = gson.getDelegateAdapter(Excluder.this, type)) : d;
                }

                private TypeAdapter _flddelegate;
                final boolean val$skipDeserialize;
                final boolean val$skipSerialize;
                final Gson val$gson;
                final TypeToken val$type;
                final Excluder this$0;

            
            {
                this.this$0 = Excluder.this;
                skipDeserialize = flag;
                skipSerialize = flag1;
                gson = gson1;
                type = typetoken;
                super();
            }
            }
;
    }

    public boolean excludeField(Field field, boolean serialize)
    {
label0:
        {
            if((modifiers & field.getModifiers()) != 0)
                return true;
            if(version != -1D && !isValidVersion((Since)field.getAnnotation(com/google/gson/annotations/Since), (Until)field.getAnnotation(com/google/gson/annotations/Until)))
                return true;
            if(field.isSynthetic())
                return true;
            if(requireExpose)
            {
                Expose annotation = (Expose)field.getAnnotation(com/google/gson/annotations/Expose);
                if(annotation == null || (serialize ? !annotation.serialize() : !annotation.deserialize()))
                    return true;
            }
            if(!serializeInnerClasses && isInnerClass(field.getType()))
                return true;
            if(isAnonymousOrNonStaticLocal(field.getType()))
                return true;
            List list = serialize ? serializationStrategies : deserializationStrategies;
            if(list.isEmpty())
                break label0;
            FieldAttributes fieldAttributes = new FieldAttributes(field);
            Iterator iterator = list.iterator();
            ExclusionStrategy exclusionStrategy;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                exclusionStrategy = (ExclusionStrategy)iterator.next();
            } while(!exclusionStrategy.shouldSkipField(fieldAttributes));
            return true;
        }
        return false;
    }

    private boolean excludeClassChecks(Class clazz)
    {
        if(version != -1D && !isValidVersion((Since)clazz.getAnnotation(com/google/gson/annotations/Since), (Until)clazz.getAnnotation(com/google/gson/annotations/Until)))
            return true;
        if(!serializeInnerClasses && isInnerClass(clazz))
            return true;
        return isAnonymousOrNonStaticLocal(clazz);
    }

    public boolean excludeClass(Class clazz, boolean serialize)
    {
        return excludeClassChecks(clazz) || excludeClassInStrategy(clazz, serialize);
    }

    private boolean excludeClassInStrategy(Class clazz, boolean serialize)
    {
        List list = serialize ? serializationStrategies : deserializationStrategies;
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            ExclusionStrategy exclusionStrategy = (ExclusionStrategy)iterator.next();
            if(exclusionStrategy.shouldSkipClass(clazz))
                return true;
        }

        return false;
    }

    private boolean isAnonymousOrNonStaticLocal(Class clazz)
    {
        return !java/lang/Enum.isAssignableFrom(clazz) && !isStatic(clazz) && (clazz.isAnonymousClass() || clazz.isLocalClass());
    }

    private boolean isInnerClass(Class clazz)
    {
        return clazz.isMemberClass() && !isStatic(clazz);
    }

    private boolean isStatic(Class clazz)
    {
        return (clazz.getModifiers() & 8) != 0;
    }

    private boolean isValidVersion(Since since, Until until)
    {
        return isValidSince(since) && isValidUntil(until);
    }

    private boolean isValidSince(Since annotation)
    {
        if(annotation != null)
        {
            double annotationVersion = annotation.value();
            if(annotationVersion > version)
                return false;
        }
        return true;
    }

    private boolean isValidUntil(Until annotation)
    {
        if(annotation != null)
        {
            double annotationVersion = annotation.value();
            if(annotationVersion <= version)
                return false;
        }
        return true;
    }

    protected volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private static final double IGNORE_VERSIONS = -1D;
    public static final Excluder DEFAULT = new Excluder();
    private double version;
    private int modifiers;
    private boolean serializeInnerClasses;
    private boolean requireExpose;
    private List serializationStrategies;
    private List deserializationStrategies;

}
