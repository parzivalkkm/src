// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeAdapter.java

package com.google.gson;

import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.*;

// Referenced classes of package com.google.gson:
//            JsonIOException, JsonElement

public abstract class TypeAdapter
{

    public TypeAdapter()
    {
    }

    public abstract void write(JsonWriter jsonwriter, Object obj)
        throws IOException;

    public final void toJson(Writer out, Object value)
        throws IOException
    {
        JsonWriter writer = new JsonWriter(out);
        write(writer, value);
    }

    public final TypeAdapter nullSafe()
    {
        return new TypeAdapter() {

            public void write(JsonWriter out, Object value)
                throws IOException
            {
                if(value == null)
                    out.nullValue();
                else
                    TypeAdapter.this.write(out, value);
            }

            public Object read(JsonReader reader)
                throws IOException
            {
                if(reader.peek() == JsonToken.NULL)
                {
                    reader.nextNull();
                    return null;
                } else
                {
                    return TypeAdapter.this.read(reader);
                }
            }

            final TypeAdapter this$0;

            
            {
                this.this$0 = TypeAdapter.this;
                super();
            }
        }
;
    }

    public final String toJson(Object value)
    {
        StringWriter stringWriter = new StringWriter();
        try
        {
            toJson(((Writer) (stringWriter)), value);
        }
        catch(IOException e)
        {
            throw new AssertionError(e);
        }
        return stringWriter.toString();
    }

    public final JsonElement toJsonTree(Object value)
    {
        try
        {
            JsonTreeWriter jsonWriter = new JsonTreeWriter();
            write(jsonWriter, value);
            return jsonWriter.get();
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
    }

    public abstract Object read(JsonReader jsonreader)
        throws IOException;

    public final Object fromJson(Reader in)
        throws IOException
    {
        JsonReader reader = new JsonReader(in);
        return read(reader);
    }

    public final Object fromJson(String json)
        throws IOException
    {
        return fromJson(((Reader) (new StringReader(json))));
    }

    public final Object fromJsonTree(JsonElement jsonTree)
    {
        try
        {
            JsonReader jsonReader = new JsonTreeReader(jsonTree);
            return read(jsonReader);
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
    }
}
