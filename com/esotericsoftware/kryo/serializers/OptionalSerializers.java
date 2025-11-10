// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OptionalSerializers.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.Serializer;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.Util;
import java.util.*;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            ImmutableSerializer

public final class OptionalSerializers
{
    public static class OptionalDoubleSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, OptionalDouble object)
        {
            output.writeBoolean(object.isPresent());
            if(object.isPresent())
                output.writeDouble(object.getAsDouble());
        }

        public OptionalDouble read(Kryo kryo, Input input, Class type)
        {
            boolean present = input.readBoolean();
            return present ? OptionalDouble.of(input.readDouble()) : OptionalDouble.empty();
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (OptionalDouble)obj);
        }

        public OptionalDoubleSerializer()
        {
        }
    }

    public static class OptionalLongSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, OptionalLong object)
        {
            output.writeBoolean(object.isPresent());
            if(object.isPresent())
                output.writeLong(object.getAsLong());
        }

        public OptionalLong read(Kryo kryo, Input input, Class type)
        {
            boolean present = input.readBoolean();
            return present ? OptionalLong.of(input.readLong()) : OptionalLong.empty();
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (OptionalLong)obj);
        }

        public OptionalLongSerializer()
        {
        }
    }

    public static class OptionalIntSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, OptionalInt object)
        {
            output.writeBoolean(object.isPresent());
            if(object.isPresent())
                output.writeInt(object.getAsInt());
        }

        public OptionalInt read(Kryo kryo, Input input, Class type)
        {
            boolean present = input.readBoolean();
            return present ? OptionalInt.of(input.readInt()) : OptionalInt.empty();
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (OptionalInt)obj);
        }

        public OptionalIntSerializer()
        {
        }
    }

    public static class OptionalSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, Optional object)
        {
            Object nullable = object.isPresent() ? object.get() : null;
            kryo.writeClassAndObject(output, nullable);
        }

        public Optional read(Kryo kryo, Input input, Class type)
        {
            return Optional.ofNullable(kryo.readClassAndObject(input));
        }

        public Optional copy(Kryo kryo, Optional original)
        {
            if(original.isPresent())
                return Optional.of(kryo.copy(original.get()));
            else
                return original;
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (Optional)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Optional)obj);
        }

        public OptionalSerializer()
        {
            setAcceptsNull(false);
        }
    }


    public OptionalSerializers()
    {
    }

    public static void addDefaultSerializers(Kryo kryo)
    {
        if(Util.isClassAvailable("java.util.Optional"))
            kryo.addDefaultSerializer(java/util/Optional, com/esotericsoftware/kryo/serializers/OptionalSerializers$OptionalSerializer);
        if(Util.isClassAvailable("java.util.OptionalInt"))
            kryo.addDefaultSerializer(java/util/OptionalInt, com/esotericsoftware/kryo/serializers/OptionalSerializers$OptionalIntSerializer);
        if(Util.isClassAvailable("java.util.OptionalLong"))
            kryo.addDefaultSerializer(java/util/OptionalLong, com/esotericsoftware/kryo/serializers/OptionalSerializers$OptionalLongSerializer);
        if(Util.isClassAvailable("java.util.OptionalDouble"))
            kryo.addDefaultSerializer(java/util/OptionalDouble, com/esotericsoftware/kryo/serializers/OptionalSerializers$OptionalDoubleSerializer);
    }
}
