// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberTypeAdapter.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;

public final class NumberTypeAdapter extends TypeAdapter
{

    private NumberTypeAdapter(ToNumberStrategy toNumberStrategy)
    {
        this.toNumberStrategy = toNumberStrategy;
    }

    private static TypeAdapterFactory newFactory(ToNumberStrategy toNumberStrategy)
    {
        final NumberTypeAdapter adapter = new NumberTypeAdapter(toNumberStrategy);
        return new TypeAdapterFactory() {

            public TypeAdapter create(Gson gson, TypeToken type)
            {
                return type.getRawType() != java/lang/Number ? null : adapter;
            }

            final NumberTypeAdapter val$adapter;

            
            {
                adapter = numbertypeadapter;
                super();
            }
        }
;
    }

    public static TypeAdapterFactory getFactory(ToNumberStrategy toNumberStrategy)
    {
        if(toNumberStrategy == ToNumberPolicy.LAZILY_PARSED_NUMBER)
            return LAZILY_PARSED_NUMBER_FACTORY;
        else
            return newFactory(toNumberStrategy);
    }

    public Number read(JsonReader in)
        throws IOException
    {
        JsonToken jsonToken = in.peek();
        static class _cls2
        {

            static final int $SwitchMap$com$google$gson$stream$JsonToken[];

            static 
            {
                $SwitchMap$com$google$gson$stream$JsonToken = new int[JsonToken.values().length];
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        switch(_cls2..SwitchMap.com.google.gson.stream.JsonToken[jsonToken.ordinal()])
        {
        case 1: // '\001'
            in.nextNull();
            return null;

        case 2: // '\002'
        case 3: // '\003'
            return toNumberStrategy.readNumber(in);
        }
        throw new JsonSyntaxException((new StringBuilder()).append("Expecting number, got: ").append(jsonToken).toString());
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

    private static final TypeAdapterFactory LAZILY_PARSED_NUMBER_FACTORY;
    private final ToNumberStrategy toNumberStrategy;

    static 
    {
        LAZILY_PARSED_NUMBER_FACTORY = newFactory(ToNumberPolicy.LAZILY_PARSED_NUMBER);
    }
}
