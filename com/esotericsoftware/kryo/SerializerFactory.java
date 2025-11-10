// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializerFactory.java

package com.esotericsoftware.kryo;

import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import com.esotericsoftware.kryo.serializers.FieldSerializer;
import com.esotericsoftware.kryo.serializers.TaggedFieldSerializer;
import com.esotericsoftware.kryo.serializers.VersionFieldSerializer;
import com.esotericsoftware.kryo.util.Util;
import java.lang.reflect.Constructor;

// Referenced classes of package com.esotericsoftware.kryo:
//            Kryo, Serializer

public interface SerializerFactory
{
    public static class CompatibleFieldSerializerFactory extends BaseSerializerFactory
    {

        public com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer.CompatibleFieldSerializerConfig getConfig()
        {
            return config;
        }

        public CompatibleFieldSerializer newSerializer(Kryo kryo, Class type)
        {
            return new CompatibleFieldSerializer(kryo, type, config.clone());
        }

        public volatile Serializer newSerializer(Kryo kryo, Class class1)
        {
            return newSerializer(kryo, class1);
        }

        private final com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer.CompatibleFieldSerializerConfig config;

        public CompatibleFieldSerializerFactory()
        {
            config = new com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer.CompatibleFieldSerializerConfig();
        }

        public CompatibleFieldSerializerFactory(com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer.CompatibleFieldSerializerConfig config)
        {
            this.config = config;
        }
    }

    public static class VersionFieldSerializerFactory extends BaseSerializerFactory
    {

        public com.esotericsoftware.kryo.serializers.VersionFieldSerializer.VersionFieldSerializerConfig getConfig()
        {
            return config;
        }

        public VersionFieldSerializer newSerializer(Kryo kryo, Class type)
        {
            return new VersionFieldSerializer(kryo, type, config.clone());
        }

        public volatile Serializer newSerializer(Kryo kryo, Class class1)
        {
            return newSerializer(kryo, class1);
        }

        private final com.esotericsoftware.kryo.serializers.VersionFieldSerializer.VersionFieldSerializerConfig config;

        public VersionFieldSerializerFactory()
        {
            config = new com.esotericsoftware.kryo.serializers.VersionFieldSerializer.VersionFieldSerializerConfig();
        }

        public VersionFieldSerializerFactory(com.esotericsoftware.kryo.serializers.VersionFieldSerializer.VersionFieldSerializerConfig config)
        {
            this.config = config;
        }
    }

    public static class TaggedFieldSerializerFactory extends BaseSerializerFactory
    {

        public com.esotericsoftware.kryo.serializers.TaggedFieldSerializer.TaggedFieldSerializerConfig getConfig()
        {
            return config;
        }

        public TaggedFieldSerializer newSerializer(Kryo kryo, Class type)
        {
            return new TaggedFieldSerializer(kryo, type, config.clone());
        }

        public volatile Serializer newSerializer(Kryo kryo, Class class1)
        {
            return newSerializer(kryo, class1);
        }

        private final com.esotericsoftware.kryo.serializers.TaggedFieldSerializer.TaggedFieldSerializerConfig config;

        public TaggedFieldSerializerFactory()
        {
            config = new com.esotericsoftware.kryo.serializers.TaggedFieldSerializer.TaggedFieldSerializerConfig();
        }

        public TaggedFieldSerializerFactory(com.esotericsoftware.kryo.serializers.TaggedFieldSerializer.TaggedFieldSerializerConfig config)
        {
            this.config = config;
        }
    }

    public static class FieldSerializerFactory extends BaseSerializerFactory
    {

        public com.esotericsoftware.kryo.serializers.FieldSerializer.FieldSerializerConfig getConfig()
        {
            return config;
        }

        public FieldSerializer newSerializer(Kryo kryo, Class type)
        {
            return new FieldSerializer(kryo, type, config.clone());
        }

        public volatile Serializer newSerializer(Kryo kryo, Class class1)
        {
            return newSerializer(kryo, class1);
        }

        private final com.esotericsoftware.kryo.serializers.FieldSerializer.FieldSerializerConfig config;

        public FieldSerializerFactory()
        {
            config = new com.esotericsoftware.kryo.serializers.FieldSerializer.FieldSerializerConfig();
        }

        public FieldSerializerFactory(com.esotericsoftware.kryo.serializers.FieldSerializer.FieldSerializerConfig config)
        {
            this.config = config;
        }
    }

    public static class SingletonSerializerFactory extends BaseSerializerFactory
    {

        public Serializer newSerializer(Kryo kryo, Class type)
        {
            return serializer;
        }

        private final Serializer serializer;

        public SingletonSerializerFactory(Serializer serializer)
        {
            this.serializer = serializer;
        }
    }

    public static class ReflectionSerializerFactory extends BaseSerializerFactory
    {

        public Serializer newSerializer(Kryo kryo, Class type)
        {
            return newSerializer(kryo, serializerClass, type);
        }

        public static Serializer newSerializer(Kryo kryo, Class serializerClass, Class type)
        {
            try
            {
                return (Serializer)serializerClass.getConstructor(new Class[] {
                    com/esotericsoftware/kryo/Kryo, java/lang/Class
                }).newInstance(new Object[] {
                    kryo, type
                });
            }
            catch(NoSuchMethodException ex1) { }
            catch(Exception ex)
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Unable to create serializer \"").append(serializerClass.getName()).append("\" for class: ").append(Util.className(type)).toString(), ex);
            }
            try
            {
                return (Serializer)serializerClass.getConstructor(new Class[] {
                    com/esotericsoftware/kryo/Kryo
                }).newInstance(new Object[] {
                    kryo
                });
            }
            catch(NoSuchMethodException ex2) { }
            try
            {
                return (Serializer)serializerClass.getConstructor(new Class[] {
                    java/lang/Class
                }).newInstance(new Object[] {
                    type
                });
            }
            catch(NoSuchMethodException ex3)
            {
                return (Serializer)serializerClass.newInstance();
            }
        }

        private final Class serializerClass;

        public ReflectionSerializerFactory(Class serializerClass)
        {
            this.serializerClass = serializerClass;
        }
    }

    public static abstract class BaseSerializerFactory
        implements SerializerFactory
    {

        public boolean isSupported(Class type)
        {
            return true;
        }

        public BaseSerializerFactory()
        {
        }
    }


    public abstract Serializer newSerializer(Kryo kryo, Class class1);

    public abstract boolean isSupported(Class class1);
}
