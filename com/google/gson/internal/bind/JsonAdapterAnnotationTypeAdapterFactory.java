// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonAdapterAnnotationTypeAdapterFactory.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;

// Referenced classes of package com.google.gson.internal.bind:
//            TreeTypeAdapter

public final class JsonAdapterAnnotationTypeAdapterFactory
    implements TypeAdapterFactory
{

    public JsonAdapterAnnotationTypeAdapterFactory(ConstructorConstructor constructorConstructor)
    {
        this.constructorConstructor = constructorConstructor;
    }

    public TypeAdapter create(Gson gson, TypeToken targetType)
    {
        Class rawType = targetType.getRawType();
        JsonAdapter annotation = (JsonAdapter)rawType.getAnnotation(com/google/gson/annotations/JsonAdapter);
        if(annotation == null)
            return null;
        else
            return getTypeAdapter(constructorConstructor, gson, targetType, annotation);
    }

    TypeAdapter getTypeAdapter(ConstructorConstructor constructorConstructor, Gson gson, TypeToken type, JsonAdapter annotation)
    {
        Object instance = constructorConstructor.get(TypeToken.get(annotation.value())).construct();
        TypeAdapter typeAdapter;
        if(instance instanceof TypeAdapter)
            typeAdapter = (TypeAdapter)instance;
        else
        if(instance instanceof TypeAdapterFactory)
            typeAdapter = ((TypeAdapterFactory)instance).create(gson, type);
        else
        if((instance instanceof JsonSerializer) || (instance instanceof JsonDeserializer))
        {
            JsonSerializer serializer = (instance instanceof JsonSerializer) ? (JsonSerializer)instance : null;
            JsonDeserializer deserializer = (instance instanceof JsonDeserializer) ? (JsonDeserializer)instance : null;
            typeAdapter = new TreeTypeAdapter(serializer, deserializer, gson, type, null);
        } else
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid attempt to bind an instance of ").append(instance.getClass().getName()).append(" as a @JsonAdapter for ").append(type.toString()).append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.").toString());
        }
        if(typeAdapter != null && annotation.nullSafe())
            typeAdapter = typeAdapter.nullSafe();
        return typeAdapter;
    }

    private final ConstructorConstructor constructorConstructor;
}
