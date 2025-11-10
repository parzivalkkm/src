// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateTypeAdapter.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.text.*;
import java.util.*;

public final class DateTypeAdapter extends TypeAdapter
{

    public DateTypeAdapter()
    {
        dateFormats.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if(!Locale.getDefault().equals(Locale.US))
            dateFormats.add(DateFormat.getDateTimeInstance(2, 2));
        if(JavaVersion.isJava9OrLater())
            dateFormats.add(PreJava9DateFormatProvider.getUSDateTimeFormat(2, 2));
    }

    public Date read(JsonReader in)
        throws IOException
    {
        if(in.peek() == JsonToken.NULL)
        {
            in.nextNull();
            return null;
        } else
        {
            return deserializeToDate(in.nextString());
        }
    }

    private synchronized Date deserializeToDate(String json)
    {
        for(Iterator iterator = dateFormats.iterator(); iterator.hasNext();)
        {
            DateFormat dateFormat = (DateFormat)iterator.next();
            try
            {
                return dateFormat.parse(json);
            }
            catch(ParseException parseexception) { }
        }

        try
        {
            return ISO8601Utils.parse(json, new ParsePosition(0));
        }
        catch(ParseException e)
        {
            throw new JsonSyntaxException(json, e);
        }
    }

    public synchronized void write(JsonWriter out, Date value)
        throws IOException
    {
        if(value == null)
        {
            out.nullValue();
            return;
        } else
        {
            String dateFormatAsString = ((DateFormat)dateFormats.get(0)).format(value);
            out.value(dateFormatAsString);
            return;
        }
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

    public static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() {

        public TypeAdapter create(Gson gson, TypeToken typeToken)
        {
            return typeToken.getRawType() != java/util/Date ? null : new DateTypeAdapter();
        }

    }
;
    private final List dateFormats = new ArrayList();

}
