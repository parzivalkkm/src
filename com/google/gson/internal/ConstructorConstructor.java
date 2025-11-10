// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorConstructor.java

package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import com.google.gson.JsonIOException;
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package com.google.gson.internal:
//            ObjectConstructor, UnsafeAllocator, LinkedTreeMap

public final class ConstructorConstructor
{

    public ConstructorConstructor(Map instanceCreators)
    {
        this.instanceCreators = instanceCreators;
    }

    public ObjectConstructor get(TypeToken typeToken)
    {
        final Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        final InstanceCreator typeCreator = (InstanceCreator)instanceCreators.get(type);
        if(typeCreator != null)
            return new ObjectConstructor() {

                public Object construct()
                {
                    return typeCreator.createInstance(type);
                }

                final InstanceCreator val$typeCreator;
                final Type val$type;
                final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                typeCreator = instancecreator;
                type = type1;
                super();
            }
            }
;
        final InstanceCreator rawTypeCreator = (InstanceCreator)instanceCreators.get(rawType);
        if(rawTypeCreator != null)
            return new ObjectConstructor() {

                public Object construct()
                {
                    return rawTypeCreator.createInstance(type);
                }

                final InstanceCreator val$rawTypeCreator;
                final Type val$type;
                final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                rawTypeCreator = instancecreator;
                type = type1;
                super();
            }
            }
;
        ObjectConstructor defaultConstructor = newDefaultConstructor(rawType);
        if(defaultConstructor != null)
            return defaultConstructor;
        ObjectConstructor defaultImplementation = newDefaultImplementationConstructor(type, rawType);
        if(defaultImplementation != null)
            return defaultImplementation;
        else
            return newUnsafeAllocator(type, rawType);
    }

    private ObjectConstructor newDefaultConstructor(Class rawType)
    {
        try
        {
            final Constructor constructor = rawType.getDeclaredConstructor(new Class[0]);
            if(!constructor.isAccessible())
                accessor.makeAccessible(constructor);
            return new ObjectConstructor() {

                public Object construct()
                {
                    try
                    {
                        Object args[] = null;
                        return constructor.newInstance(args);
                    }
                    catch(InstantiationException e)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Failed to invoke ").append(constructor).append(" with no args").toString(), e);
                    }
                    catch(InvocationTargetException e)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Failed to invoke ").append(constructor).append(" with no args").toString(), e.getTargetException());
                    }
                    catch(IllegalAccessException e)
                    {
                        throw new AssertionError(e);
                    }
                }

                final Constructor val$constructor;
                final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                constructor = constructor1;
                super();
            }
            }
;
        }
        catch(NoSuchMethodException e)
        {
            return null;
        }
    }

    private ObjectConstructor newDefaultImplementationConstructor(final Type type, Class rawType)
    {
        if(java/util/Collection.isAssignableFrom(rawType))
        {
            if(java/util/SortedSet.isAssignableFrom(rawType))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new TreeSet();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
            if(java/util/EnumSet.isAssignableFrom(rawType))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        if(type instanceof ParameterizedType)
                        {
                            Type elementType = ((ParameterizedType)type).getActualTypeArguments()[0];
                            if(elementType instanceof Class)
                                return EnumSet.noneOf((Class)elementType);
                            else
                                throw new JsonIOException((new StringBuilder()).append("Invalid EnumSet type: ").append(type.toString()).toString());
                        } else
                        {
                            throw new JsonIOException((new StringBuilder()).append("Invalid EnumSet type: ").append(type.toString()).toString());
                        }
                    }

                    final Type val$type;
                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                type = type1;
                super();
            }
                }
;
            if(java/util/Set.isAssignableFrom(rawType))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new LinkedHashSet();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
            if(java/util/Queue.isAssignableFrom(rawType))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new ArrayDeque();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
            else
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new ArrayList();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
        }
        if(java/util/Map.isAssignableFrom(rawType))
        {
            if(java/util/concurrent/ConcurrentNavigableMap.isAssignableFrom(rawType))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new ConcurrentSkipListMap();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
            if(java/util/concurrent/ConcurrentMap.isAssignableFrom(rawType))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new ConcurrentHashMap();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
            if(java/util/SortedMap.isAssignableFrom(rawType))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new TreeMap();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
            if((type instanceof ParameterizedType) && !java/lang/String.isAssignableFrom(TypeToken.get(((ParameterizedType)type).getActualTypeArguments()[0]).getRawType()))
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new LinkedHashMap();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
            else
                return new ObjectConstructor() {

                    public Object construct()
                    {
                        return new LinkedTreeMap();
                    }

                    final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                super();
            }
                }
;
        } else
        {
            return null;
        }
    }

    private ObjectConstructor newUnsafeAllocator(final Type type, final Class rawType)
    {
        return new ObjectConstructor() {

            public Object construct()
            {
                try
                {
                    Object newInstance = unsafeAllocator.newInstance(rawType);
                    return newInstance;
                }
                catch(Exception e)
                {
                    throw new RuntimeException((new StringBuilder()).append("Unable to invoke no-args constructor for ").append(type).append(". Registering an InstanceCreator with Gson for this type may fix this problem.").toString(), e);
                }
            }

            private final UnsafeAllocator unsafeAllocator = UnsafeAllocator.create();
            final Class val$rawType;
            final Type val$type;
            final ConstructorConstructor this$0;

            
            {
                this.this$0 = ConstructorConstructor.this;
                rawType = class1;
                type = type1;
                super();
            }
        }
;
    }

    public String toString()
    {
        return instanceCreators.toString();
    }

    private final Map instanceCreators;
    private final ReflectionAccessor accessor = ReflectionAccessor.getInstance();
}
