// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonIOException.java

package com.google.gson;


// Referenced classes of package com.google.gson:
//            JsonParseException

public final class JsonIOException extends JsonParseException
{

    public JsonIOException(String msg)
    {
        super(msg);
    }

    public JsonIOException(String msg, Throwable cause)
    {
        super(msg, cause);
    }

    public JsonIOException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 1L;
}
