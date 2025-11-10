// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeAdapters.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.*;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.*;
import java.util.concurrent.atomic.*;

// Referenced classes of package com.google.gson.internal.bind:
//            JsonTreeReader

public final class TypeAdapters
{
    private static final class EnumTypeAdapter extends TypeAdapter
    {

        public Enum read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            } else
            {
                return (Enum)nameToConstant.get(in.nextString());
            }
        }

        public void write(JsonWriter out, Enum value)
            throws IOException
        {
            out.value(value != null ? (String)constantToName.get(value) : null);
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (Enum)obj);
        }

        private final Map nameToConstant = new HashMap();
        private final Map constantToName = new HashMap();

        public EnumTypeAdapter(Class classOfT)
        {
            try
            {
                Field afield[] = classOfT.getDeclaredFields();
                int i = afield.length;
                for(int j = 0; j < i; j++)
                {
                    final Field field = afield[j];
                    if(field.isEnumConstant())
                    {
                        AccessController.doPrivileged(new PrivilegedAction() {

                            public Void run()
                            {
                                field.setAccessible(true);
                                return null;
                            }

                            public volatile Object run()
                            {
                                return run();
                            }

                            final Field val$field;
                            final EnumTypeAdapter this$0;

                
                {
                    this.this$0 = EnumTypeAdapter.this;
                    field = field1;
                    super();
                }
                        }
);
                        Enum constant = (Enum)field.get(null);
                        String name = constant.name();
                        SerializedName annotation = (SerializedName)field.getAnnotation(com/google/gson/annotations/SerializedName);
                        if(annotation != null)
                        {
                            name = annotation.value();
                            String as[] = annotation.alternate();
                            int k = as.length;
                            for(int l = 0; l < k; l++)
                            {
                                String alternate = as[l];
                                nameToConstant.put(alternate, constant);
                            }

                        }
                        nameToConstant.put(name, constant);
                        constantToName.put(constant, name);
                    }
                }

            }
            catch(IllegalAccessException e)
            {
                throw new AssertionError(e);
            }
        }
    }


    private TypeAdapters()
    {
        throw new UnsupportedOperationException();
    }

    public static TypeAdapterFactory newFactory(final TypeToken type, final TypeAdapter typeAdapter)
    {
        return new TypeAdapterFactory() {

            public TypeAdapter create(Gson gson, TypeToken typeToken)
            {
                return typeToken.equals(type) ? typeAdapter : null;
            }

            final TypeToken val$type;
            final TypeAdapter val$typeAdapter;

            
            {
                type = typetoken;
                typeAdapter = typeadapter;
                super();
            }
        }
;
    }

    public static TypeAdapterFactory newFactory(final Class type, final TypeAdapter typeAdapter)
    {
        return new TypeAdapterFactory() {

            public TypeAdapter create(Gson gson, TypeToken typeToken)
            {
                return typeToken.getRawType() != type ? null : typeAdapter;
            }

            public String toString()
            {
                return (new StringBuilder()).append("Factory[type=").append(type.getName()).append(",adapter=").append(typeAdapter).append("]").toString();
            }

            final Class val$type;
            final TypeAdapter val$typeAdapter;

            
            {
                type = class1;
                typeAdapter = typeadapter;
                super();
            }
        }
;
    }

    public static TypeAdapterFactory newFactory(final Class unboxed, final Class boxed, final TypeAdapter typeAdapter)
    {
        return new TypeAdapterFactory() {

            public TypeAdapter create(Gson gson, TypeToken typeToken)
            {
                Class rawType = typeToken.getRawType();
                return rawType != unboxed && rawType != boxed ? null : typeAdapter;
            }

            public String toString()
            {
                return (new StringBuilder()).append("Factory[type=").append(boxed.getName()).append("+").append(unboxed.getName()).append(",adapter=").append(typeAdapter).append("]").toString();
            }

            final Class val$unboxed;
            final Class val$boxed;
            final TypeAdapter val$typeAdapter;

            
            {
                unboxed = class1;
                boxed = class2;
                typeAdapter = typeadapter;
                super();
            }
        }
;
    }

    public static TypeAdapterFactory newFactoryForMultipleTypes(final Class base, final Class sub, final TypeAdapter typeAdapter)
    {
        return new TypeAdapterFactory() {

            public TypeAdapter create(Gson gson, TypeToken typeToken)
            {
                Class rawType = typeToken.getRawType();
                return rawType != base && rawType != sub ? null : typeAdapter;
            }

            public String toString()
            {
                return (new StringBuilder()).append("Factory[type=").append(base.getName()).append("+").append(sub.getName()).append(",adapter=").append(typeAdapter).append("]").toString();
            }

            final Class val$base;
            final Class val$sub;
            final TypeAdapter val$typeAdapter;

            
            {
                base = class1;
                sub = class2;
                typeAdapter = typeadapter;
                super();
            }
        }
;
    }

    public static TypeAdapterFactory newTypeHierarchyFactory(final Class clazz, final TypeAdapter typeAdapter)
    {
        return new TypeAdapterFactory() {

            public TypeAdapter create(Gson gson, TypeToken typeToken)
            {
                final Class requestedType = typeToken.getRawType();
                if(!clazz.isAssignableFrom(requestedType))
                    return null;
                else
                    return new TypeAdapter() {

                        public void write(JsonWriter out, Object value)
                            throws IOException
                        {
                            typeAdapter.write(out, value);
                        }

                        public Object read(JsonReader in)
                            throws IOException
                        {
                            Object result = typeAdapter.read(in);
                            if(result != null && !requestedType.isInstance(result))
                                throw new JsonSyntaxException((new StringBuilder()).append("Expected a ").append(requestedType.getName()).append(" but was ").append(result.getClass().getName()).toString());
                            else
                                return result;
                        }

                        final Class val$requestedType;
                        final _cls33 this$0;

                    
                    {
                        this.this$0 = _cls33.this;
                        requestedType = class1;
                        super();
                    }
                    }
;
            }

            public String toString()
            {
                return (new StringBuilder()).append("Factory[typeHierarchy=").append(clazz.getName()).append(",adapter=").append(typeAdapter).append("]").toString();
            }

            final Class val$clazz;
            final TypeAdapter val$typeAdapter;

            
            {
                clazz = class1;
                typeAdapter = typeadapter;
                super();
            }
        }
;
    }

    public static final TypeAdapter CLASS;
    public static final TypeAdapterFactory CLASS_FACTORY;
    public static final TypeAdapter BIT_SET;
    public static final TypeAdapterFactory BIT_SET_FACTORY;
    public static final TypeAdapter BOOLEAN;
    public static final TypeAdapter BOOLEAN_AS_STRING = new TypeAdapter() {

        public Boolean read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            } else
            {
                return Boolean.valueOf(in.nextString());
            }
        }

        public void write(JsonWriter out, Boolean value)
            throws IOException
        {
            out.value(value != null ? value.toString() : "null");
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (Boolean)obj);
        }

    }
