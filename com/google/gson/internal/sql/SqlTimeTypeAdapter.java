// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SqlTimeTypeAdapter.java

package com.google.gson.internal.sql;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.sql.Time;
import java.text.*;
import java.util.Date;

final class SqlTimeTypeAdapter extends TypeAdapter
{

    private SqlTimeTypeAdapter()
    {
        format = new SimpleDateFormat("hh:mm:ss a");
    }

    public synchronized Time read(JsonReader in)
        throws IOException
    {
        if(in.peek() == JsonToken.NULL)
        {
            in.nextNull();
            return null;
        }
        try
        {
            Date date = format.parse(in.nextString());
            return new Time(date.getTime());
        }
        catch(ParseException e)
        {
            throw new JsonSyntaxException(e);
        }
    }

    public synchronized void write(JsonWriter out, Time value)
        throws IOException
    {
        out.value(value != null ? format.format(value) : null);
    }

    public volatile Object read(JsonReader jsonreader)
        throws IOException
    {
        return read(jsonreader);
    }

    public volatile void write(JsonWriter jsonwriter, Object obj)
        throws IOException
    {
        write(jsonwriter, (Time)obj);
    }


    static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() {

        public TypeAdapter create(Gson gson, TypeToken typeToken)
        {
            return typeToken.getRawType() != java/sql/Time ? null : new SqlTimeTypeAdapter();
        }

    }
;
    private final DateFormat format;

}
