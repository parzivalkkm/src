// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeAdapterRuntimeTypeWrapper.java

package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

// Referenced classes of package com.google.gson.internal.bind:
//            ReflectiveTypeAdapterFactory

final class TypeAdapterRuntimeTypeWrapper extends TypeAdapter
{

    TypeAdapterRuntimeTypeWrapper(Gson context, TypeAdapter delegate, Type type)
    {
        this.context = context;
        _flddelegate = delegate;
        this.type = type;
    }

    public Object read(JsonReader in)
        throws IOException
    {
        return _flddelegate.read(in);
    }

    public void write(JsonWriter out, Object value)
        throws IOException
    {
        TypeAdapter chosen = _flddelegate;
        Type runtimeType = getRuntimeTypeIfMoreSpecific(type, value);
        if(runtimeType != type)
        {
            TypeAdapter runtimeTypeAdapter = context.getAdapter(TypeToken.get(runtimeType));
            if(!(runtimeTypeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter))
                chosen = runtimeTypeAdapter;
            else
            if(!(_flddelegate instanceof ReflectiveTypeAdapterFactory.Adapter))
                chosen = _flddelegate;
            else
                chosen = runtimeTypeAdapter;
        }
        chosen.write(out, value);
    }

    private Type getRuntimeTypeIfMoreSpecific(Type type, Object value)
    {
        if(value != null && (type == java/lang/Object || (type instanceof TypeVariable) || (type instanceof Class)))
            type = value.getClass();
        return type;
    }

    private final Gson context;
    private final TypeAdapter _flddelegate;
    private final Type type;
}
