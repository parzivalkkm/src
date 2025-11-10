// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonElement.java

package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;

// Referenced classes of package com.google.gson:
//            JsonArray, JsonObject, JsonPrimitive, JsonNull

public abstract class JsonElement
{

    public JsonElement()
    {
    }

    public abstract JsonElement deepCopy();

    public boolean isJsonArray()
    {
        return this instanceof JsonArray;
    }

    public boolean isJsonObject()
    {
        return this instanceof JsonObject;
    }

    public boolean isJsonPrimitive()
    {
        return this instanceof JsonPrimitive;
    }

    public boolean isJsonNull()
    {
        return this instanceof JsonNull;
    }

    public JsonObject getAsJsonObject()
    {
        if(isJsonObject())
            return (JsonObject)this;
        else
            throw new IllegalStateException((new StringBuilder()).append("Not a JSON Object: ").append(this).toString());
    }

    public JsonArray getAsJsonArray()
    {
        if(isJsonArray())
            return (JsonArray)this;
        else
            throw new IllegalStateException((new StringBuilder()).append("Not a JSON Array: ").append(this).toString());
    }

    public JsonPrimitive getAsJsonPrimitive()
    {
        if(isJsonPrimitive())
            return (JsonPrimitive)this;
        else
            throw new IllegalStateException((new StringBuilder()).append("Not a JSON Primitive: ").append(this).toString());
    }

    public JsonNull getAsJsonNull()
    {
        if(isJsonNull())
            return (JsonNull)this;
        else
            throw new IllegalStateException((new StringBuilder()).append("Not a JSON Null: ").append(this).toString());
    }

    public boolean getAsBoolean()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number getAsNumber()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String getAsString()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double getAsDouble()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public float getAsFloat()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public long getAsLong()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int getAsInt()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public byte getAsByte()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /**
     * @deprecated Method getAsCharacter is deprecated
     */

    public char getAsCharacter()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public BigDecimal getAsBigDecimal()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public BigInteger getAsBigInteger()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public short getAsShort()
    {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString()
    {
        try
        {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.setLenient(true);
            Streams.write(this, jsonWriter);
            return stringWriter.toString();
        }
        catch(IOException e)
        {
            throw new AssertionError(e);
        }
    }
}