;
    public static final TypeAdapterFactory BOOLEAN_FACTORY;
    public static final TypeAdapter BYTE;
    public static final TypeAdapterFactory BYTE_FACTORY;
    public static final TypeAdapter SHORT;
    public static final TypeAdapterFactory SHORT_FACTORY;
    public static final TypeAdapter INTEGER;
    public static final TypeAdapterFactory INTEGER_FACTORY;
    public static final TypeAdapter ATOMIC_INTEGER;
    public static final TypeAdapterFactory ATOMIC_INTEGER_FACTORY;
    public static final TypeAdapter ATOMIC_BOOLEAN;
    public static final TypeAdapterFactory ATOMIC_BOOLEAN_FACTORY;
    public static final TypeAdapter ATOMIC_INTEGER_ARRAY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_ARRAY_FACTORY;
    public static final TypeAdapter LONG = new TypeAdapter() {

        public Number read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            }
            try
            {
                return Long.valueOf(in.nextLong());
            }
            catch(NumberFormatException e)
            {
                throw new JsonSyntaxException(e);
            }
        }

        public void write(JsonWriter out, Number value)
            throws IOException
        {
            out.value(value);
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (Number)obj);
        }

    }
;
    public static final TypeAdapter FLOAT = new TypeAdapter() {

        public Number read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            } else
            {
                return Float.valueOf((float)in.nextDouble());
            }
        }

        public void write(JsonWriter out, Number value)
            throws IOException
        {
            out.value(value);
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (Number)obj);
        }

    }
