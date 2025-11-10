// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectTypeAdapter.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.util.*;

public final class ObjectTypeAdapter extends TypeAdapter
{

    private ObjectTypeAdapter(Gson gson, ToNumberStrategy toNumberStrategy)
    {
        this.gson = gson;
        this.toNumberStrategy = toNumberStrategy;
    }

    private static TypeAdapterFactory newFactory(final ToNumberStrategy toNumberStrategy)
    {
        return new TypeAdapterFactory() {

            public TypeAdapter create(Gson gson, TypeToken type)
            {
                if(type.getRawType() == java/lang/Object)
                    return new ObjectTypeAdapter(gson, toNumberStrategy);
                else
                    return null;
            }

            final ToNumberStrategy val$toNumberStrategy;

            
            {
                toNumberStrategy = tonumberstrategy;
                super();
            }
        }
;
    }

    public static TypeAdapterFactory getFactory(ToNumberStrategy toNumberStrategy)
    {
        if(toNumberStrategy == ToNumberPolicy.DOUBLE)
            return DOUBLE_FACTORY;
        else
            return newFactory(toNumberStrategy);
    }

    public Object read(JsonReader in)
        throws IOException
    {
        JsonToken token = in.peek();
        static class _cls2
        {

            static final int $SwitchMap$com$google$gson$stream$JsonToken[];

            static 
            {
                $SwitchMap$com$google$gson$stream$JsonToken = new int[JsonToken.values().length];
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
            }
        }

        switch(_cls2..SwitchMap.com.google.gson.stream.JsonToken[token.ordinal()])
        {
        case 1: // '\001'
            List list = new ArrayList();
            in.beginArray();
            for(; in.hasNext(); list.add(read(in)));
            in.endArray();
            return list;

        case 2: // '\002'
            Map map = new LinkedTreeMap();
            in.beginObject();
            for(; in.hasNext(); map.put(in.nextName(), read(in)));
            in.endObject();
            return map;

        case 3: // '\003'
            return in.nextString();

        case 4: // '\004'
            return toNumberStrategy.readNumber(in);

        case 5: // '\005'
            return Boolean.valueOf(in.nextBoolean());

        case 6: // '\006'
            in.nextNull();
            return null;
        }
        throw new IllegalStateException();
    }

    public void write(JsonWriter out, Object value)
        throws IOException
    {
        if(value == null)
        {
            out.nullValue();
            return;
        }
        TypeAdapter typeAdapter = gson.getAdapter(value.getClass());
        if(typeAdapter instanceof ObjectTypeAdapter)
        {
            out.beginObject();
            out.endObject();
            return;
        } else
        {
            typeAdapter.write(out, value);
            return;
        }
    }


    private static final TypeAdapterFactory DOUBLE_FACTORY;
    private final Gson gson;
    private final ToNumberStrategy toNumberStrategy;

    static 
    {
        DOUBLE_FACTORY = newFactory(ToNumberPolicy.DOUBLE);
    }
}
