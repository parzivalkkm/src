// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SqlDateTypeAdapter.java

package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

final class SqlDateTypeAdapter extends TypeAdapter
{

    private SqlDateTypeAdapter()
    {
        format = new SimpleDateFormat("MMM d, yyyy");
    }

    public synchronized Date read(JsonReader in)
        throws IOException
    {
        if(in.peek() == JsonToken.NULL)
        {
            in.nextNull();
            return null;
        }
        try
        {
            long utilDate = format.parse(in.nextString()).getTime();
            return new Date(utilDate);
        }
        catch(ParseException e)
        {
            throw new JsonSyntaxException(e);
        }
    }

    public synchronized void write(JsonWriter out, Date value)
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
        write(jsonwriter, (Date)obj);
    }


    static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() {

        public TypeAdapter create(Gson gson, TypeToken typeToken)
        {
            return typeToken.getRawType() != java/sql/Date ? null : new SqlDateTypeAdapter();
        }

    }
;
    private final DateFormat format;

}
