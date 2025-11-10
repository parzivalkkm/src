// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SqlTimestampTypeAdapter.java

package com.google.gson.internal.sql;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

class SqlTimestampTypeAdapter extends TypeAdapter
{

    private SqlTimestampTypeAdapter(TypeAdapter dateTypeAdapter)
    {
        this.dateTypeAdapter = dateTypeAdapter;
    }

    public Timestamp read(JsonReader in)
        throws IOException
    {
        Date date = (Date)dateTypeAdapter.read(in);
        return date == null ? null : new Timestamp(date.getTime());
    }

    public void write(JsonWriter out, Timestamp value)
        throws IOException
    {
        dateTypeAdapter.write(out, value);
    }

    public volatile Object read(JsonReader jsonreader)
        throws IOException
    {
        return read(jsonreader);
    }

    public volatile void write(JsonWriter jsonwriter, Object obj)
        throws IOException
    {
        write(jsonwriter, (Timestamp)obj);
    }


    static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() {

        public TypeAdapter create(Gson gson, TypeToken typeToken)
        {
            if(typeToken.getRawType() == java/sql/Timestamp)
            {
                TypeAdapter dateTypeAdapter = gson.getAdapter(java/util/Date);
                return new SqlTimestampTypeAdapter(dateTypeAdapter);
            } else
            {
                return null;
            }
        }

    }
;
    private final TypeAdapter dateTypeAdapter;

}