;
    public static final TypeAdapter DOUBLE = new TypeAdapter() {

        public Number read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            } else
            {
                return Double.valueOf(in.nextDouble());
            }
        }

        public void write(JsonWriter out, Number value)
            throws IOException
        {
            out.value(value);
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (Number)obj);
        }

    }
;
    public static final TypeAdapter CHARACTER;
    public static final TypeAdapterFactory CHARACTER_FACTORY;
    public static final TypeAdapter STRING;
    public static final TypeAdapter BIG_DECIMAL = new TypeAdapter() {

        public BigDecimal read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            }
            try
            {
                return new BigDecimal(in.nextString());
            }
            catch(NumberFormatException e)
            {
                throw new JsonSyntaxException(e);
            }
        }

        public void write(JsonWriter out, BigDecimal value)
            throws IOException
        {
            out.value(value);
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (BigDecimal)obj);
        }

    }
;
    public static final TypeAdapter BIG_INTEGER = new TypeAdapter() {

        public BigInteger read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            }
            try
            {
                return new BigInteger(in.nextString());
            }
            catch(NumberFormatException e)
            {
                throw new JsonSyntaxException(e);
            }
        }

        public void write(JsonWriter out, BigInteger value)
            throws IOException
        {
            out.value(value);
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (BigInteger)obj);
        }

    }
;
    public static final TypeAdapterFactory STRING_FACTORY;
    public static final TypeAdapter STRING_BUILDER;
    public static final TypeAdapterFactory STRING_BUILDER_FACTORY;
    public static final TypeAdapter STRING_BUFFER;
    public static final TypeAdapterFactory STRING_BUFFER_FACTORY;
    public static final TypeAdapter URL;
    public static final TypeAdapterFactory URL_FACTORY;
    public static final TypeAdapter URI;
    public static final TypeAdapterFactory URI_FACTORY;
    public static final TypeAdapter INET_ADDRESS;
    public static final TypeAdapterFactory INET_ADDRESS_FACTORY;
    public static final TypeAdapter UUID;
    public static final TypeAdapterFactory UUID_FACTORY;
    public static final TypeAdapter CURRENCY;
    public static final TypeAdapterFactory CURRENCY_FACTORY;
    public static final TypeAdapter CALENDAR;
    public static final TypeAdapterFactory CALENDAR_FACTORY;
    public static final TypeAdapter LOCALE;
    public static final TypeAdapterFactory LOCALE_FACTORY;
    public static final TypeAdapter JSON_ELEMENT;
    public static final TypeAdapterFactory JSON_ELEMENT_FACTORY;
    public static final TypeAdapterFactory ENUM_FACTORY = new TypeAdapterFactory() {

        public TypeAdapter create(Gson gson, TypeToken typeToken)
        {
            Class rawType = typeToken.getRawType();
            if(!java/lang/Enum.isAssignableFrom(rawType) || rawType == java/lang/Enum)
                return null;
            if(!rawType.isEnum())
                rawType = rawType.getSuperclass();
            return new EnumTypeAdapter(rawType);
        }

    }
