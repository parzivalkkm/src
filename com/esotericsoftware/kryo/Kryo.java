// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Kryo.java

package com.esotericsoftware.kryo;

import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.serializers.ClosureSerializer;
import com.esotericsoftware.kryo.serializers.CollectionSerializer;
import com.esotericsoftware.kryo.serializers.DefaultArraySerializers;
import com.esotericsoftware.kryo.serializers.DefaultSerializers;
import com.esotericsoftware.kryo.serializers.ImmutableCollectionsSerializers;
import com.esotericsoftware.kryo.serializers.MapSerializer;
import com.esotericsoftware.kryo.serializers.OptionalSerializers;
import com.esotericsoftware.kryo.serializers.RecordSerializer;
import com.esotericsoftware.kryo.serializers.TimeSerializers;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import com.esotericsoftware.kryo.util.DefaultGenerics;
import com.esotericsoftware.kryo.util.DefaultInstantiatorStrategy;
import com.esotericsoftware.kryo.util.Generics;
import com.esotericsoftware.kryo.util.IdentityMap;
import com.esotericsoftware.kryo.util.IntArray;
import com.esotericsoftware.kryo.util.MapReferenceResolver;
import com.esotericsoftware.kryo.util.NoGenerics;
import com.esotericsoftware.kryo.util.ObjectMap;
import com.esotericsoftware.kryo.util.Util;
import com.esotericsoftware.minlog.Log;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.strategy.InstantiatorStrategy;

// Referenced classes of package com.esotericsoftware.kryo:
//            KryoSerializable, KryoException, DefaultSerializer, Registration, 
//            KryoCopyable, ClassResolver, ReferenceResolver, Serializer, 
//            SerializerFactory

public class Kryo
{
    static final class DefaultSerializerEntry
    {

        final Class type;
        final SerializerFactory serializerFactory;

        DefaultSerializerEntry(Class type, SerializerFactory serializerFactory)
        {
            this.type = type;
            this.serializerFactory = serializerFactory;
        }
    }


    public Kryo()
    {
        this(((ClassResolver) (new DefaultClassResolver())), null);
    }

    public Kryo(ReferenceResolver referenceResolver)
    {
        this(((ClassResolver) (new DefaultClassResolver())), referenceResolver);
    }

