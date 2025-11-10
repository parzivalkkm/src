// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.events;


public class EventException extends RuntimeException
{

    public EventException(short word0, String s)
    {
        super(s);
        code = word0;
    }

    public short code;
    public static final short UNSPECIFIED_EVENT_TYPE_ERR = 0;
}