;

    static 
    {
        CLASS = (new TypeAdapter() {

            public void write(JsonWriter out, Class value)
                throws IOException
            {
                throw new UnsupportedOperationException((new StringBuilder()).append("Attempted to serialize java.lang.Class: ").append(value.getName()).append(". Forgot to register a type adapter?").toString());
            }

            public Class read(JsonReader in)
                throws IOException
            {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Class)obj);
            }

        }
).nullSafe();
        CLASS_FACTORY = newFactory(java/lang/Class, CLASS);
        BIT_SET = (new TypeAdapter() {

            public BitSet read(JsonReader in)
                throws IOException
            {
                BitSet bitset = new BitSet();
                in.beginArray();
                int i = 0;
                for(JsonToken tokenType = in.peek(); tokenType != JsonToken.END_ARRAY; tokenType = in.peek())
                {
                    static class _cls34
                    {

                        static final int $SwitchMap$com$google$gson$stream$JsonToken[];

                        static 
                        {
                            $SwitchMap$com$google$gson$stream$JsonToken = new int[JsonToken.values().length];
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 1;
                            }
                            catch(NoSuchFieldError nosuchfielderror) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 2;
                            }
                            catch(NoSuchFieldError nosuchfielderror1) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 3;
                            }
                            catch(NoSuchFieldError nosuchfielderror2) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 4;
                            }
                            catch(NoSuchFieldError nosuchfielderror3) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
                            }
                            catch(NoSuchFieldError nosuchfielderror4) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
                            }
                            catch(NoSuchFieldError nosuchfielderror5) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_DOCUMENT.ordinal()] = 7;
                            }
                            catch(NoSuchFieldError nosuchfielderror6) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NAME.ordinal()] = 8;
                            }
                            catch(NoSuchFieldError nosuchfielderror7) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_OBJECT.ordinal()] = 9;
                            }
                            catch(NoSuchFieldError nosuchfielderror8) { }
                            try
                            {
                                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_ARRAY.ordinal()] = 10;
                            }
                            catch(NoSuchFieldError nosuchfielderror9) { }
                        }
                    }

                    boolean set;
                    switch(_cls34..SwitchMap.com.google.gson.stream.JsonToken[tokenType.ordinal()])
                    {
                    case 1: // '\001'
                        set = in.nextInt() != 0;
                        break;

                    case 2: // '\002'
                        set = in.nextBoolean();
                        break;

                    case 3: // '\003'
                        String stringValue = in.nextString();
                        try
                        {
                            set = Integer.parseInt(stringValue) != 0;
                        }
                        catch(NumberFormatException e)
                        {
                            throw new JsonSyntaxException((new StringBuilder()).append("Error: Expecting: bitset number value (1, 0), Found: ").append(stringValue).toString());
                        }
                        break;

                    default:
                        throw new JsonSyntaxException((new StringBuilder()).append("Invalid bitset value type: ").append(tokenType).toString());
                    }
                    if(set)
                        bitset.set(i);
                    i++;
                }

                in.endArray();
                return bitset;
            }

            public void write(JsonWriter out, BitSet src)
                throws IOException
            {
                out.beginArray();
                int i = 0;
                for(int length = src.length(); i < length; i++)
                {
                    int value = src.get(i) ? 1 : 0;
                    out.value(value);
                }

                out.endArray();
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (BitSet)obj);
            }

        }
).nullSafe();
        BIT_SET_FACTORY = newFactory(java/util/BitSet, BIT_SET);
        BOOLEAN = new TypeAdapter() {

            public Boolean read(JsonReader in)
                throws IOException
            {
                JsonToken peek = in.peek();
                if(peek == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                if(peek == JsonToken.STRING)
                    return Boolean.valueOf(Boolean.parseBoolean(in.nextString()));
                else
                    return Boolean.valueOf(in.nextBoolean());
            }

            public void write(JsonWriter out, Boolean value)
                throws IOException
            {
                out.value(value);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Boolean)obj);
            }

        }
;
        BOOLEAN_FACTORY = newFactory(Boolean.TYPE, java/lang/Boolean, BOOLEAN);
        BYTE = new TypeAdapter() {

            public Number read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                try
                {
                    int intValue = in.nextInt();
                    return Byte.valueOf((byte)intValue);
                }
                catch(NumberFormatException e)
                {
                    throw new JsonSyntaxException(e);
                }
            }

            public void write(JsonWriter out, Number value)
                throws IOException
            {
                out.value(value);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Number)obj);
            }

        }
;
        BYTE_FACTORY = newFactory(Byte.TYPE, java/lang/Byte, BYTE);
        SHORT = new TypeAdapter() {

            public Number read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                try
                {
                    return Short.valueOf((short)in.nextInt());
                }
                catch(NumberFormatException e)
                {
                    throw new JsonSyntaxException(e);
                }
            }

            public void write(JsonWriter out, Number value)
                throws IOException
            {
                out.value(value);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Number)obj);
            }

        }
;
        SHORT_FACTORY = newFactory(Short.TYPE, java/lang/Short, SHORT);
        INTEGER = new TypeAdapter() {

            public Number read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                try
                {
                    return Integer.valueOf(in.nextInt());
                }
                catch(NumberFormatException e)
                {
                    throw new JsonSyntaxException(e);
                }
            }

            public void write(JsonWriter out, Number value)
                throws IOException
            {
                out.value(value);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Number)obj);
            }

        }
