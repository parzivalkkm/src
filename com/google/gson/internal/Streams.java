// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Streams.java

package com.google.gson.internal;

import com.google.gson.*;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.*;
import java.io.*;

public final class Streams
{
    private static final class AppendableWriter extends Writer
    {
        static class CurrentWrite
            implements CharSequence
        {

            public int length()
            {
                return chars.length;
            }

            public char charAt(int i)
            {
                return chars[i];
            }

            public CharSequence subSequence(int start, int end)
            {
                return new String(chars, start, end - start);
            }

            char chars[];

            CurrentWrite()
            {
            }
        }


        public void write(char chars[], int offset, int length)
            throws IOException
        {
            currentWrite.chars = chars;
            appendable.append(currentWrite, offset, offset + length);
        }

        public void write(int i)
            throws IOException
        {
            appendable.append((char)i);
        }

        public void flush()
        {
        }

        public void close()
        {
        }

        private final Appendable appendable;
        private final CurrentWrite currentWrite = new CurrentWrite();

        AppendableWriter(Appendable appendable)
        {
            this.appendable = appendable;
        }
    }


    private Streams()
    {
        throw new UnsupportedOperationException();
    }

    public static JsonElement parse(JsonReader reader)
        throws JsonParseException
    {
        boolean isEmpty = true;
        try
        {
            reader.peek();
            isEmpty = false;
            return (JsonElement)TypeAdapters.JSON_ELEMENT.read(reader);
        }
        catch(EOFException e)
        {
            if(isEmpty)
                return JsonNull.INSTANCE;
            else
                throw new JsonSyntaxException(e);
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

    public static void write(JsonElement element, JsonWriter writer)
        throws IOException
    {
        TypeAdapters.JSON_ELEMENT.write(writer, element);
    }

    public static Writer writerForAppendable(Appendable appendable)
    {
        return ((Writer) ((appendable instanceof Writer) ? (Writer)appendable : new AppendableWriter(appendable)));
    }
}
