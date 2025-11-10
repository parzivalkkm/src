// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayTypeAdapter.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package com.google.gson.internal.bind:
//            TypeAdapterRuntimeTypeWrapper

public final class ArrayTypeAdapter extends TypeAdapter
{

    public ArrayTypeAdapter(Gson context, TypeAdapter componentTypeAdapter, Class componentType)
    {
        this.componentTypeAdapter = new TypeAdapterRuntimeTypeWrapper(context, componentTypeAdapter, componentType);
        this.componentType = componentType;
    }

    public Object read(JsonReader in)
        throws IOException
    {
        if(in.peek() == JsonToken.NULL)
        {
            in.nextNull();
            return null;
        }
        List list = new ArrayList();
        in.beginArray();
        Object instance;
        for(; in.hasNext(); list.add(instance))
            instance = componentTypeAdapter.read(in);

        in.endArray();
        int size = list.size();
        Object array = Array.newInstance(componentType, size);
        for(int i = 0; i < size; i++)
            Array.set(array, i, list.get(i));

        return array;
    }

    public void write(JsonWriter out, Object array)
        throws IOException
    {
        if(array == null)
        {
            out.nullValue();
            return;
        }
        out.beginArray();
        int i = 0;
        for(int length = Array.getLength(array); i < length; i++)
        {
            Object value = Array.get(array, i);
            componentTypeAdapter.write(out, value);
        }

        out.endArray();
    }

    public static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() {

        public TypeAdapter create(Gson gson, TypeToken typeToken)
        {
            Type type = typeToken.getType();
            if(!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class)type).isArray()))
            {
                return null;
            } else
            {
                Type componentType = com.google.gson.internal..Gson.Types.getArrayComponentType(type);
                TypeAdapter componentTypeAdapter = gson.getAdapter(TypeToken.get(componentType));
                return new ArrayTypeAdapter(gson, componentTypeAdapter, com.google.gson.internal..Gson.Types.getRawType(componentType));
            }
        }

    }
;
    private final Class componentType;
    private final TypeAdapter componentTypeAdapter;

}