;
        INTEGER_FACTORY = newFactory(Integer.TYPE, java/lang/Integer, INTEGER);
        ATOMIC_INTEGER = (new TypeAdapter() {

            public AtomicInteger read(JsonReader in)
                throws IOException
            {
                try
                {
                    return new AtomicInteger(in.nextInt());
                }
                catch(NumberFormatException e)
                {
                    throw new JsonSyntaxException(e);
                }
            }

            public void write(JsonWriter out, AtomicInteger value)
                throws IOException
            {
                out.value(value.get());
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (AtomicInteger)obj);
            }

        }
).nullSafe();
        ATOMIC_INTEGER_FACTORY = newFactory(java/util/concurrent/atomic/AtomicInteger, ATOMIC_INTEGER);
        ATOMIC_BOOLEAN = (new TypeAdapter() {

            public AtomicBoolean read(JsonReader in)
                throws IOException
            {
                return new AtomicBoolean(in.nextBoolean());
            }

            public void write(JsonWriter out, AtomicBoolean value)
                throws IOException
            {
                out.value(value.get());
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (AtomicBoolean)obj);
            }

        }
).nullSafe();
        ATOMIC_BOOLEAN_FACTORY = newFactory(java/util/concurrent/atomic/AtomicBoolean, ATOMIC_BOOLEAN);
        ATOMIC_INTEGER_ARRAY = (new TypeAdapter() {

            public AtomicIntegerArray read(JsonReader in)
                throws IOException
            {
                List list = new ArrayList();
                in.beginArray();
                while(in.hasNext()) 
                    try
                    {
                        int integer = in.nextInt();
                        list.add(Integer.valueOf(integer));
                    }
                    catch(NumberFormatException e)
                    {
                        throw new JsonSyntaxException(e);
                    }
                in.endArray();
                int length = list.size();
                AtomicIntegerArray array = new AtomicIntegerArray(length);
                for(int i = 0; i < length; i++)
                    array.set(i, ((Integer)list.get(i)).intValue());

                return array;
            }

            public void write(JsonWriter out, AtomicIntegerArray value)
                throws IOException
            {
                out.beginArray();
                int i = 0;
                for(int length = value.length(); i < length; i++)
                    out.value(value.get(i));

                out.endArray();
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (AtomicIntegerArray)obj);
            }

        }
).nullSafe();
        ATOMIC_INTEGER_ARRAY_FACTORY = newFactory(java/util/concurrent/atomic/AtomicIntegerArray, ATOMIC_INTEGER_ARRAY);
        CHARACTER = new TypeAdapter() {

            public Character read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                String str = in.nextString();
                if(str.length() != 1)
                    throw new JsonSyntaxException((new StringBuilder()).append("Expecting character, got: ").append(str).toString());
                else
                    return Character.valueOf(str.charAt(0));
            }

            public void write(JsonWriter out, Character value)
                throws IOException
            {
                out.value(value != null ? String.valueOf(value) : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Character)obj);
            }

        }
;
        CHARACTER_FACTORY = newFactory(Character.TYPE, java/lang/Character, CHARACTER);
        STRING = new TypeAdapter() {

            public String read(JsonReader in)
                throws IOException
            {
                JsonToken peek = in.peek();
                if(peek == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                if(peek == JsonToken.BOOLEAN)
                    return Boolean.toString(in.nextBoolean());
                else
                    return in.nextString();
            }

            public void write(JsonWriter out, String value)
                throws IOException
            {
                out.value(value);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (String)obj);
            }

        }
;
        STRING_FACTORY = newFactory(java/lang/String, STRING);
        STRING_BUILDER = new TypeAdapter() {

            public StringBuilder read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                } else
                {
                    return new StringBuilder(in.nextString());
                }
            }

            public void write(JsonWriter out, StringBuilder value)
                throws IOException
            {
                out.value(value != null ? value.toString() : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (StringBuilder)obj);
            }

        }
;
        STRING_BUILDER_FACTORY = newFactory(java/lang/StringBuilder, STRING_BUILDER);
        STRING_BUFFER = new TypeAdapter() {

            public StringBuffer read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                } else
                {
                    return new StringBuffer(in.nextString());
                }
            }

            public void write(JsonWriter out, StringBuffer value)
                throws IOException
            {
                out.value(value != null ? value.toString() : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (StringBuffer)obj);
            }

        }
