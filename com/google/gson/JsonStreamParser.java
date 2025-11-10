// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonStreamParser.java

package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.*;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Referenced classes of package com.google.gson:
//            JsonParseException, JsonSyntaxException, JsonIOException, JsonElement

public final class JsonStreamParser
    implements Iterator
{

    public JsonStreamParser(String json)
    {
        this(((Reader) (new StringReader(json))));
    }

    public JsonStreamParser(Reader reader)
    {
        parser = new JsonReader(reader);
        parser.setLenient(true);
        lock = new Object();
    }

    public JsonElement next()
        throws JsonParseException
    {
        if(!hasNext())
            throw new NoSuchElementException();
        try
        {
            return Streams.parse(parser);
        }
        catch(StackOverflowError e)
        {
            throw new JsonParseException("Failed parsing JSON source to Json", e);
        }
        catch(OutOfMemoryError e)
        {
            throw new JsonParseException("Failed parsing JSON source to Json", e);
        }
        catch(JsonParseException e)
        {
            throw (e.getCause() instanceof EOFException) ? new NoSuchElementException() : e;
        }
    }

    public boolean hasNext()
    {
        Object obj = lock;
        JVM INSTR monitorenter ;
        return parser.peek() != JsonToken.END_DOCUMENT;
        MalformedJsonException e;
        e;
        throw new JsonSyntaxException(e);
        e;
        throw new JsonIOException(e);
        Exception exception;
        exception;
        throw exception;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public volatile Object next()
    {
        return next();
    }

    private final JsonReader parser;
    private final Object lock;
}
