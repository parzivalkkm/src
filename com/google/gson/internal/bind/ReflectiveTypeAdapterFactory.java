// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectiveTypeAdapterFactory.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.*;
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.*;

// Referenced classes of package com.google.gson.internal.bind:
//            JsonAdapterAnnotationTypeAdapterFactory, TypeAdapterRuntimeTypeWrapper

public final class ReflectiveTypeAdapterFactory
    implements TypeAdapterFactory
{
    public static final class Adapter extends TypeAdapter
    {

        public Object read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            }
            Object instance = constructor.construct();
            try
            {
                in.beginObject();
                while(in.hasNext()) 
                {
                    String name = in.nextName();
                    BoundField field = (BoundField)boundFields.get(name);
                    if(field == null || !field.deserialized)
                        in.skipValue();
                    else
                        field.read(in, instance);
                }
            }
            catch(IllegalStateException e)
            {
                throw new JsonSyntaxException(e);
            }
            catch(IllegalAccessException e)
            {
                throw new AssertionError(e);
            }
            in.endObject();
            return instance;
        }

        public void write(JsonWriter out, Object value)
            throws IOException
        {
            if(value == null)
            {
                out.nullValue();
                return;
            }
            out.beginObject();
            try
            {
                Iterator iterator = boundFields.values().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    BoundField boundField = (BoundField)iterator.next();
                    if(boundField.writeField(value))
                    {
                        out.name(boundField.name);
                        boundField.write(out, value);
                    }
                } while(true);
            }
            catch(IllegalAccessException e)
            {
                throw new AssertionError(e);
            }
            out.endObject();
        }

        private final ObjectConstructor constructor;
        private final Map boundFields;

        Adapter(ObjectConstructor constructor, Map boundFields)
        {
            this.constructor = constructor;
            this.boundFields = boundFields;
        }
    }

    static abstract class BoundField
    {

        abstract boolean writeField(Object obj)
            throws IOException, IllegalAccessException;

        abstract void write(JsonWriter jsonwriter, Object obj)
            throws IOException, IllegalAccessException;

        abstract void read(JsonReader jsonreader, Object obj)
            throws IOException, IllegalAccessException;

        final String name;
        final boolean serialized;
        final boolean deserialized;

        protected BoundField(String name, boolean serialized, boolean deserialized)
        {
            this.name = name;
            this.serialized = serialized;
            this.deserialized = deserialized;
        }
    }


    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingPolicy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory)
    {
        this.constructorConstructor = constructorConstructor;
        this.fieldNamingPolicy = fieldNamingPolicy;
        this.excluder = excluder;
        this.jsonAdapterFactory = jsonAdapterFactory;
    }

    public boolean excludeField(Field f, boolean serialize)
    {
        return excludeField(f, serialize, excluder);
    }

    static boolean excludeField(Field f, boolean serialize, Excluder excluder)
    {
        return !excluder.excludeClass(f.getType(), serialize) && !excluder.excludeField(f, serialize);
    }

    private List getFieldNames(Field f)
    {
        SerializedName annotation = (SerializedName)f.getAnnotation(com/google/gson/annotations/SerializedName);
        if(annotation == null)
        {
            String name = fieldNamingPolicy.translateName(f);
            return Collections.singletonList(name);
        }
        String serializedName = annotation.value();
        String alternates[] = annotation.alternate();
        if(alternates.length == 0)
            return Collections.singletonList(serializedName);
        List fieldNames = new ArrayList(alternates.length + 1);
        fieldNames.add(serializedName);
        String as[] = alternates;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String alternate = as[j];
            fieldNames.add(alternate);
        }

        return fieldNames;
    }

    public TypeAdapter create(Gson gson, TypeToken type)
    {
        Class raw = type.getRawType();
        if(!java/lang/Object.isAssignableFrom(raw))
        {
            return null;
        } else
        {
            ObjectConstructor constructor = constructorConstructor.get(type);
            return new Adapter(constructor, getBoundFields(gson, type, raw));
        }
    }

    private BoundField createBoundField(Gson context, final Field field, final String name, TypeToken fieldType, final boolean serialize, final boolean deserialize)
    {
        boolean isPrimitive = Primitives.isPrimitive(fieldType.getRawType());
        JsonAdapter annotation = (JsonAdapter)field.getAnnotation(com/google/gson/annotations/JsonAdapter);
        TypeAdapter mapped = null;
        if(annotation != null)
            mapped = jsonAdapterFactory.getTypeAdapter(constructorConstructor, context, fieldType, annotation);
        final boolean jsonAdapterPresent = mapped != null;
        if(mapped == null)
            mapped = context.getAdapter(fieldType);
        final TypeAdapter typeAdapter = mapped;
        return new BoundField(context, fieldType, isPrimitive) {

            void write(JsonWriter writer, Object value)
                throws IOException, IllegalAccessException
            {
                Object fieldValue = field.get(value);
                TypeAdapter t = ((TypeAdapter) (jsonAdapterPresent ? typeAdapter : ((TypeAdapter) (new TypeAdapterRuntimeTypeWrapper(context, typeAdapter, fieldType.getType())))));
                t.write(writer, fieldValue);
            }

            void read(JsonReader reader, Object value)
                throws IOException, IllegalAccessException
            {
                Object fieldValue = typeAdapter.read(reader);
                if(fieldValue != null || !isPrimitive)
                    field.set(value, fieldValue);
            }

            public boolean writeField(Object value)
                throws IOException, IllegalAccessException
            {
                if(!serialized)
                {
                    return false;
                } else
                {
                    Object fieldValue = field.get(value);
                    return fieldValue != value;
                }
            }

            final Field val$field;
            final boolean val$jsonAdapterPresent;
            final TypeAdapter val$typeAdapter;
            final Gson val$context;
            final TypeToken val$fieldType;
            final boolean val$isPrimitive;
            final ReflectiveTypeAdapterFactory this$0;

            
            {
                this.this$0 = ReflectiveTypeAdapterFactory.this;
                field = field1;
                jsonAdapterPresent = flag;
                typeAdapter = typeadapter;
                context = gson;
                fieldType = typetoken;
                isPrimitive = flag1;
                super(name, serialized, deserialized);
            }
        }
;
    }

    private Map getBoundFields(Gson context, TypeToken type, Class raw)
    {
        Map result = new LinkedHashMap();
        if(raw.isInterface())
            return result;
        Type declaredType = type.getType();
        for(; raw != java/lang/Object; raw = type.getRawType())
        {
            Field fields[] = raw.getDeclaredFields();
            Field afield[] = fields;
            int j = afield.length;
            for(int k = 0; k < j; k++)
            {
                Field field = afield[k];
                boolean serialize = excludeField(field, true);
                boolean deserialize = excludeField(field, false);
                if(!serialize && !deserialize)
                    continue;
                accessor.makeAccessible(field);
                Type fieldType = com.google.gson.internal..Gson.Types.resolve(type.getType(), raw, field.getGenericType());
                List fieldNames = getFieldNames(field);
                BoundField previous = null;
                int i = 0;
                for(int size = fieldNames.size(); i < size; i++)
                {
                    String name = (String)fieldNames.get(i);
                    if(i != 0)
                        serialize = false;
                    BoundField boundField = createBoundField(context, field, name, TypeToken.get(fieldType), serialize, deserialize);
                    BoundField replaced = (BoundField)result.put(name, boundField);
                    if(previous == null)
                        previous = replaced;
                }

                if(previous != null)
                    throw new IllegalArgumentException((new StringBuilder()).append(declaredType).append(" declares multiple JSON fields named ").append(previous.name).toString());
            }

            type = TypeToken.get(com.google.gson.internal..Gson.Types.resolve(type.getType(), raw, raw.getGenericSuperclass()));
        }

        return result;
    }

    private final ConstructorConstructor constructorConstructor;
    private final FieldNamingStrategy fieldNamingPolicy;
    private final Excluder excluder;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    private final ReflectionAccessor accessor = ReflectionAccessor.getInstance();
}