;
        STRING_BUFFER_FACTORY = newFactory(java/lang/StringBuffer, STRING_BUFFER);
        URL = new TypeAdapter() {

            public URL read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                } else
                {
                    String nextString = in.nextString();
                    return "null".equals(nextString) ? null : new URL(nextString);
                }
            }

            public void write(JsonWriter out, URL value)
                throws IOException
            {
                out.value(value != null ? value.toExternalForm() : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (URL)obj);
            }

        }
;
        URL_FACTORY = newFactory(java/net/URL, URL);
        URI = new TypeAdapter() {

            public URI read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                try
                {
                    String nextString = in.nextString();
                    return "null".equals(nextString) ? null : new URI(nextString);
                }
                catch(URISyntaxException e)
                {
                    throw new JsonIOException(e);
                }
            }

            public void write(JsonWriter out, URI value)
                throws IOException
            {
                out.value(value != null ? value.toASCIIString() : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (URI)obj);
            }

        }
;
        URI_FACTORY = newFactory(java/net/URI, URI);
        INET_ADDRESS = new TypeAdapter() {

            public InetAddress read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                } else
                {
                    return InetAddress.getByName(in.nextString());
                }
            }

            public void write(JsonWriter out, InetAddress value)
                throws IOException
            {
                out.value(value != null ? value.getHostAddress() : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (InetAddress)obj);
            }

        }
;
        INET_ADDRESS_FACTORY = newTypeHierarchyFactory(java/net/InetAddress, INET_ADDRESS);
        UUID = new TypeAdapter() {

            public UUID read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                } else
                {
                    return java.util.UUID.fromString(in.nextString());
                }
            }

            public void write(JsonWriter out, UUID value)
                throws IOException
            {
                out.value(value != null ? value.toString() : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (UUID)obj);
            }

        }
;
        UUID_FACTORY = newFactory(java/util/UUID, UUID);
        CURRENCY = (new TypeAdapter() {

            public Currency read(JsonReader in)
                throws IOException
            {
                return Currency.getInstance(in.nextString());
            }

            public void write(JsonWriter out, Currency value)
                throws IOException
            {
                out.value(value.getCurrencyCode());
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Currency)obj);
            }

        }
).nullSafe();
        CURRENCY_FACTORY = newFactory(java/util/Currency, CURRENCY);
        CALENDAR = new TypeAdapter() {

            public Calendar read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                in.beginObject();
                int year = 0;
                int month = 0;
                int dayOfMonth = 0;
                int hourOfDay = 0;
                int minute = 0;
                int second = 0;
                do
                {
                    if(in.peek() == JsonToken.END_OBJECT)
                        break;
                    String name = in.nextName();
                    int value = in.nextInt();
                    if("year".equals(name))
                        year = value;
                    else
                    if("month".equals(name))
                        month = value;
                    else
                    if("dayOfMonth".equals(name))
                        dayOfMonth = value;
                    else
                    if("hourOfDay".equals(name))
                        hourOfDay = value;
                    else
                    if("minute".equals(name))
                        minute = value;
                    else
                    if("second".equals(name))
                        second = value;
                } while(true);
                in.endObject();
                return new GregorianCalendar(year, month, dayOfMonth, hourOfDay, minute, second);
            }

            public void write(JsonWriter out, Calendar value)
                throws IOException
            {
                if(value == null)
                {
                    out.nullValue();
                    return;
                } else
                {
                    out.beginObject();
                    out.name("year");
                    out.value(value.get(1));
                    out.name("month");
                    out.value(value.get(2));
                    out.name("dayOfMonth");
                    out.value(value.get(5));
                    out.name("hourOfDay");
                    out.value(value.get(11));
                    out.name("minute");
                    out.value(value.get(12));
                    out.name("second");
                    out.value(value.get(13));
                    out.endObject();
                    return;
                }
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Calendar)obj);
            }

            private static final String YEAR = "year";
            private static final String MONTH = "month";
            private static final String DAY_OF_MONTH = "dayOfMonth";
            private static final String HOUR_OF_DAY = "hourOfDay";
            private static final String MINUTE = "minute";
            private static final String SECOND = "second";

        }
