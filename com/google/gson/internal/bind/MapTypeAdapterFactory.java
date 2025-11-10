// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapTypeAdapterFactory.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.internal.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.*;

// Referenced classes of package com.google.gson.internal.bind:
//            TypeAdapters, TypeAdapterRuntimeTypeWrapper

public final class MapTypeAdapterFactory
    implements TypeAdapterFactory
{
    private final class Adapter extends TypeAdapter
    {

        public Map read(JsonReader in)
            throws IOException
        {
            JsonToken peek = in.peek();
            if(peek == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            }
            Map map = (Map)constructor.construct();
            if(peek == JsonToken.BEGIN_ARRAY)
            {
                in.beginArray();
                for(; in.hasNext(); in.endArray())
                {
                    in.beginArray();
                    Object key = keyTypeAdapter.read(in);
                    Object value = valueTypeAdapter.read(in);
                    Object replaced = map.put(key, value);
                    if(replaced != null)
                        throw new JsonSyntaxException((new StringBuilder()).append("duplicate key: ").append(key).toString());
                }

                in.endArray();
            } else
            {
                in.beginObject();
                while(in.hasNext()) 
                {
                    JsonReaderInternalAccess.INSTANCE.promoteNameToValue(in);
                    Object key = keyTypeAdapter.read(in);
                    Object value = valueTypeAdapter.read(in);
                    Object replaced = map.put(key, value);
                    if(replaced != null)
                        throw new JsonSyntaxException((new StringBuilder()).append("duplicate key: ").append(key).toString());
                }
                in.endObject();
            }
            return map;
        }

        public void write(JsonWriter out, Map map)
            throws IOException
        {
            if(map == null)
            {
                out.nullValue();
                return;
            }
            if(!complexMapKeySerialization)
            {
                out.beginObject();
                java.util.Map.Entry entry;
                for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); valueTypeAdapter.write(out, entry.getValue()))
                {
                    entry = (java.util.Map.Entry)iterator.next();
                    out.name(String.valueOf(entry.getKey()));
                }

                out.endObject();
                return;
            }
            boolean hasComplexKeys = false;
            List keys = new ArrayList(map.size());
            List values = new ArrayList(map.size());
            for(Iterator iterator1 = map.entrySet().iterator(); iterator1.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                JsonElement keyElement = keyTypeAdapter.toJsonTree(entry.getKey());
                keys.add(keyElement);
                values.add(entry.getValue());
                hasComplexKeys |= keyElement.isJsonArray() || keyElement.isJsonObject();
            }

            if(hasComplexKeys)
            {
                out.beginArray();
                int i = 0;
                for(int size = keys.size(); i < size; i++)
                {
                    out.beginArray();
                    Streams.write((JsonElement)keys.get(i), out);
                    valueTypeAdapter.write(out, values.get(i));
                    out.endArray();
                }

                out.endArray();
            } else
            {
                out.beginObject();
                int i = 0;
                for(int size = keys.size(); i < size; i++)
                {
                    JsonElement keyElement = (JsonElement)keys.get(i);
                    out.name(keyToString(keyElement));
                    valueTypeAdapter.write(out, values.get(i));
                }

                out.endObject();
            }
        }

        private String keyToString(JsonElement keyElement)
        {
            if(keyElement.isJsonPrimitive())
            {
                JsonPrimitive primitive = keyElement.getAsJsonPrimitive();
                if(primitive.isNumber())
                    return String.valueOf(primitive.getAsNumber());
                if(primitive.isBoolean())
                    return Boolean.toString(primitive.getAsBoolean());
                if(primitive.isString())
                    return primitive.getAsString();
                else
                    throw new AssertionError();
            }
            if(keyElement.isJsonNull())
                return "null";
            else
                throw new AssertionError();
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (Map)obj);
        }

        private final TypeAdapter keyTypeAdapter;
        private final TypeAdapter valueTypeAdapter;
        private final ObjectConstructor constructor;
        final MapTypeAdapterFactory this$0;

        public Adapter(Gson context, Type keyType, TypeAdapter keyTypeAdapter, Type valueType, TypeAdapter valueTypeAdapter, ObjectConstructor constructor)
        {
            this$0 = MapTypeAdapterFactory.this;
            super();
            this.keyTypeAdapter = new TypeAdapterRuntimeTypeWrapper(context, keyTypeAdapter, keyType);
            this.valueTypeAdapter = new TypeAdapterRuntimeTypeWrapper(context, valueTypeAdapter, valueType);
            this.constructor = constructor;
        }
    }


    public MapTypeAdapterFactory(ConstructorConstructor constructorConstructor, boolean complexMapKeySerialization)
    {
        this.constructorConstructor = constructorConstructor;
        this.complexMapKeySerialization = complexMapKeySerialization;
    }

    public TypeAdapter create(Gson gson, TypeToken typeToken)
    {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if(!java/util/Map.isAssignableFrom(rawType))
        {
            return null;
        } else
        {
            Class rawTypeOfSrc = com.google.gson.internal..Gson.Types.getRawType(type);
            Type keyAndValueTypes[] = com.google.gson.internal..Gson.Types.getMapKeyAndValueTypes(type, rawTypeOfSrc);
            TypeAdapter keyAdapter = getKeyAdapter(gson, keyAndValueTypes[0]);
            TypeAdapter valueAdapter = gson.getAdapter(TypeToken.get(keyAndValueTypes[1]));
            ObjectConstructor constructor = constructorConstructor.get(typeToken);
            TypeAdapter result = new Adapter(gson, keyAndValueTypes[0], keyAdapter, keyAndValueTypes[1], valueAdapter, constructor);
            return result;
        }
    }

    private TypeAdapter getKeyAdapter(Gson context, Type keyType)
    {
        return keyType != Boolean.TYPE && keyType != java/lang/Boolean ? context.getAdapter(TypeToken.get(keyType)) : TypeAdapters.BOOLEAN_AS_STRING;
    }

    private final ConstructorConstructor constructorConstructor;
    final boolean complexMapKeySerialization;
}
