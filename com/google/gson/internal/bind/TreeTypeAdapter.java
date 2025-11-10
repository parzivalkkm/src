// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeTypeAdapter.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;

public final class TreeTypeAdapter extends TypeAdapter
{
    private final class GsonContextImpl
        implements JsonSerializationContext, JsonDeserializationContext
    {

        public JsonElement serialize(Object src)
        {
            return gson.toJsonTree(src);
        }

        public JsonElement serialize(Object src, Type typeOfSrc)
        {
            return gson.toJsonTree(src, typeOfSrc);
        }

        public Object deserialize(JsonElement json, Type typeOfT)
            throws JsonParseException
        {
            return gson.fromJson(json, typeOfT);
        }

        final TreeTypeAdapter this$0;

        private GsonContextImpl()
        {
            this$0 = TreeTypeAdapter.this;
            super();
        }

    }

    private static final class SingleTypeFactory
        implements TypeAdapterFactory
    {

        public TypeAdapter create(Gson gson, TypeToken type)
        {
            boolean matches = exactType == null ? hierarchyType.isAssignableFrom(type.getRawType()) : exactType.equals(type) || matchRawType && exactType.getType() == type.getRawType();
            return matches ? new TreeTypeAdapter(serializer, deserializer, gson, type, this) : null;
        }

        private final TypeToken exactType;
        private final boolean matchRawType;
        private final Class hierarchyType;
        private final JsonSerializer serializer;
        private final JsonDeserializer deserializer;

        SingleTypeFactory(Object typeAdapter, TypeToken exactType, boolean matchRawType, Class hierarchyType)
        {
            serializer = (typeAdapter instanceof JsonSerializer) ? (JsonSerializer)typeAdapter : null;
            deserializer = (typeAdapter instanceof JsonDeserializer) ? (JsonDeserializer)typeAdapter : null;
            com.google.gson.internal..Gson.Preconditions.checkArgument(serializer != null || deserializer != null);
            this.exactType = exactType;
            this.matchRawType = matchRawType;
            this.hierarchyType = hierarchyType;
        }
    }


    public TreeTypeAdapter(JsonSerializer serializer, JsonDeserializer deserializer, Gson gson, TypeToken typeToken, TypeAdapterFactory skipPast)
    {
        this.serializer = serializer;
        this.deserializer = deserializer;
        this.gson = gson;
        this.typeToken = typeToken;
        this.skipPast = skipPast;
    }

    public Object read(JsonReader in)
        throws IOException
    {
        if(deserializer == null)
            return _mthdelegate().read(in);
        JsonElement value = Streams.parse(in);
        if(value.isJsonNull())
            return null;
        else
            return deserializer.deserialize(value, typeToken.getType(), context);
    }

    public void write(JsonWriter out, Object value)
        throws IOException
    {
        if(serializer == null)
        {
            _mthdelegate().write(out, value);
            return;
        }
        if(value == null)
        {
            out.nullValue();
            return;
        } else
        {
            JsonElement tree = serializer.serialize(value, typeToken.getType(), context);
            Streams.write(tree, out);
            return;
        }
    }

    private TypeAdapter _mthdelegate()
    {
        TypeAdapter d = _flddelegate;
        return d == null ? (_flddelegate = gson.getDelegateAdapter(skipPast, typeToken)) : d;
    }

    public static TypeAdapterFactory newFactory(TypeToken exactType, Object typeAdapter)
    {
        return new SingleTypeFactory(typeAdapter, exactType, false, null);
    }

    public static TypeAdapterFactory newFactoryWithMatchRawType(TypeToken exactType, Object typeAdapter)
    {
        boolean matchRawType = exactType.getType() == exactType.getRawType();
        return new SingleTypeFactory(typeAdapter, exactType, matchRawType, null);
    }

    public static TypeAdapterFactory newTypeHierarchyFactory(Class hierarchyType, Object typeAdapter)
    {
        return new SingleTypeFactory(typeAdapter, null, false, hierarchyType);
    }

    private final JsonSerializer serializer;
    private final JsonDeserializer deserializer;
    final Gson gson;
    private final TypeToken typeToken;
    private final TypeAdapterFactory skipPast;
    private final GsonContextImpl context = new GsonContextImpl();
    private TypeAdapter _flddelegate;
}
