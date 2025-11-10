// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Gson.java

package com.google.gson;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.GsonBuildConfig;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.SqlTypesSupport;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.*;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

// Referenced classes of package com.google.gson:
//            GsonBuilder, TypeAdapter, TypeAdapterFactory, JsonIOException, 
//            JsonSyntaxException, FieldNamingStrategy, LongSerializationPolicy, ToNumberStrategy, 
//            JsonElement, FieldNamingPolicy, ToNumberPolicy, JsonNull

public final class Gson
{
    static class FutureTypeAdapter extends TypeAdapter
    {

        public void setDelegate(TypeAdapter typeAdapter)
        {
            if(_flddelegate != null)
            {
                throw new AssertionError();
            } else
            {
                _flddelegate = typeAdapter;
                return;
            }
        }

        public Object read(JsonReader in)
            throws IOException
        {
            if(_flddelegate == null)
                throw new IllegalStateException();
            else
                return _flddelegate.read(in);
        }

        public void write(JsonWriter out, Object value)
            throws IOException
        {
            if(_flddelegate == null)
            {
                throw new IllegalStateException();
            } else
            {
                _flddelegate.write(out, value);
                return;
            }
        }

        private TypeAdapter _flddelegate;

        FutureTypeAdapter()
        {
        }
    }


