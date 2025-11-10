// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonParser.java

package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.*;

// Referenced classes of package com.google.gson:
//            JsonSyntaxException, JsonIOException, JsonParseException, JsonElement

public final class JsonParser
{

    /**
     * @deprecated Method JsonParser is deprecated
     */

    public JsonParser()
    {
    }

    public static JsonElement parseString(String json)
        throws JsonSyntaxException
    {
        return parseReader(new StringReader(json));
    }

    public static JsonElement parseReader(Reader reader)
        throws JsonIOException, JsonSyntaxException
    {
        try
        {
            JsonReader jsonReader = new JsonReader(reader);
            JsonElement element = parseReader(jsonReader);
            if(!element.isJsonNull() && jsonReader.peek() != JsonToken.END_DOCUMENT)
                throw new JsonSyntaxException("Did not consume the entire document.");
            else
                return element;
        }
        catch(MalformedJsonException e)
        {
            throw new JsonSyntaxException(e);
        }
        catch(IOException e)
        {
            throw new JsonIOException(e);
        }
        catch(NumberFormatException e)
        {
            throw new JsonSyntaxException(e);
        }
    }

    public static JsonElement parseReader(JsonReader reader)
        throws JsonIOException, JsonSyntaxException
    {
        boolean lenient;
        lenient = reader.isLenient();
        reader.setLenient(true);
        JsonElement jsonelement;
        try
        {
            jsonelement = Streams.parse(reader);
        }
        catch(StackOverflowError e)
        {
            throw new JsonParseException((new StringBuilder()).append("Failed parsing JSON source: ").append(reader).append(" to Json").toString(), e);
        }
        catch(OutOfMemoryError e)
        {
            throw new JsonParseException((new StringBuilder()).append("Failed parsing JSON source: ").append(reader).append(" to Json").toString(), e);
        }
        reader.setLenient(lenient);
        return jsonelement;
        Exception exception;
        exception;
        reader.setLenient(lenient);
        throw exception;
    }

    /**
     * @deprecated Method parse is deprecated
     */

    public JsonElement parse(String json)
        throws JsonSyntaxException
    {
        return parseString(json);
    }

    /**
     * @deprecated Method parse is deprecated
     */

    public JsonElement parse(Reader json)
        throws JsonIOException, JsonSyntaxException
    {
        return parseReader(json);
    }

    /**
     * @deprecated Method parse is deprecated
     */

    public JsonElement parse(JsonReader json)
        throws JsonIOException, JsonSyntaxException
    {
        return parseReader(json);
    }
}