    public Kryo(ClassResolver classResolver, ReferenceResolver referenceResolver)
    {
        defaultSerializer = new SerializerFactory.FieldSerializerFactory();
        defaultSerializers = new ArrayList(68);
        classLoader = getClass().getClassLoader();
        strategy = new DefaultInstantiatorStrategy();
        registrationRequired = true;
        maxDepth = 0x7fffffff;
        autoReset = true;
        readReferenceIds = new IntArray(0);
        copyReferences = true;
        generics = new DefaultGenerics(this);
        if(classResolver == null)
            throw new IllegalArgumentException("classResolver cannot be null.");
        this.classResolver = classResolver;
        classResolver.setKryo(this);
        this.referenceResolver = referenceResolver;
        if(referenceResolver != null)
        {
            referenceResolver.setKryo(this);
            references = true;
        }
        addDefaultSerializer([B, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$ByteArraySerializer);
        addDefaultSerializer([C, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$CharArraySerializer);
        addDefaultSerializer([S, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$ShortArraySerializer);
        addDefaultSerializer([I, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$IntArraySerializer);
        addDefaultSerializer([J, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$LongArraySerializer);
        addDefaultSerializer([F, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$FloatArraySerializer);
        addDefaultSerializer([D, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$DoubleArraySerializer);
        addDefaultSerializer([Z, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$BooleanArraySerializer);
        addDefaultSerializer([Ljava/lang/String;, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$StringArraySerializer);
        addDefaultSerializer([Ljava/lang/Object;, com/esotericsoftware/kryo/serializers/DefaultArraySerializers$ObjectArraySerializer);
        addDefaultSerializer(java/math/BigInteger, com/esotericsoftware/kryo/serializers/DefaultSerializers$BigIntegerSerializer);
        addDefaultSerializer(java/math/BigDecimal, com/esotericsoftware/kryo/serializers/DefaultSerializers$BigDecimalSerializer);
        addDefaultSerializer(java/lang/Class, com/esotericsoftware/kryo/serializers/DefaultSerializers$ClassSerializer);
        addDefaultSerializer(java/util/Date, com/esotericsoftware/kryo/serializers/DefaultSerializers$DateSerializer);
        addDefaultSerializer(java/lang/Enum, com/esotericsoftware/kryo/serializers/DefaultSerializers$EnumSerializer);
        addDefaultSerializer(java/util/EnumSet, com/esotericsoftware/kryo/serializers/DefaultSerializers$EnumSetSerializer);
        addDefaultSerializer(java/util/Currency, com/esotericsoftware/kryo/serializers/DefaultSerializers$CurrencySerializer);
        addDefaultSerializer(java/lang/StringBuffer, com/esotericsoftware/kryo/serializers/DefaultSerializers$StringBufferSerializer);
        addDefaultSerializer(java/lang/StringBuilder, com/esotericsoftware/kryo/serializers/DefaultSerializers$StringBuilderSerializer);
        addDefaultSerializer(Collections.EMPTY_LIST.getClass(), com/esotericsoftware/kryo/serializers/DefaultSerializers$CollectionsEmptyListSerializer);
        addDefaultSerializer(Collections.EMPTY_MAP.getClass(), com/esotericsoftware/kryo/serializers/DefaultSerializers$CollectionsEmptyMapSerializer);
        addDefaultSerializer(Collections.EMPTY_SET.getClass(), com/esotericsoftware/kryo/serializers/DefaultSerializers$CollectionsEmptySetSerializer);
        addDefaultSerializer(Collections.singletonList(null).getClass(), com/esotericsoftware/kryo/serializers/DefaultSerializers$CollectionsSingletonListSerializer);
        addDefaultSerializer(Collections.singletonMap(null, null).getClass(), com/esotericsoftware/kryo/serializers/DefaultSerializers$CollectionsSingletonMapSerializer);
        addDefaultSerializer(Collections.singleton(null).getClass(), com/esotericsoftware/kryo/serializers/DefaultSerializers$CollectionsSingletonSetSerializer);
        addDefaultSerializer(java/util/TreeSet, com/esotericsoftware/kryo/serializers/DefaultSerializers$TreeSetSerializer);
        addDefaultSerializer(java/util/Collection, com/esotericsoftware/kryo/serializers/CollectionSerializer);
        addDefaultSerializer(java/util/concurrent/ConcurrentSkipListMap, com/esotericsoftware/kryo/serializers/DefaultSerializers$ConcurrentSkipListMapSerializer);
        addDefaultSerializer(java/util/TreeMap, com/esotericsoftware/kryo/serializers/DefaultSerializers$TreeMapSerializer);
        addDefaultSerializer(java/util/Map, com/esotericsoftware/kryo/serializers/MapSerializer);
        addDefaultSerializer(java/util/TimeZone, com/esotericsoftware/kryo/serializers/DefaultSerializers$TimeZoneSerializer);
        addDefaultSerializer(java/util/Calendar, com/esotericsoftware/kryo/serializers/DefaultSerializers$CalendarSerializer);
        addDefaultSerializer(java/util/Locale, com/esotericsoftware/kryo/serializers/DefaultSerializers$LocaleSerializer);
        addDefaultSerializer(java/nio/charset/Charset, com/esotericsoftware/kryo/serializers/DefaultSerializers$CharsetSerializer);
        addDefaultSerializer(java/net/URL, com/esotericsoftware/kryo/serializers/DefaultSerializers$URLSerializer);
        addDefaultSerializer(Arrays.asList(new Object[0]).getClass(), com/esotericsoftware/kryo/serializers/DefaultSerializers$ArraysAsListSerializer);
        addDefaultSerializer(Void.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.VoidSerializer());
        addDefaultSerializer(java/util/PriorityQueue, new com.esotericsoftware.kryo.serializers.DefaultSerializers.PriorityQueueSerializer());
        addDefaultSerializer(java/util/BitSet, new com.esotericsoftware.kryo.serializers.DefaultSerializers.BitSetSerializer());
        addDefaultSerializer(com/esotericsoftware/kryo/KryoSerializable, com/esotericsoftware/kryo/serializers/DefaultSerializers$KryoSerializableSerializer);
        OptionalSerializers.addDefaultSerializers(this);
        TimeSerializers.addDefaultSerializers(this);
        ImmutableCollectionsSerializers.addDefaultSerializers(this);
        if(Util.isClassAvailable("java.lang.Record"))
            addDefaultSerializer("java.lang.Record", com/esotericsoftware/kryo/serializers/RecordSerializer);
        lowPriorityDefaultSerializerCount = defaultSerializers.size();
        register(Integer.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.IntSerializer());
        register(java/lang/String, new com.esotericsoftware.kryo.serializers.DefaultSerializers.StringSerializer());
        register(Float.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.FloatSerializer());
        register(Boolean.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.BooleanSerializer());
        register(Byte.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.ByteSerializer());
        register(Character.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.CharSerializer());
        register(Short.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.ShortSerializer());
        register(Long.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.LongSerializer());
        register(Double.TYPE, new com.esotericsoftware.kryo.serializers.DefaultSerializers.DoubleSerializer());
    }

    public void setDefaultSerializer(SerializerFactory serializer)
    {
        if(serializer == null)
        {
            throw new IllegalArgumentException("serializer cannot be null.");
        } else
        {
            defaultSerializer = serializer;
            return;
        }
    }

    public void setDefaultSerializer(Class serializer)
    {
        if(serializer == null)
        {
            throw new IllegalArgumentException("serializer cannot be null.");
        } else
        {
            defaultSerializer = new SerializerFactory.ReflectionSerializerFactory(serializer);
            return;
        }
    }

    public void addDefaultSerializer(Class type, Serializer serializer)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(serializer == null)
        {
            throw new IllegalArgumentException("serializer cannot be null.");
        } else
        {
            insertDefaultSerializer(type, new SerializerFactory.SingletonSerializerFactory(serializer));
            return;
        }
    }

    public void addDefaultSerializer(Class type, SerializerFactory serializerFactory)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(serializerFactory == null)
        {
            throw new IllegalArgumentException("serializerFactory cannot be null.");
        } else
        {
            insertDefaultSerializer(type, serializerFactory);
            return;
        }
    }

    private void addDefaultSerializer(String className, Class serializer)
    {
        try
        {
            addDefaultSerializer(Class.forName(className), serializer);
        }
        catch(ClassNotFoundException e)
        {
            throw new KryoException((new StringBuilder()).append("default serializer cannot be added: ").append(className).toString());
        }
    }

    public void addDefaultSerializer(Class type, Class serializerClass)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(serializerClass == null)
        {
            throw new IllegalArgumentException("serializerClass cannot be null.");
        } else
        {
            insertDefaultSerializer(type, new SerializerFactory.ReflectionSerializerFactory(serializerClass));
            return;
        }
    }

    private int insertDefaultSerializer(Class type, SerializerFactory factory)
    {
        int lowest = 0;
        int i = 0;
        for(int n = defaultSerializers.size() - lowPriorityDefaultSerializerCount; i < n; i++)
            if(type.isAssignableFrom(((DefaultSerializerEntry)defaultSerializers.get(i)).type))
                lowest = i + 1;

        defaultSerializers.add(lowest, new DefaultSerializerEntry(type, factory));
        return lowest;
    }

    public Serializer getDefaultSerializer(Class type)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        Serializer serializerForAnnotation = getDefaultSerializerForAnnotatedType(type);
        if(serializerForAnnotation != null)
            return serializerForAnnotation;
        int i = 0;
        for(int n = defaultSerializers.size(); i < n; i++)
        {
            DefaultSerializerEntry entry = (DefaultSerializerEntry)defaultSerializers.get(i);
            if(entry.type.isAssignableFrom(type) && entry.serializerFactory.isSupported(type))
                return entry.serializerFactory.newSerializer(this, type);
        }

        return newDefaultSerializer(type);
    }

    protected Serializer getDefaultSerializerForAnnotatedType(Class type)
    {
        if(type.isAnnotationPresent(com/esotericsoftware/kryo/DefaultSerializer))
        {
            DefaultSerializer annotation = (DefaultSerializer)type.getAnnotation(com/esotericsoftware/kryo/DefaultSerializer);
            return Util.newFactory(annotation.serializerFactory(), annotation.value()).newSerializer(this, type);
        } else
        {
            return null;
        }
    }

    protected Serializer newDefaultSerializer(Class type)
    {
        return defaultSerializer.newSerializer(this, type);
    }

    public Registration register(Class type)
    {
        Registration registration = classResolver.getRegistration(type);
        if(registration != null)
            return registration;
        else
            return register(type, getDefaultSerializer(type));
    }

    public Registration register(Class type, int id)
    {
        Registration registration = classResolver.getRegistration(type);
        if(registration != null)
            return registration;
        else
            return register(type, getDefaultSerializer(type), id);
    }

    public Registration register(Class type, Serializer serializer)
    {
        Registration registration = classResolver.getRegistration(type);
        if(registration != null)
        {
            registration.setSerializer(serializer);
            return registration;
        } else
        {
            return classResolver.register(new Registration(type, serializer, getNextRegistrationId()));
        }
    }

    public Registration register(Class type, Serializer serializer, int id)
    {
        if(id < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("id must be >= 0: ").append(id).toString());
        else
            return register(new Registration(type, serializer, id));
    }

    public Registration register(Registration registration)
    {
        int id = registration.getId();
        if(id < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("id must be > 0: ").append(id).toString());
        Registration existing = classResolver.unregister(id);
        if(Log.DEBUG && existing != null && existing.getType() != registration.getType())
            Log.debug("kryo", (new StringBuilder()).append("Registration overwritten: ").append(existing).append(" -> ").append(registration).toString());
        return classResolver.register(registration);
    }

    public int getNextRegistrationId()
    {
        for(; nextRegisterID != -2; nextRegisterID++)
            if(classResolver.getRegistration(nextRegisterID) == null)
                return nextRegisterID;

        throw new KryoException("No registration IDs are available.");
    }

    public Registration getRegistration(Class type)
    {
        Registration registration;
label0:
        {
label1:
            {
                if(type == null)
                    throw new IllegalArgumentException("type cannot be null.");
                registration = classResolver.getRegistration(type);
                if(registration != null)
                    break label0;
                if(Proxy.isProxyClass(type))
                {
                    registration = getRegistration(java/lang/reflect/InvocationHandler);
                    break label1;
                }
                if(!type.isEnum() && java/lang/Enum.isAssignableFrom(type) && type != java/lang/Enum)
                {
                    do
                    {
                        type = type.getSuperclass();
                        if(type == null)
                            break label1;
                    } while(!type.isEnum());
                    registration = classResolver.getRegistration(type);
                } else
                if(java/util/EnumSet.isAssignableFrom(type))
                    registration = classResolver.getRegistration(java/util/EnumSet);
                else
                if(isClosure(type))
                    registration = classResolver.getRegistration(com/esotericsoftware/kryo/serializers/ClosureSerializer$Closure);
            }
            if(registration == null)
            {
                if(registrationRequired)
                    throw new IllegalArgumentException(unregisteredClassMessage(type));
                if(Log.WARN && warnUnregisteredClasses)
                    Log.warn(unregisteredClassMessage(type));
                registration = classResolver.registerImplicit(type);
            }
        }
        return registration;
    }

    protected String unregisteredClassMessage(Class type)
    {
        return (new StringBuilder()).append("Class is not registered: ").append(Util.className(type)).append("\nNote: To register this class use: kryo.register(").append(Util.canonicalName(type)).append(".class);").toString();
    }

    public Registration getRegistration(int classID)
    {
        return classResolver.getRegistration(classID);
    }

    public Serializer getSerializer(Class type)
    {
        return getRegistration(type).getSerializer();
    }

    public Registration writeClass(Output output, Class type)
    {
        if(output == null)
            throw new IllegalArgumentException("output cannot be null.");
        Registration registration = classResolver.writeClass(output, type);
        if(depth == 0 && autoReset)
            reset();
        return registration;
        Exception exception;
        exception;
        if(depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public void writeObject(Output output, Object object)
    {
        if(output == null)
            throw new IllegalArgumentException("output cannot be null.");
        if(object == null)
            throw new IllegalArgumentException("object cannot be null.");
        beginObject();
        if(references && writeReferenceOrNull(output, object, false))
        {
            if(--depth == 0 && autoReset)
                reset();
            return;
        }
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Write", object, output.position());
        getRegistration(object.getClass()).getSerializer().write(this, output, object);
        if(--depth == 0 && autoReset)
            reset();
        break MISSING_BLOCK_LABEL_178;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public void writeObject(Output output, Object object, Serializer serializer)
    {
        if(output == null)
            throw new IllegalArgumentException("output cannot be null.");
        if(object == null)
            throw new IllegalArgumentException("object cannot be null.");
        if(serializer == null)
            throw new IllegalArgumentException("serializer cannot be null.");
        beginObject();
        if(references && writeReferenceOrNull(output, object, false))
        {
            if(--depth == 0 && autoReset)
                reset();
            return;
        }
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Write", object, output.position());
        serializer.write(this, output, object);
        if(--depth == 0 && autoReset)
            reset();
        break MISSING_BLOCK_LABEL_184;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public void writeObjectOrNull(Output output, Object object, Class type)
    {
        if(output == null)
            throw new IllegalArgumentException("output cannot be null.");
        beginObject();
        Serializer serializer = getRegistration(type).getSerializer();
        if(references)
        {
            if(writeReferenceOrNull(output, object, true))
            {
                if(--depth == 0 && autoReset)
                    reset();
                return;
            }
            break MISSING_BLOCK_LABEL_185;
        }
        if(serializer.getAcceptsNull())
            break MISSING_BLOCK_LABEL_185;
        if(object != null)
            break MISSING_BLOCK_LABEL_144;
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Write", object, output.position());
        output.writeByte((byte)0);
        if(--depth == 0 && autoReset)
            reset();
        return;
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Write: <not null>").append(Util.pos(output.position())).toString());
        output.writeByte((byte)1);
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Write", object, output.position());
        serializer.write(this, output, object);
        if(--depth == 0 && autoReset)
            reset();
        break MISSING_BLOCK_LABEL_281;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public void writeObjectOrNull(Output output, Object object, Serializer serializer)
    {
        if(output == null)
            throw new IllegalArgumentException("output cannot be null.");
        if(serializer == null)
            throw new IllegalArgumentException("serializer cannot be null.");
        beginObject();
        if(references)
        {
            if(writeReferenceOrNull(output, object, true))
            {
                if(--depth == 0 && autoReset)
                    reset();
                return;
            }
            break MISSING_BLOCK_LABEL_188;
        }
        if(serializer.getAcceptsNull())
            break MISSING_BLOCK_LABEL_188;
        if(object != null)
            break MISSING_BLOCK_LABEL_147;
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Write", null, output.position());
        output.writeByte((byte)0);
        if(--depth == 0 && autoReset)
            reset();
        return;
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Write: <not null>").append(Util.pos(output.position())).toString());
        output.writeByte((byte)1);
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Write", object, output.position());
        serializer.write(this, output, object);
        if(--depth == 0 && autoReset)
            reset();
        break MISSING_BLOCK_LABEL_283;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public void writeClassAndObject(Output output, Object object)
    {
        if(output == null)
            throw new IllegalArgumentException("output cannot be null.");
        beginObject();
        if(object != null)
            break MISSING_BLOCK_LABEL_55;
        writeClass(output, null);
        if(--depth == 0 && autoReset)
            reset();
        return;
        Registration registration = writeClass(output, object.getClass());
        if(references && writeReferenceOrNull(output, object, false))
        {
            if(--depth == 0 && autoReset)
                reset();
            return;
        }
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Write", object, output.position());
        registration.getSerializer().write(this, output, object);
        if(--depth == 0 && autoReset)
            reset();
        break MISSING_BLOCK_LABEL_206;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    boolean writeReferenceOrNull(Output output, Object object, boolean mayBeNull)
    {
        if(object == null)
        {
            if(Log.TRACE || Log.DEBUG && depth == 1)
                Util.log("Write", null, output.position());
            output.writeByte((byte)0);
            return true;
        }
        if(!referenceResolver.useReferences(object.getClass()))
        {
            if(mayBeNull)
            {
                if(Log.TRACE)
                    Log.trace("kryo", (new StringBuilder()).append("Write: <not null>").append(Util.pos(output.position())).toString());
                output.writeByte((byte)1);
            }
            return false;
        }
        int id = referenceResolver.getWrittenId(object);
        if(id != -1)
        {
            if(Log.DEBUG)
                Log.debug("kryo", (new StringBuilder()).append("Write reference ").append(id).append(": ").append(Util.string(object)).append(Util.pos(output.position())).toString());
            output.writeVarInt(id + 2, true);
            return true;
        }
        id = referenceResolver.addWrittenObject(object);
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Write: <not null>").append(Util.pos(output.position())).toString());
        output.writeByte((byte)1);
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Write initial reference ").append(id).append(": ").append(Util.string(object)).append(Util.pos(output.position())).toString());
        return false;
    }

    public Registration readClass(Input input)
    {
        if(input == null)
            throw new IllegalArgumentException("input cannot be null.");
        Registration registration = classResolver.readClass(input);
        if(depth == 0 && autoReset)
            reset();
        return registration;
        Exception exception;
        exception;
        if(depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public Object readObject(Input input, Class type)
    {
        if(input == null)
            throw new IllegalArgumentException("input cannot be null.");
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        beginObject();
        int stackSize;
        Object obj1;
        if(!references)
            break MISSING_BLOCK_LABEL_124;
        stackSize = readReferenceOrNull(input, type, false);
        if(stackSize != -1)
            break MISSING_BLOCK_LABEL_89;
        obj1 = readObject;
        if(--depth == 0 && autoReset)
            reset();
        return obj1;
        Object object;
        object = getRegistration(type).getSerializer().read(this, input, type);
        if(stackSize == readReferenceIds.size)
            reference(object);
        break MISSING_BLOCK_LABEL_139;
        object = getRegistration(type).getSerializer().read(this, input, type);
        Object obj;
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Read", object, input.position());
        obj = object;
        if(--depth == 0 && autoReset)
            reset();
        return obj;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public Object readObject(Input input, Class type, Serializer serializer)
    {
        if(input == null)
            throw new IllegalArgumentException("input cannot be null.");
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(serializer == null)
            throw new IllegalArgumentException("serializer cannot be null.");
        beginObject();
        int stackSize;
        Object obj1;
        if(!references)
            break MISSING_BLOCK_LABEL_133;
        stackSize = readReferenceOrNull(input, type, false);
        if(stackSize != -1)
            break MISSING_BLOCK_LABEL_103;
        obj1 = readObject;
        if(--depth == 0 && autoReset)
            reset();
        return obj1;
        Object object;
        object = serializer.read(this, input, type);
        if(stackSize == readReferenceIds.size)
            reference(object);
        break MISSING_BLOCK_LABEL_142;
        object = serializer.read(this, input, type);
        Object obj;
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Read", object, input.position());
        obj = object;
        if(--depth == 0 && autoReset)
            reset();
        return obj;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public Object readObjectOrNull(Input input, Class type)
    {
        if(input == null)
            throw new IllegalArgumentException("input cannot be null.");
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        beginObject();
        int stackSize;
        Object obj;
        if(!references)
            break MISSING_BLOCK_LABEL_124;
        stackSize = readReferenceOrNull(input, type, true);
        if(stackSize != -1)
            break MISSING_BLOCK_LABEL_89;
        obj = readObject;
        if(--depth == 0 && autoReset)
            reset();
        return obj;
        Object object;
        object = getRegistration(type).getSerializer().read(this, input, type);
        if(stackSize == readReferenceIds.size)
            reference(object);
        break MISSING_BLOCK_LABEL_220;
        Serializer serializer;
        serializer = getRegistration(type).getSerializer();
        if(serializer.getAcceptsNull() || input.readByte() != 0)
            break MISSING_BLOCK_LABEL_211;
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Read", null, input.position());
        obj = null;
        if(--depth == 0 && autoReset)
            reset();
        return obj;
        object = serializer.read(this, input, type);
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Read", object, input.position());
        serializer = ((Serializer) (object));
        if(--depth == 0 && autoReset)
            reset();
        return serializer;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public Object readObjectOrNull(Input input, Class type, Serializer serializer)
    {
        if(input == null)
            throw new IllegalArgumentException("input cannot be null.");
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(serializer == null)
            throw new IllegalArgumentException("serializer cannot be null.");
        beginObject();
        int stackSize;
        Object obj1;
        if(!references)
            break MISSING_BLOCK_LABEL_133;
        stackSize = readReferenceOrNull(input, type, true);
        if(stackSize != -1)
            break MISSING_BLOCK_LABEL_103;
        obj1 = readObject;
        if(--depth == 0 && autoReset)
            reset();
        return obj1;
        Object object;
        object = serializer.read(this, input, type);
        if(stackSize == readReferenceIds.size)
            reference(object);
        break MISSING_BLOCK_LABEL_218;
        Object obj;
        if(serializer.getAcceptsNull() || input.readByte() != 0)
            break MISSING_BLOCK_LABEL_209;
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Read", null, input.position());
        obj = null;
        if(--depth == 0 && autoReset)
            reset();
        return obj;
        object = serializer.read(this, input, type);
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Read", object, input.position());
        obj = object;
        if(--depth == 0 && autoReset)
            reset();
        return obj;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    public Object readClassAndObject(Input input)
    {
        if(input == null)
            throw new IllegalArgumentException("input cannot be null.");
        beginObject();
        Registration registration;
        Class type;
        registration = readClass(input);
        if(registration != null)
            break MISSING_BLOCK_LABEL_58;
        type = null;
        if(--depth == 0 && autoReset)
            reset();
        return type;
        int stackSize;
        Object obj1;
        type = registration.getType();
        if(!references)
            break MISSING_BLOCK_LABEL_152;
        stackSize = readReferenceOrNull(input, type, false);
        if(stackSize != -1)
            break MISSING_BLOCK_LABEL_119;
        obj1 = readObject;
        if(--depth == 0 && autoReset)
            reset();
        return obj1;
        Object object;
        object = registration.getSerializer().read(this, input, type);
        if(stackSize == readReferenceIds.size)
            reference(object);
        break MISSING_BLOCK_LABEL_164;
        object = registration.getSerializer().read(this, input, type);
        Object obj;
        if(Log.TRACE || Log.DEBUG && depth == 1)
            Util.log("Read", object, input.position());
        obj = object;
        if(--depth == 0 && autoReset)
            reset();
        return obj;
        Exception exception;
        exception;
        if(--depth == 0 && autoReset)
            reset();
        throw exception;
    }

    int readReferenceOrNull(Input input, Class type, boolean mayBeNull)
    {
        if(type.isPrimitive())
            type = Util.getWrapperClass(type);
        boolean referencesSupported = referenceResolver.useReferences(type);
        int id;
        if(mayBeNull)
        {
            id = input.readVarInt(true);
            if(id == 0)
            {
                if(Log.TRACE || Log.DEBUG && depth == 1)
                    Util.log("Read", null, input.position());
                readObject = null;
                return -1;
            }
            if(!referencesSupported)
            {
                readReferenceIds.add(-2);
                return readReferenceIds.size;
            }
        } else
        {
            if(!referencesSupported)
            {
                readReferenceIds.add(-2);
                return readReferenceIds.size;
            }
            id = input.readVarInt(true);
        }
        if(id == 1)
        {
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Read: <not null>").append(Util.pos(input.position())).toString());
            id = referenceResolver.nextReadId(type);
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Read initial reference ").append(id).append(": ").append(Util.className(type)).append(Util.pos(input.position())).toString());
            readReferenceIds.add(id);
            return readReferenceIds.size;
        }
        id -= 2;
        try
        {
            readObject = referenceResolver.getReadObject(type, id);
        }
        catch(Exception e)
        {
            throw new KryoException((new StringBuilder()).append("Unable to resolve reference for ").append(Util.className(type)).append(" with id: ").append(id).toString(), e);
        }
        if(Log.DEBUG)
            Log.debug("kryo", (new StringBuilder()).append("Read reference ").append(id).append(": ").append(Util.string(readObject)).append(Util.pos(input.position())).toString());
        return -1;
    }

    public void reference(Object object)
    {
        if(copyDepth > 0)
        {
            if(needsCopyReference != null)
            {
                if(object == null)
                    throw new IllegalArgumentException("object cannot be null.");
                originalToCopy.put(needsCopyReference, object);
                needsCopyReference = null;
            }
        } else
        if(references && object != null)
        {
            int id = readReferenceIds.pop();
            if(id != -2)
                referenceResolver.setReadObject(id, object);
        }
    }

    public void reset()
    {
        depth = 0;
        if(graphContext != null)
            graphContext.clear(2048);
        classResolver.reset();
        if(references)
        {
            referenceResolver.reset();
            readObject = null;
        }
        copyDepth = 0;
        if(originalToCopy != null)
            originalToCopy.clear(2048);
        if(Log.TRACE)
            Log.trace("kryo", "Object graph complete.");
    }

    public Object copy(Object object)
    {
        if(object == null)
            return null;
        if(copyShallow)
            return object;
        copyDepth++;
        Object obj;
        if(originalToCopy == null)
            originalToCopy = new IdentityMap();
        Object existingCopy = originalToCopy.get(object);
        if(existingCopy == null)
            break MISSING_BLOCK_LABEL_78;
        obj = existingCopy;
        if(--copyDepth == 0)
            reset();
        return obj;
        Object obj1;
        if(copyReferences)
            needsCopyReference = object;
        Object copy;
        if(object instanceof KryoCopyable)
            copy = ((KryoCopyable)object).copy(this);
        else
            copy = getSerializer(object.getClass()).copy(this, object);
        if(needsCopyReference != null)
            reference(copy);
        if(Log.TRACE || Log.DEBUG && copyDepth == 1)
            Util.log("Copy", copy, -1);
        obj1 = copy;
        if(--copyDepth == 0)
            reset();
        return obj1;
        Exception exception;
        exception;
        if(--copyDepth == 0)
            reset();
        throw exception;
    }

    public Object copy(Object object, Serializer serializer)
    {
        if(object == null)
            return null;
        if(copyShallow)
            return object;
        copyDepth++;
        Object obj;
        if(originalToCopy == null)
            originalToCopy = new IdentityMap();
        Object existingCopy = originalToCopy.get(object);
        if(existingCopy == null)
            break MISSING_BLOCK_LABEL_80;
        obj = existingCopy;
        if(--copyDepth == 0)
            reset();
        return obj;
        Object obj1;
        if(copyReferences)
            needsCopyReference = object;
        Object copy;
        if(object instanceof KryoCopyable)
            copy = ((KryoCopyable)object).copy(this);
        else
            copy = serializer.copy(this, object);
        if(needsCopyReference != null)
            reference(copy);
        if(Log.TRACE || Log.DEBUG && copyDepth == 1)
            Util.log("Copy", copy, -1);
        obj1 = copy;
        if(--copyDepth == 0)
            reset();
        return obj1;
        Exception exception;
        exception;
        if(--copyDepth == 0)
            reset();
        throw exception;
    }

    public Object copyShallow(Object object)
    {
        if(object == null)
            return null;
        copyDepth++;
        copyShallow = true;
        Object obj;
        if(originalToCopy == null)
            originalToCopy = new IdentityMap();
        Object existingCopy = originalToCopy.get(object);
        if(existingCopy == null)
            break MISSING_BLOCK_LABEL_79;
        obj = existingCopy;
        copyShallow = false;
        if(--copyDepth == 0)
            reset();
        return obj;
        Object obj1;
        if(copyReferences)
            needsCopyReference = object;
        Object copy;
        if(object instanceof KryoCopyable)
            copy = ((KryoCopyable)object).copy(this);
        else
            copy = getSerializer(object.getClass()).copy(this, object);
        if(needsCopyReference != null)
            reference(copy);
        if(Log.TRACE || Log.DEBUG && copyDepth == 1)
            Util.log("Shallow copy", copy, -1);
        obj1 = copy;
        copyShallow = false;
        if(--copyDepth == 0)
            reset();
        return obj1;
        Exception exception;
        exception;
        copyShallow = false;
        if(--copyDepth == 0)
            reset();
        throw exception;
    }

    public Object copyShallow(Object object, Serializer serializer)
    {
        if(object == null)
            return null;
        copyDepth++;
        copyShallow = true;
        Object obj;
        if(originalToCopy == null)
            originalToCopy = new IdentityMap();
        Object existingCopy = originalToCopy.get(object);
        if(existingCopy == null)
            break MISSING_BLOCK_LABEL_81;
        obj = existingCopy;
        copyShallow = false;
        if(--copyDepth == 0)
            reset();
        return obj;
        Object obj1;
        if(copyReferences)
            needsCopyReference = object;
        Object copy;
        if(object instanceof KryoCopyable)
            copy = ((KryoCopyable)object).copy(this);
        else
            copy = serializer.copy(this, object);
        if(needsCopyReference != null)
            reference(copy);
        if(Log.TRACE || Log.DEBUG && copyDepth == 1)
            Util.log("Shallow copy", copy, -1);
        obj1 = copy;
        copyShallow = false;
        if(--copyDepth == 0)
            reset();
        return obj1;
        Exception exception;
        exception;
        copyShallow = false;
        if(--copyDepth == 0)
            reset();
        throw exception;
    }

    private void beginObject()
    {
        if(Log.DEBUG)
            if(depth == 0)
                thread = Thread.currentThread();
            else
            if(thread != Thread.currentThread())
                throw new ConcurrentModificationException("Kryo must not be accessed concurrently by multiple threads.");
        if(depth == maxDepth)
        {
            throw new KryoException((new StringBuilder()).append("Max depth exceeded: ").append(depth).toString());
        } else
        {
            depth++;
            return;
        }
    }

    public ClassResolver getClassResolver()
    {
        return classResolver;
    }

    public ReferenceResolver getReferenceResolver()
    {
        return referenceResolver;
    }

    public void setClassLoader(ClassLoader classLoader)
    {
        if(classLoader == null)
        {
            throw new IllegalArgumentException("classLoader cannot be null.");
        } else
        {
            this.classLoader = classLoader;
            return;
        }
    }

    public ClassLoader getClassLoader()
    {
        return classLoader;
    }

    public void setRegistrationRequired(boolean registrationRequired)
    {
        this.registrationRequired = registrationRequired;
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Registration required: ").append(registrationRequired).toString());
    }

    public boolean isRegistrationRequired()
    {
        return registrationRequired;
    }

    public void setWarnUnregisteredClasses(boolean warnUnregisteredClasses)
    {
        this.warnUnregisteredClasses = warnUnregisteredClasses;
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Warn unregistered classes: ").append(warnUnregisteredClasses).toString());
    }

    public boolean getWarnUnregisteredClasses()
    {
        return warnUnregisteredClasses;
    }

    public boolean setReferences(boolean references)
    {
        boolean old = this.references;
        if(references == old)
            return references;
        if(old)
        {
            referenceResolver.reset();
            readObject = null;
        }
        this.references = references;
        if(references && referenceResolver == null)
            referenceResolver = new MapReferenceResolver();
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("References: ").append(references).toString());
        return !references;
    }

    public void setCopyReferences(boolean copyReferences)
    {
        this.copyReferences = copyReferences;
    }

    public void setReferenceResolver(ReferenceResolver referenceResolver)
    {
        if(referenceResolver == null)
            throw new IllegalArgumentException("referenceResolver cannot be null.");
        references = true;
        this.referenceResolver = referenceResolver;
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Reference resolver: ").append(referenceResolver.getClass().getName()).toString());
    }

    public boolean getReferences()
    {
        return references;
    }

    public void setInstantiatorStrategy(InstantiatorStrategy strategy)
    {
        this.strategy = strategy;
    }

    public InstantiatorStrategy getInstantiatorStrategy()
    {
        return strategy;
    }

    protected ObjectInstantiator newInstantiator(Class type)
    {
        return strategy.newInstantiatorOf(type);
    }

    public Object newInstance(Class type)
    {
        Registration registration = getRegistration(type);
        ObjectInstantiator instantiator = registration.getInstantiator();
        if(instantiator == null)
        {
            instantiator = newInstantiator(type);
            registration.setInstantiator(instantiator);
        }
        return instantiator.newInstance();
    }

    public ObjectMap getContext()
    {
        if(context == null)
            context = new ObjectMap();
        return context;
    }

    public ObjectMap getGraphContext()
    {
        if(graphContext == null)
            graphContext = new ObjectMap();
        return graphContext;
    }

    public int getDepth()
    {
        return depth;
    }

    public IdentityMap getOriginalToCopyMap()
    {
        return originalToCopy;
    }

    public void setAutoReset(boolean autoReset)
    {
        this.autoReset = autoReset;
    }

    public void setMaxDepth(int maxDepth)
    {
        if(maxDepth <= 0)
        {
            throw new IllegalArgumentException("maxDepth must be > 0.");
        } else
        {
            this.maxDepth = maxDepth;
            return;
        }
    }

    public boolean isFinal(Class type)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(type.isArray())
            return Modifier.isFinal(Util.getElementClass(type).getModifiers());
        else
            return Modifier.isFinal(type.getModifiers());
    }

    public boolean isClosure(Class type)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        else
            return type.getName().indexOf('/') >= 0;
    }

    public Generics getGenerics()
    {
        return generics;
    }

    public void setOptimizedGenerics(boolean optimizedGenerics)
    {
        generics = ((Generics) (optimizedGenerics ? ((Generics) (new DefaultGenerics(this))) : NoGenerics.INSTANCE));
    }

    public static final byte NULL = 0;
    public static final byte NOT_NULL = 1;
    private static final int REF = -1;
    private static final int NO_REF = -2;
    private static final int DEFAULT_SERIALIZER_SIZE = 68;
    private SerializerFactory defaultSerializer;
    private final ArrayList defaultSerializers;
    private final int lowPriorityDefaultSerializerCount;
    private final ClassResolver classResolver;
    private int nextRegisterID;
    private ClassLoader classLoader;
    private InstantiatorStrategy strategy;
    private boolean registrationRequired;
    private boolean warnUnregisteredClasses;
    private int depth;
    private int maxDepth;
    private boolean autoReset;
    private volatile Thread thread;
    private ObjectMap context;
    private ObjectMap graphContext;
    private ReferenceResolver referenceResolver;
    private final IntArray readReferenceIds;
    private boolean references;
    private boolean copyReferences;
    private Object readObject;
    private int copyDepth;
    private boolean copyShallow;
    private IdentityMap originalToCopy;
    private Object needsCopyReference;
    private Generics generics;
}