    public Gson()
    {
        this(Excluder.DEFAULT, ((FieldNamingStrategy) (FieldNamingPolicy.IDENTITY)), Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), ((ToNumberStrategy) (ToNumberPolicy.DOUBLE)), ((ToNumberStrategy) (ToNumberPolicy.LAZILY_PARSED_NUMBER)));
    }

    Gson(Excluder excluder, FieldNamingStrategy fieldNamingStrategy, Map instanceCreators, boolean serializeNulls, boolean complexMapKeySerialization, boolean generateNonExecutableGson, boolean htmlSafe, 
            boolean prettyPrinting, boolean lenient, boolean serializeSpecialFloatingPointValues, LongSerializationPolicy longSerializationPolicy, String datePattern, int dateStyle, int timeStyle, 
            List builderFactories, List builderHierarchyFactories, List factoriesToBeAdded, ToNumberStrategy objectToNumberStrategy, ToNumberStrategy numberToNumberStrategy)
    {
        calls = new ThreadLocal();
        typeTokenCache = new ConcurrentHashMap();
        this.excluder = excluder;
        this.fieldNamingStrategy = fieldNamingStrategy;
        this.instanceCreators = instanceCreators;
        constructorConstructor = new ConstructorConstructor(instanceCreators);
        this.serializeNulls = serializeNulls;
        this.complexMapKeySerialization = complexMapKeySerialization;
        generateNonExecutableJson = generateNonExecutableGson;
        this.htmlSafe = htmlSafe;
        this.prettyPrinting = prettyPrinting;
        this.lenient = lenient;
        this.serializeSpecialFloatingPointValues = serializeSpecialFloatingPointValues;
        this.longSerializationPolicy = longSerializationPolicy;
        this.datePattern = datePattern;
        this.dateStyle = dateStyle;
        this.timeStyle = timeStyle;
        this.builderFactories = builderFactories;
        this.builderHierarchyFactories = builderHierarchyFactories;
        this.objectToNumberStrategy = objectToNumberStrategy;
        this.numberToNumberStrategy = numberToNumberStrategy;
        List factories = new ArrayList();
        factories.add(TypeAdapters.JSON_ELEMENT_FACTORY);
        factories.add(ObjectTypeAdapter.getFactory(objectToNumberStrategy));
        factories.add(excluder);
        factories.addAll(factoriesToBeAdded);
        factories.add(TypeAdapters.STRING_FACTORY);
        factories.add(TypeAdapters.INTEGER_FACTORY);
        factories.add(TypeAdapters.BOOLEAN_FACTORY);
        factories.add(TypeAdapters.BYTE_FACTORY);
        factories.add(TypeAdapters.SHORT_FACTORY);
        TypeAdapter longAdapter = longAdapter(longSerializationPolicy);
        factories.add(TypeAdapters.newFactory(Long.TYPE, java/lang/Long, longAdapter));
        factories.add(TypeAdapters.newFactory(Double.TYPE, java/lang/Double, doubleAdapter(serializeSpecialFloatingPointValues)));
        factories.add(TypeAdapters.newFactory(Float.TYPE, java/lang/Float, floatAdapter(serializeSpecialFloatingPointValues)));
        factories.add(NumberTypeAdapter.getFactory(numberToNumberStrategy));
        factories.add(TypeAdapters.ATOMIC_INTEGER_FACTORY);
        factories.add(TypeAdapters.ATOMIC_BOOLEAN_FACTORY);
        factories.add(TypeAdapters.newFactory(java/util/concurrent/atomic/AtomicLong, atomicLongAdapter(longAdapter)));
        factories.add(TypeAdapters.newFactory(java/util/concurrent/atomic/AtomicLongArray, atomicLongArrayAdapter(longAdapter)));
        factories.add(TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY);
        factories.add(TypeAdapters.CHARACTER_FACTORY);
        factories.add(TypeAdapters.STRING_BUILDER_FACTORY);
        factories.add(TypeAdapters.STRING_BUFFER_FACTORY);
        factories.add(TypeAdapters.newFactory(java/math/BigDecimal, TypeAdapters.BIG_DECIMAL));
        factories.add(TypeAdapters.newFactory(java/math/BigInteger, TypeAdapters.BIG_INTEGER));
        factories.add(TypeAdapters.URL_FACTORY);
        factories.add(TypeAdapters.URI_FACTORY);
        factories.add(TypeAdapters.UUID_FACTORY);
        factories.add(TypeAdapters.CURRENCY_FACTORY);
        factories.add(TypeAdapters.LOCALE_FACTORY);
        factories.add(TypeAdapters.INET_ADDRESS_FACTORY);
        factories.add(TypeAdapters.BIT_SET_FACTORY);
        factories.add(DateTypeAdapter.FACTORY);
        factories.add(TypeAdapters.CALENDAR_FACTORY);
        if(SqlTypesSupport.SUPPORTS_SQL_TYPES)
        {
            factories.add(SqlTypesSupport.TIME_FACTORY);
            factories.add(SqlTypesSupport.DATE_FACTORY);
            factories.add(SqlTypesSupport.TIMESTAMP_FACTORY);
        }
        factories.add(ArrayTypeAdapter.FACTORY);
        factories.add(TypeAdapters.CLASS_FACTORY);
        factories.add(new CollectionTypeAdapterFactory(constructorConstructor));
        factories.add(new MapTypeAdapterFactory(constructorConstructor, complexMapKeySerialization));
        jsonAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(constructorConstructor);
        factories.add(jsonAdapterFactory);
        factories.add(TypeAdapters.ENUM_FACTORY);
        factories.add(new ReflectiveTypeAdapterFactory(constructorConstructor, fieldNamingStrategy, excluder, jsonAdapterFactory));
        this.factories = Collections.unmodifiableList(factories);
    }

    public GsonBuilder newBuilder()
    {
        return new GsonBuilder(this);
    }

    /**
     * @deprecated Method excluder is deprecated
     */

    public Excluder excluder()
    {
        return excluder;
    }

    public FieldNamingStrategy fieldNamingStrategy()
    {
        return fieldNamingStrategy;
    }

    public boolean serializeNulls()
    {
        return serializeNulls;
    }

    public boolean htmlSafe()
    {
        return htmlSafe;
    }

    private TypeAdapter doubleAdapter(boolean serializeSpecialFloatingPointValues)
    {
        if(serializeSpecialFloatingPointValues)
            return TypeAdapters.DOUBLE;
        else
            return new TypeAdapter() {

                public Double read(JsonReader in)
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
                    if(value == null)
                    {
                        out.nullValue();
                        return;
                    } else
                    {
                        double doubleValue = value.doubleValue();
                        Gson.checkValidFloatingPoint(doubleValue);
                        out.value(value);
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
                    write(jsonwriter, (Number)obj);
                }

                final Gson this$0;

            
            {
                this.this$0 = Gson.this;
                super();
            }
            }
;
    }

    private TypeAdapter floatAdapter(boolean serializeSpecialFloatingPointValues)
    {
        if(serializeSpecialFloatingPointValues)
            return TypeAdapters.FLOAT;
        else
            return new TypeAdapter() {

                public Float read(JsonReader in)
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
                    if(value == null)
                    {
                        out.nullValue();
                        return;
                    } else
                    {
                        float floatValue = value.floatValue();
                        Gson.checkValidFloatingPoint(floatValue);
                        out.value(value);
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
                    write(jsonwriter, (Number)obj);
                }

                final Gson this$0;

            
            {
                this.this$0 = Gson.this;
                super();
            }
            }
;
    }

    static void checkValidFloatingPoint(double value)
    {
        if(Double.isNaN(value) || Double.isInfinite(value))
            throw new IllegalArgumentException((new StringBuilder()).append(value).append(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.").toString());
        else
            return;
    }

    private static TypeAdapter longAdapter(LongSerializationPolicy longSerializationPolicy)
    {
        if(longSerializationPolicy == LongSerializationPolicy.DEFAULT)
            return TypeAdapters.LONG;
        else
            return new TypeAdapter() {

                public Number read(JsonReader in)
                    throws IOException
                {
                    if(in.peek() == JsonToken.NULL)
                    {
                        in.nextNull();
                        return null;
                    } else
                    {
                        return Long.valueOf(in.nextLong());
                    }
                }

                public void write(JsonWriter out, Number value)
                    throws IOException
                {
                    if(value == null)
                    {
                        out.nullValue();
                        return;
                    } else
                    {
                        out.value(value.toString());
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
                    write(jsonwriter, (Number)obj);
                }

            }
;
    }

    private static TypeAdapter atomicLongAdapter(final TypeAdapter longAdapter)
    {
        return (new TypeAdapter() {

            public void write(JsonWriter out, AtomicLong value)
                throws IOException
            {
                longAdapter.write(out, Long.valueOf(value.get()));
            }

            public AtomicLong read(JsonReader in)
                throws IOException
            {
                Number value = (Number)longAdapter.read(in);
                return new AtomicLong(value.longValue());
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (AtomicLong)obj);
            }

            final TypeAdapter val$longAdapter;

            
            {
                longAdapter = typeadapter;
                super();
            }
        }
).nullSafe();
    }

    private static TypeAdapter atomicLongArrayAdapter(final TypeAdapter longAdapter)
    {
        return (new TypeAdapter() {

            public void write(JsonWriter out, AtomicLongArray value)
                throws IOException
            {
                out.beginArray();
                int i = 0;
                for(int length = value.length(); i < length; i++)
                    longAdapter.write(out, Long.valueOf(value.get(i)));

                out.endArray();
            }

            public AtomicLongArray read(JsonReader in)
                throws IOException
            {
                List list = new ArrayList();
                in.beginArray();
                long value;
                for(; in.hasNext(); list.add(Long.valueOf(value)))
                    value = ((Number)longAdapter.read(in)).longValue();

                in.endArray();
                int length = list.size();
                AtomicLongArray array = new AtomicLongArray(length);
                for(int i = 0; i < length; i++)
                    array.set(i, ((Long)list.get(i)).longValue());

                return array;
            }

            public volatile Object read(JsonReader jsonreader)
                throws IOException
            {
                return read(jsonreader);
            }

            public volatile void write(JsonWriter jsonwriter, Object obj)
                throws IOException
            {
                write(jsonwriter, (AtomicLongArray)obj);
            }

            final TypeAdapter val$longAdapter;

            
            {
                longAdapter = typeadapter;
                super();
            }
        }
).nullSafe();
    }

    public TypeAdapter getAdapter(TypeToken type)
    {
        Map threadCalls;
        boolean requiresThreadLocalCleanup;
        TypeAdapter cached = (TypeAdapter)typeTokenCache.get(type != null ? ((Object) (type)) : ((Object) (NULL_KEY_SURROGATE)));
        if(cached != null)
            return cached;
        threadCalls = (Map)calls.get();
        requiresThreadLocalCleanup = false;
        if(threadCalls == null)
        {
            threadCalls = new HashMap();
            calls.set(threadCalls);
            requiresThreadLocalCleanup = true;
        }
        FutureTypeAdapter ongoingCall = (FutureTypeAdapter)threadCalls.get(type);
        if(ongoingCall != null)
            return ongoingCall;
        TypeAdapter typeadapter;
        FutureTypeAdapter call = new FutureTypeAdapter();
        threadCalls.put(type, call);
        Iterator iterator = factories.iterator();
        TypeAdapter candidate;
        do
        {
            if(!iterator.hasNext())
                break MISSING_BLOCK_LABEL_205;
            TypeAdapterFactory factory = (TypeAdapterFactory)iterator.next();
            candidate = factory.create(this, type);
        } while(candidate == null);
        call.setDelegate(candidate);
        typeTokenCache.put(type, candidate);
        typeadapter = candidate;
        threadCalls.remove(type);
        if(requiresThreadLocalCleanup)
            calls.remove();
        return typeadapter;
        throw new IllegalArgumentException((new StringBuilder()).append("GSON (2.8.9) cannot handle ").append(type).toString());
        Exception exception;
        exception;
        threadCalls.remove(type);
        if(requiresThreadLocalCleanup)
            calls.remove();
        throw exception;
    }

    public TypeAdapter getDelegateAdapter(TypeAdapterFactory skipPast, TypeToken type)
    {
        if(!factories.contains(skipPast))
            skipPast = jsonAdapterFactory;
        boolean skipPastFound = false;
        for(Iterator iterator = factories.iterator(); iterator.hasNext();)
        {
            TypeAdapterFactory factory = (TypeAdapterFactory)iterator.next();
            if(!skipPastFound)
            {
                if(factory == skipPast)
                    skipPastFound = true;
            } else
            {
                TypeAdapter candidate = factory.create(this, type);
                if(candidate != null)
                    return candidate;
            }
        }

        throw new IllegalArgumentException((new StringBuilder()).append("GSON cannot serialize ").append(type).toString());
    }

    public TypeAdapter getAdapter(Class type)
    {
        return getAdapter(TypeToken.get(type));
    }

    public JsonElement toJsonTree(Object src)
    {
        if(src == null)
            return JsonNull.INSTANCE;
        else
            return toJsonTree(src, ((Type) (src.getClass())));
    }

    public JsonElement toJsonTree(Object src, Type typeOfSrc)
    {
        JsonTreeWriter writer = new JsonTreeWriter();
        toJson(src, typeOfSrc, writer);
        return writer.get();
    }

    public String toJson(Object src)
    {
        if(src == null)
            return toJson(((JsonElement) (JsonNull.INSTANCE)));
        else
            return toJson(src, ((Type) (src.getClass())));
    }

    public String toJson(Object src, Type typeOfSrc)
    {
        StringWriter writer = new StringWriter();
        toJson(src, typeOfSrc, ((Appendable) (writer)));
        return writer.toString();
    }

    public void toJson(Object src, Appendable writer)
        throws JsonIOException
    {
        if(src != null)
            toJson(src, ((Type) (src.getClass())), writer);
        else
            toJson(((JsonElement) (JsonNull.INSTANCE)), writer);
    }

    public void toJson(Object src, Type typeOfSrc, Appendable writer)
        throws JsonIOException
    {
        try
        {
            JsonWriter jsonWriter = newJsonWriter(Streams.writerForAppendable(writer));
            toJson(src, typeOfSrc, jsonWriter);
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
    }

    public void toJson(Object src, Type typeOfSrc, JsonWriter writer)
        throws JsonIOException
    {
        TypeAdapter adapter;
        boolean oldLenient;
        boolean oldHtmlSafe;
        boolean oldSerializeNulls;
        adapter = getAdapter(TypeToken.get(typeOfSrc));
        oldLenient = writer.isLenient();
        writer.setLenient(true);
        oldHtmlSafe = writer.isHtmlSafe();
        writer.setHtmlSafe(htmlSafe);
        oldSerializeNulls = writer.getSerializeNulls();
        writer.setSerializeNulls(serializeNulls);
        try
        {
            adapter.write(writer, src);
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
        catch(AssertionError e)
        {
            AssertionError error = new AssertionError((new StringBuilder()).append("AssertionError (GSON 2.8.9): ").append(e.getMessage()).toString());
            error.initCause(e);
            throw error;
        }
        writer.setLenient(oldLenient);
        writer.setHtmlSafe(oldHtmlSafe);
        writer.setSerializeNulls(oldSerializeNulls);
        break MISSING_BLOCK_LABEL_157;
        Exception exception;
        exception;
        writer.setLenient(oldLenient);
        writer.setHtmlSafe(oldHtmlSafe);
        writer.setSerializeNulls(oldSerializeNulls);
        throw exception;
    }

    public String toJson(JsonElement jsonElement)
    {
        StringWriter writer = new StringWriter();
        toJson(jsonElement, ((Appendable) (writer)));
        return writer.toString();
    }

    public void toJson(JsonElement jsonElement, Appendable writer)
        throws JsonIOException
    {
        try
        {
            JsonWriter jsonWriter = newJsonWriter(Streams.writerForAppendable(writer));
            toJson(jsonElement, jsonWriter);
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
    }

    public JsonWriter newJsonWriter(Writer writer)
        throws IOException
    {
        if(generateNonExecutableJson)
            writer.write(")]}'\n");
        JsonWriter jsonWriter = new JsonWriter(writer);
        if(prettyPrinting)
            jsonWriter.setIndent("  ");
        jsonWriter.setSerializeNulls(serializeNulls);
        return jsonWriter;
    }

    public JsonReader newJsonReader(Reader reader)
    {
        JsonReader jsonReader = new JsonReader(reader);
        jsonReader.setLenient(lenient);
        return jsonReader;
    }

    public void toJson(JsonElement jsonElement, JsonWriter writer)
        throws JsonIOException
    {
        boolean oldLenient;
        boolean oldHtmlSafe;
        boolean oldSerializeNulls;
        oldLenient = writer.isLenient();
        writer.setLenient(true);
        oldHtmlSafe = writer.isHtmlSafe();
        writer.setHtmlSafe(htmlSafe);
        oldSerializeNulls = writer.getSerializeNulls();
        writer.setSerializeNulls(serializeNulls);
        try
        {
            Streams.write(jsonElement, writer);
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
        catch(AssertionError e)
        {
            AssertionError error = new AssertionError((new StringBuilder()).append("AssertionError (GSON 2.8.9): ").append(e.getMessage()).toString());
            error.initCause(e);
            throw error;
        }
        writer.setLenient(oldLenient);
        writer.setHtmlSafe(oldHtmlSafe);
        writer.setSerializeNulls(oldSerializeNulls);
        break MISSING_BLOCK_LABEL_142;
        Exception exception;
        exception;
        writer.setLenient(oldLenient);
        writer.setHtmlSafe(oldHtmlSafe);
        writer.setSerializeNulls(oldSerializeNulls);
        throw exception;
    }

    public Object fromJson(String json, Class classOfT)
        throws JsonSyntaxException
    {
        Object object = fromJson(json, ((Type) (classOfT)));
        return Primitives.wrap(classOfT).cast(object);
    }

    public Object fromJson(String json, Type typeOfT)
        throws JsonSyntaxException
    {
        if(json == null)
        {
            return null;
        } else
        {
            StringReader reader = new StringReader(json);
            Object target = fromJson(((Reader) (reader)), typeOfT);
            return target;
        }
    }

    public Object fromJson(Reader json, Class classOfT)
        throws JsonSyntaxException, JsonIOException
    {
        JsonReader jsonReader = newJsonReader(json);
        Object object = fromJson(jsonReader, ((Type) (classOfT)));
        assertFullConsumption(object, jsonReader);
        return Primitives.wrap(classOfT).cast(object);
    }

    public Object fromJson(Reader json, Type typeOfT)
        throws JsonIOException, JsonSyntaxException
    {
        JsonReader jsonReader = newJsonReader(json);
        Object object = fromJson(jsonReader, typeOfT);
        assertFullConsumption(object, jsonReader);
        return object;
    }

    private static void assertFullConsumption(Object obj, JsonReader reader)
    {
        try
        {
            if(obj != null && reader.peek() != JsonToken.END_DOCUMENT)
                throw new JsonIOException("JSON document was not fully consumed.");
        }
        catch(MalformedJsonException e)
        {
            throw new JsonSyntaxException(e);
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
    }

    public Object fromJson(JsonReader reader, Type typeOfT)
        throws JsonIOException, JsonSyntaxException
    {
        boolean isEmpty;
        boolean oldLenient;
        isEmpty = true;
        oldLenient = reader.isLenient();
        reader.setLenient(true);
        Object obj1;
        reader.peek();
        isEmpty = false;
        TypeToken typeToken = TypeToken.get(typeOfT);
        TypeAdapter typeAdapter = getAdapter(typeToken);
        Object object = typeAdapter.read(reader);
        obj1 = object;
        reader.setLenient(oldLenient);
        return obj1;
        EOFException e;
        e;
        Object obj;
        if(!isEmpty)
            break MISSING_BLOCK_LABEL_73;
        obj = null;
        reader.setLenient(oldLenient);
        return obj;
        throw new JsonSyntaxException(e);
        e;
        throw new JsonSyntaxException(e);
        e;
        throw new JsonSyntaxException(e);
        e;
        AssertionError error = new AssertionError((new StringBuilder()).append("AssertionError (GSON 2.8.9): ").append(e.getMessage()).toString());
        error.initCause(e);
        throw error;
        Exception exception;
        exception;
        reader.setLenient(oldLenient);
        throw exception;
    }

    public Object fromJson(JsonElement json, Class classOfT)
        throws JsonSyntaxException
    {
        Object object = fromJson(json, ((Type) (classOfT)));
        return Primitives.wrap(classOfT).cast(object);
    }

    public Object fromJson(JsonElement json, Type typeOfT)
        throws JsonSyntaxException
    {
        if(json == null)
            return null;
        else
            return fromJson(((JsonReader) (new JsonTreeReader(json))), typeOfT);
    }

    public String toString()
    {
        return (new StringBuilder("{serializeNulls:")).append(serializeNulls).append(",factories:").append(factories).append(",instanceCreators:").append(constructorConstructor).append("}").toString();
    }

    static final boolean DEFAULT_JSON_NON_EXECUTABLE = false;
    static final boolean DEFAULT_LENIENT = false;
    static final boolean DEFAULT_PRETTY_PRINT = false;
    static final boolean DEFAULT_ESCAPE_HTML = true;
    static final boolean DEFAULT_SERIALIZE_NULLS = false;
    static final boolean DEFAULT_COMPLEX_MAP_KEYS = false;
    static final boolean DEFAULT_SPECIALIZE_FLOAT_VALUES = false;
    private static final TypeToken NULL_KEY_SURROGATE = TypeToken.get(java/lang/Object);
    private static final String JSON_NON_EXECUTABLE_PREFIX = ")]}'\n";
    private final ThreadLocal calls;
    private final Map typeTokenCache;
    private final ConstructorConstructor constructorConstructor;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    final List factories;
    final Excluder excluder;
    final FieldNamingStrategy fieldNamingStrategy;
    final Map instanceCreators;
    final boolean serializeNulls;
    final boolean complexMapKeySerialization;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final boolean prettyPrinting;
    final boolean lenient;
    final boolean serializeSpecialFloatingPointValues;
    final String datePattern;
    final int dateStyle;
    final int timeStyle;
    final LongSerializationPolicy longSerializationPolicy;
    final List builderFactories;
    final List builderHierarchyFactories;
    final ToNumberStrategy objectToNumberStrategy;
    final ToNumberStrategy numberToNumberStrategy;

}
