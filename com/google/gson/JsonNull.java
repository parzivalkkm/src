// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonNull.java

package com.google.gson;


// Referenced classes of package com.google.gson:
//            JsonElement

public final class JsonNull extends JsonElement
{

    /**
     * @deprecated Method JsonNull is deprecated
     */

    public JsonNull()
    {
    }

    public JsonNull deepCopy()
    {
        return INSTANCE;
    }

    public int hashCode()
    {
        return com/google/gson/JsonNull.hashCode();
    }

    public boolean equals(Object other)
    {
        return this == other || (other instanceof JsonNull);
    }

    public volatile JsonElement deepCopy()
    {
        return deepCopy();
    }

    public static final JsonNull INSTANCE = new JsonNull();

}
