// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ToNumberPolicy.java

package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

// Referenced classes of package com.google.gson:
//            ToNumberStrategy, JsonParseException

public abstract class ToNumberPolicy extends Enum
    implements ToNumberStrategy
{

    public static ToNumberPolicy[] values()
    {
        return (ToNumberPolicy[])$VALUES.clone();
    }

    public static ToNumberPolicy valueOf(String name)
    {
        return (ToNumberPolicy)Enum.valueOf(com/google/gson/ToNumberPolicy, name);
    }

    private ToNumberPolicy(String s, int i)
    {
        super(s, i);
    }


    public static final ToNumberPolicy DOUBLE;
    public static final ToNumberPolicy LAZILY_PARSED_NUMBER;
    public static final ToNumberPolicy LONG_OR_DOUBLE;
    public static final ToNumberPolicy BIG_DECIMAL;
    private static final ToNumberPolicy $VALUES[];

    static 
    {
        DOUBLE = new ToNumberPolicy("DOUBLE", 0) {

            public Double readNumber(JsonReader in)
                throws IOException
            {
                return Double.valueOf(in.nextDouble());
            }

            public volatile Number readNumber(JsonReader jsonreader)
                throws IOException
            {
                return readNumber(jsonreader);
            }

        }
;
        LAZILY_PARSED_NUMBER = new ToNumberPolicy("LAZILY_PARSED_NUMBER", 1) {

            public Number readNumber(JsonReader in)
                throws IOException
            {
                return new LazilyParsedNumber(in.nextString());
            }

        }
;
        LONG_OR_DOUBLE = new ToNumberPolicy("LONG_OR_DOUBLE", 2) {

            public Number readNumber(JsonReader in)
                throws IOException, JsonParseException
            {
                String value = in.nextString();
                try
                {
                    return Long.valueOf(Long.parseLong(value));
                }
                catch(NumberFormatException longE) { }
                try
                {
                    Double d = Double.valueOf(value);
                    if((d.isInfinite() || d.isNaN()) && !in.isLenient())
                        throw new MalformedJsonException((new StringBuilder()).append("JSON forbids NaN and infinities: ").append(d).append("; at path ").append(in.getPath()).toString());
                    else
                        return d;
                }
                catch(NumberFormatException doubleE)
                {
                    throw new JsonParseException((new StringBuilder()).append("Cannot parse ").append(value).append("; at path ").append(in.getPath()).toString(), doubleE);
                }
            }

        }
;
        BIG_DECIMAL = new ToNumberPolicy("BIG_DECIMAL", 3) {

            public BigDecimal readNumber(JsonReader in)
                throws IOException
            {
                String value = in.nextString();
                try
                {
                    return new BigDecimal(value);
                }
                catch(NumberFormatException e)
                {
                    throw new JsonParseException((new StringBuilder()).append("Cannot parse ").append(value).append("; at path ").append(in.getPath()).toString(), e);
                }
            }

            public volatile Number readNumber(JsonReader jsonreader)
                throws IOException
            {
                return readNumber(jsonreader);
            }

        }
;
        $VALUES = (new ToNumberPolicy[] {
            DOUBLE, LAZILY_PARSED_NUMBER, LONG_OR_DOUBLE, BIG_DECIMAL
        });
    }
}