;
        CALENDAR_FACTORY = newFactoryForMultipleTypes(java/util/Calendar, java/util/GregorianCalendar, CALENDAR);
        LOCALE = new TypeAdapter() {

            public Locale read(JsonReader in)
                throws IOException
            {
                if(in.peek() == JsonToken.NULL)
                {
                    in.nextNull();
                    return null;
                }
                String locale = in.nextString();
                StringTokenizer tokenizer = new StringTokenizer(locale, "_");
                String language = null;
                String country = null;
                String variant = null;
                if(tokenizer.hasMoreElements())
                    language = tokenizer.nextToken();
                if(tokenizer.hasMoreElements())
                    country = tokenizer.nextToken();
                if(tokenizer.hasMoreElements())
                    variant = tokenizer.nextToken();
                if(country == null && variant == null)
                    return new Locale(language);
                if(variant == null)
                    return new Locale(language, country);
                else
                    return new Locale(language, country, variant);
            }

            public void write(JsonWriter out, Locale value)
                throws IOException
            {
                out.value(value != null ? value.toString() : null);
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (Locale)obj);
            }

        }
;
        LOCALE_FACTORY = newFactory(java/util/Locale, LOCALE);
        JSON_ELEMENT = new TypeAdapter() {

            public JsonElement read(JsonReader in)
                throws IOException
            {
                if(in instanceof JsonTreeReader)
                    return ((JsonTreeReader)in).nextJsonElement();
                switch(_cls34..SwitchMap.com.google.gson.stream.JsonToken[in.peek().ordinal()])
                {
                case 3: // '\003'
                    return new JsonPrimitive(in.nextString());

                case 1: // '\001'
                    String number = in.nextString();
                    return new JsonPrimitive(new LazilyParsedNumber(number));

                case 2: // '\002'
                    return new JsonPrimitive(Boolean.valueOf(in.nextBoolean()));

                case 4: // '\004'
                    in.nextNull();
                    return JsonNull.INSTANCE;

                case 5: // '\005'
                    JsonArray array = new JsonArray();
                    in.beginArray();
                    for(; in.hasNext(); array.add(read(in)));
                    in.endArray();
                    return array;

                case 6: // '\006'
                    JsonObject object = new JsonObject();
                    in.beginObject();
                    for(; in.hasNext(); object.add(in.nextName(), read(in)));
                    in.endObject();
                    return object;

                case 7: // '\007'
                case 8: // '\b'
                case 9: // '\t'
                case 10: // '\n'
                default:
                    throw new IllegalArgumentException();
                }
            }

            public void write(JsonWriter out, JsonElement value)
                throws IOException
            {
                if(value == null || value.isJsonNull())
                    out.nullValue();
                else
                if(value.isJsonPrimitive())
                {
                    JsonPrimitive primitive = value.getAsJsonPrimitive();
                    if(primitive.isNumber())
                        out.value(primitive.getAsNumber());
                    else
                    if(primitive.isBoolean())
                        out.value(primitive.getAsBoolean());
                    else
                        out.value(primitive.getAsString());
                } else
                if(value.isJsonArray())
                {
                    out.beginArray();
                    JsonElement e;
                    for(Iterator iterator = value.getAsJsonArray().iterator(); iterator.hasNext(); write(out, e))
                        e = (JsonElement)iterator.next();

                    out.endArray();
                } else
                if(value.isJsonObject())
                {
                    out.beginObject();
                    java.util.Map.Entry e;
                    for(Iterator iterator1 = value.getAsJsonObject().entrySet().iterator(); iterator1.hasNext(); write(out, (JsonElement)e.getValue()))
                    {
                        e = (java.util.Map.Entry)iterator1.next();
                        out.name((String)e.getKey());
                    }

                    out.endObject();
                } else
                {
                    throw new IllegalArgumentException((new StringBuilder()).append("Couldn't write ").append(value.getClass()).toString());
                }
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (JsonElement)obj);
            }

        }
;
        JSON_ELEMENT_FACTORY = newTypeHierarchyFactory(com/google/gson/JsonElement, JSON_ELEMENT);
    }
}
