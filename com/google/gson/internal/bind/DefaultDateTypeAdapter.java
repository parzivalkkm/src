// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultDateTypeAdapter.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.stream.*;
import java.io.IOException;
import java.text.*;
import java.util.*;

// Referenced classes of package com.google.gson.internal.bind:
//            TypeAdapters

public final class DefaultDateTypeAdapter extends TypeAdapter
{
    public static abstract class DateType
    {

        protected abstract Date deserialize(Date date);

        private final TypeAdapterFactory createFactory(DefaultDateTypeAdapter adapter)
        {
            return TypeAdapters.newFactory(dateClass, adapter);
        }

        public final TypeAdapterFactory createAdapterFactory(String datePattern)
        {
            return createFactory(new DefaultDateTypeAdapter(this, datePattern));
        }

        public final TypeAdapterFactory createAdapterFactory(int style)
        {
            return createFactory(new DefaultDateTypeAdapter(this, style));
        }

        public final TypeAdapterFactory createAdapterFactory(int dateStyle, int timeStyle)
        {
            return createFactory(new DefaultDateTypeAdapter(this, dateStyle, timeStyle));
        }

        public final TypeAdapterFactory createDefaultsAdapterFactory()
        {
            return createFactory(new DefaultDateTypeAdapter(this, 2, 2));
        }

        public static final DateType DATE = new DateType(java/util/Date) {

            protected Date deserialize(Date date)
            {
                return date;
            }

        }
;
        private final Class dateClass;


        protected DateType(Class dateClass)
        {
            this.dateClass = dateClass;
        }
    }


    private DefaultDateTypeAdapter(DateType dateType, String datePattern)
    {
        dateFormats = new ArrayList();
        this.dateType = (DateType)com.google.gson.internal..Gson.Preconditions.checkNotNull(dateType);
        dateFormats.add(new SimpleDateFormat(datePattern, Locale.US));
        if(!Locale.getDefault().equals(Locale.US))
            dateFormats.add(new SimpleDateFormat(datePattern));
    }

    private DefaultDateTypeAdapter(DateType dateType, int style)
    {
        dateFormats = new ArrayList();
        this.dateType = (DateType)com.google.gson.internal..Gson.Preconditions.checkNotNull(dateType);
        dateFormats.add(DateFormat.getDateInstance(style, Locale.US));
        if(!Locale.getDefault().equals(Locale.US))
            dateFormats.add(DateFormat.getDateInstance(style));
        if(JavaVersion.isJava9OrLater())
            dateFormats.add(PreJava9DateFormatProvider.getUSDateFormat(style));
    }

    private DefaultDateTypeAdapter(DateType dateType, int dateStyle, int timeStyle)
    {
        dateFormats = new ArrayList();
        this.dateType = (DateType)com.google.gson.internal..Gson.Preconditions.checkNotNull(dateType);
        dateFormats.add(DateFormat.getDateTimeInstance(dateStyle, timeStyle, Locale.US));
        if(!Locale.getDefault().equals(Locale.US))
            dateFormats.add(DateFormat.getDateTimeInstance(dateStyle, timeStyle));
        if(JavaVersion.isJava9OrLater())
            dateFormats.add(PreJava9DateFormatProvider.getUSDateTimeFormat(dateStyle, timeStyle));
    }

    public void write(JsonWriter out, Date value)
        throws IOException
    {
        if(value == null)
        {
            out.nullValue();
            return;
        }
        synchronized(dateFormats)
        {
            String dateFormatAsString = ((DateFormat)dateFormats.get(0)).format(value);
            out.value(dateFormatAsString);
        }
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
            Date date = deserializeToDate(in.nextString());
            return dateType.deserialize(date);
        }
    }

    private Date deserializeToDate(String s)
    {
        List list = dateFormats;
        JVM INSTR monitorenter ;
        Iterator iterator = dateFormats.iterator();
_L2:
        DateFormat dateFormat;
        if(!iterator.hasNext())
            break; /* Loop/switch isn't completed */
        dateFormat = (DateFormat)iterator.next();
        return dateFormat.parse(s);
        ParseException parseexception;
        parseexception;
        if(true) goto _L2; else goto _L1
_L1:
        list;
        JVM INSTR monitorexit ;
          goto _L3
        Exception exception;
        exception;
        throw exception;
_L3:
        try
        {
            return ISO8601Utils.parse(s, new ParsePosition(0));
        }
        catch(ParseException e)
        {
            throw new JsonSyntaxException(s, e);
        }
    }

    public String toString()
    {
        DateFormat defaultFormat = (DateFormat)dateFormats.get(0);
        if(defaultFormat instanceof SimpleDateFormat)
            return (new StringBuilder()).append("DefaultDateTypeAdapter(").append(((SimpleDateFormat)defaultFormat).toPattern()).append(')').toString();
        else
            return (new StringBuilder()).append("DefaultDateTypeAdapter(").append(defaultFormat.getClass().getSimpleName()).append(')').toString();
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




    private static final String SIMPLE_NAME = "DefaultDateTypeAdapter";
    private final DateType dateType;
    private final List dateFormats;
}
