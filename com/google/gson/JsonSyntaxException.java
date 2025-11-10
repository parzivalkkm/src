// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonSyntaxException.java

package com.google.gson;


// Referenced classes of package com.google.gson:
//            JsonParseException

public final class JsonSyntaxException extends JsonParseException
{

    public JsonSyntaxException(String msg)
    {
        super(msg);
    }

    public JsonSyntaxException(String msg, Throwable cause)
    {
        super(msg, cause);
    }

    public JsonSyntaxException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 1L;
}
