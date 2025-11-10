// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonTreeReader.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.*;

public final class JsonTreeReader extends JsonReader
{

    public JsonTreeReader(JsonElement element)
    {
        super(UNREADABLE_READER);
        stack = new Object[32];
        stackSize = 0;
        pathNames = new String[32];
        pathIndices = new int[32];
        push(element);
    }

    public void beginArray()
        throws IOException
    {
        expect(JsonToken.BEGIN_ARRAY);
        JsonArray array = (JsonArray)peekStack();
        push(array.iterator());
        pathIndices[stackSize - 1] = 0;
    }

    public void endArray()
        throws IOException
    {
        expect(JsonToken.END_ARRAY);
        popStack();
        popStack();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
    }

    public void beginObject()
        throws IOException
    {
        expect(JsonToken.BEGIN_OBJECT);
        JsonObject object = (JsonObject)peekStack();
        push(object.entrySet().iterator());
    }

    public void endObject()
        throws IOException
    {
        expect(JsonToken.END_OBJECT);
        popStack();
        popStack();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
    }

    public boolean hasNext()
        throws IOException
    {
        JsonToken token = peek();
        return token != JsonToken.END_OBJECT && token != JsonToken.END_ARRAY;
    }

    public JsonToken peek()
        throws IOException
    {
        if(stackSize == 0)
            return JsonToken.END_DOCUMENT;
        Object o = peekStack();
        if(o instanceof Iterator)
        {
            boolean isObject = stack[stackSize - 2] instanceof JsonObject;
            Iterator iterator = (Iterator)o;
            if(iterator.hasNext())
            {
                if(isObject)
                {
                    return JsonToken.NAME;
                } else
                {
                    push(iterator.next());
                    return peek();
                }
            } else
            {
                return isObject ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
        }
        if(o instanceof JsonObject)
            return JsonToken.BEGIN_OBJECT;
        if(o instanceof JsonArray)
            return JsonToken.BEGIN_ARRAY;
        if(o instanceof JsonPrimitive)
        {
            JsonPrimitive primitive = (JsonPrimitive)o;
            if(primitive.isString())
                return JsonToken.STRING;
            if(primitive.isBoolean())
                return JsonToken.BOOLEAN;
            if(primitive.isNumber())
                return JsonToken.NUMBER;
            else
                throw new AssertionError();
        }
        if(o instanceof JsonNull)
            return JsonToken.NULL;
        if(o == SENTINEL_CLOSED)
            throw new IllegalStateException("JsonReader is closed");
        else
            throw new AssertionError();
    }

    private Object peekStack()
    {
        return stack[stackSize - 1];
    }

    private Object popStack()
    {
        Object result = stack[--stackSize];
        stack[stackSize] = null;
        return result;
    }

    private void expect(JsonToken expected)
        throws IOException
    {
        if(peek() != expected)
            throw new IllegalStateException((new StringBuilder()).append("Expected ").append(expected).append(" but was ").append(peek()).append(locationString()).toString());
        else
            return;
    }

    public String nextName()
        throws IOException
    {
        expect(JsonToken.NAME);
        Iterator i = (Iterator)peekStack();
        java.util.Map.Entry entry = (java.util.Map.Entry)i.next();
        String result = (String)entry.getKey();
        pathNames[stackSize - 1] = result;
        push(entry.getValue());
        return result;
    }

    public String nextString()
        throws IOException
    {
        JsonToken token = peek();
        if(token != JsonToken.STRING && token != JsonToken.NUMBER)
            throw new IllegalStateException((new StringBuilder()).append("Expected ").append(JsonToken.STRING).append(" but was ").append(token).append(locationString()).toString());
        String result = ((JsonPrimitive)popStack()).getAsString();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
        return result;
    }

    public boolean nextBoolean()
        throws IOException
    {
        expect(JsonToken.BOOLEAN);
        boolean result = ((JsonPrimitive)popStack()).getAsBoolean();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
        return result;
    }

    public void nextNull()
        throws IOException
    {
        expect(JsonToken.NULL);
        popStack();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
    }

    public double nextDouble()
        throws IOException
    {
        JsonToken token = peek();
        if(token != JsonToken.NUMBER && token != JsonToken.STRING)
            throw new IllegalStateException((new StringBuilder()).append("Expected ").append(JsonToken.NUMBER).append(" but was ").append(token).append(locationString()).toString());
        double result = ((JsonPrimitive)peekStack()).getAsDouble();
        if(!isLenient() && (Double.isNaN(result) || Double.isInfinite(result)))
            throw new NumberFormatException((new StringBuilder()).append("JSON forbids NaN and infinities: ").append(result).toString());
        popStack();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
        return result;
    }

    public long nextLong()
        throws IOException
    {
        JsonToken token = peek();
        if(token != JsonToken.NUMBER && token != JsonToken.STRING)
            throw new IllegalStateException((new StringBuilder()).append("Expected ").append(JsonToken.NUMBER).append(" but was ").append(token).append(locationString()).toString());
        long result = ((JsonPrimitive)peekStack()).getAsLong();
        popStack();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
        return result;
    }

    public int nextInt()
        throws IOException
    {
        JsonToken token = peek();
        if(token != JsonToken.NUMBER && token != JsonToken.STRING)
            throw new IllegalStateException((new StringBuilder()).append("Expected ").append(JsonToken.NUMBER).append(" but was ").append(token).append(locationString()).toString());
        int result = ((JsonPrimitive)peekStack()).getAsInt();
        popStack();
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
        return result;
    }

    JsonElement nextJsonElement()
        throws IOException
    {
        JsonToken peeked = peek();
        if(peeked == JsonToken.NAME || peeked == JsonToken.END_ARRAY || peeked == JsonToken.END_OBJECT || peeked == JsonToken.END_DOCUMENT)
        {
            throw new IllegalStateException((new StringBuilder()).append("Unexpected ").append(peeked).append(" when reading a JsonElement.").toString());
        } else
        {
            JsonElement element = (JsonElement)peekStack();
            skipValue();
            return element;
        }
    }

    public void close()
        throws IOException
    {
        stack = (new Object[] {
            SENTINEL_CLOSED
        });
        stackSize = 1;
    }

    public void skipValue()
        throws IOException
    {
        if(peek() == JsonToken.NAME)
        {
            nextName();
            pathNames[stackSize - 2] = "null";
        } else
        {
            popStack();
            if(stackSize > 0)
                pathNames[stackSize - 1] = "null";
        }
        if(stackSize > 0)
            pathIndices[stackSize - 1]++;
    }

    public String toString()
    {
        return (new StringBuilder()).append(getClass().getSimpleName()).append(locationString()).toString();
    }

    public void promoteNameToValue()
        throws IOException
    {
        expect(JsonToken.NAME);
        Iterator i = (Iterator)peekStack();
        java.util.Map.Entry entry = (java.util.Map.Entry)i.next();
        push(entry.getValue());
        push(new JsonPrimitive((String)entry.getKey()));
    }

    private void push(Object newTop)
    {
        if(stackSize == stack.length)
        {
            int newLength = stackSize * 2;
            stack = Arrays.copyOf(stack, newLength);
            pathIndices = Arrays.copyOf(pathIndices, newLength);
            pathNames = (String[])Arrays.copyOf(pathNames, newLength);
        }
        stack[stackSize++] = newTop;
    }

    public String getPath()
    {
        StringBuilder result = (new StringBuilder()).append('$');
        for(int i = 0; i < stackSize; i++)
        {
            if(stack[i] instanceof JsonArray)
            {
                if(++i < stackSize && (stack[i] instanceof Iterator))
                    result.append('[').append(pathIndices[i]).append(']');
                continue;
            }
            if(!(stack[i] instanceof JsonObject) || ++i >= stackSize || !(stack[i] instanceof Iterator))
                continue;
            result.append('.');
            if(pathNames[i] != null)
                result.append(pathNames[i]);
        }

        return result.toString();
    }

    private String locationString()
    {
        return (new StringBuilder()).append(" at path ").append(getPath()).toString();
    }

    private static final Reader UNREADABLE_READER = new Reader() {

        public int read(char buffer[], int offset, int count)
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
    private static final Object SENTINEL_CLOSED = new Object();
    private Object stack[];
    private int stackSize;
    private String pathNames[];
    private int pathIndices[];

}
