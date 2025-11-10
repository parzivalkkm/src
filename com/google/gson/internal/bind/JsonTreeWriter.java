// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonTreeWriter.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

public final class JsonTreeWriter extends JsonWriter
{

    public JsonTreeWriter()
    {
        super(UNWRITABLE_WRITER);
        product = JsonNull.INSTANCE;
    }

    public JsonElement get()
    {
        if(!stack.isEmpty())
            throw new IllegalStateException((new StringBuilder()).append("Expected one JSON element but was ").append(stack).toString());
        else
            return product;
    }

    private JsonElement peek()
    {
        return (JsonElement)stack.get(stack.size() - 1);
    }

    private void put(JsonElement value)
    {
        if(pendingName != null)
        {
            if(!value.isJsonNull() || getSerializeNulls())
            {
                JsonObject object = (JsonObject)peek();
                object.add(pendingName, value);
            }
            pendingName = null;
        } else
        if(stack.isEmpty())
        {
            product = value;
        } else
        {
            JsonElement element = peek();
            if(element instanceof JsonArray)
                ((JsonArray)element).add(value);
            else
                throw new IllegalStateException();
        }
    }

    public JsonWriter beginArray()
        throws IOException
    {
        JsonArray array = new JsonArray();
        put(array);
        stack.add(array);
        return this;
    }

    public JsonWriter endArray()
        throws IOException
    {
        if(stack.isEmpty() || pendingName != null)
            throw new IllegalStateException();
        JsonElement element = peek();
        if(element instanceof JsonArray)
        {
            stack.remove(stack.size() - 1);
            return this;
        } else
        {
            throw new IllegalStateException();
        }
    }

    public JsonWriter beginObject()
        throws IOException
    {
        JsonObject object = new JsonObject();
        put(object);
        stack.add(object);
        return this;
    }

    public JsonWriter endObject()
        throws IOException
    {
        if(stack.isEmpty() || pendingName != null)
            throw new IllegalStateException();
        JsonElement element = peek();
        if(element instanceof JsonObject)
        {
            stack.remove(stack.size() - 1);
            return this;
        } else
        {
            throw new IllegalStateException();
        }
    }

    public JsonWriter name(String name)
        throws IOException
    {
        if(name == null)
            throw new NullPointerException("name == null");
        if(stack.isEmpty() || pendingName != null)
            throw new IllegalStateException();
        JsonElement element = peek();
        if(element instanceof JsonObject)
        {
            pendingName = name;
            return this;
        } else
        {
            throw new IllegalStateException();
        }
    }

    public JsonWriter value(String value)
        throws IOException
    {
        if(value == null)
        {
            return nullValue();
        } else
        {
            put(new JsonPrimitive(value));
            return this;
        }
    }

    public JsonWriter nullValue()
        throws IOException
    {
        put(JsonNull.INSTANCE);
        return this;
    }

    public JsonWriter value(boolean value)
        throws IOException
    {
        put(new JsonPrimitive(Boolean.valueOf(value)));
        return this;
    }

    public JsonWriter value(Boolean value)
        throws IOException
    {
        if(value == null)
        {
            return nullValue();
        } else
        {
            put(new JsonPrimitive(value));
            return this;
        }
    }

    public JsonWriter value(double value)
        throws IOException
    {
        if(!isLenient() && (Double.isNaN(value) || Double.isInfinite(value)))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("JSON forbids NaN and infinities: ").append(value).toString());
        } else
        {
            put(new JsonPrimitive(Double.valueOf(value)));
            return this;
        }
    }

    public JsonWriter value(long value)
        throws IOException
    {
        put(new JsonPrimitive(Long.valueOf(value)));
        return this;
    }

    public JsonWriter value(Number value)
        throws IOException
    {
        if(value == null)
            return nullValue();
        if(!isLenient())
        {
            double d = value.doubleValue();
            if(Double.isNaN(d) || Double.isInfinite(d))
                throw new IllegalArgumentException((new StringBuilder()).append("JSON forbids NaN and infinities: ").append(value).toString());
        }
        put(new JsonPrimitive(value));
        return this;
    }

    public void flush()
        throws IOException
    {
    }

    public void close()
        throws IOException
    {
        if(!stack.isEmpty())
        {
            throw new IOException("Incomplete document");
        } else
        {
            stack.add(SENTINEL_CLOSED);
            return;
        }
    }

    private static final Writer UNWRITABLE_WRITER = new Writer() {

        public void write(char buffer[], int offset, int counter)
        {
            throw new AssertionError();
        }

        public void flush()
            throws IOException
        {
            throw new AssertionError();
        }

        public void close()
            throws IOException
        {
            throw new AssertionError();
        }

    }
;
    private static final JsonPrimitive SENTINEL_CLOSED = new JsonPrimitive("closed");
    private final List stack = new ArrayList();
    private String pendingName;
    private JsonElement product;

}
