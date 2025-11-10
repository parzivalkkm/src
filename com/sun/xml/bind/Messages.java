// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package com.sun.xml.bind;

import java.text.MessageFormat;
import java.util.ResourceBundle;

final class Messages extends Enum
{

    public static Messages[] values()
    {
        return (Messages[])$VALUES.clone();
    }

    public static Messages valueOf(String name)
    {
        return (Messages)Enum.valueOf(com/sun/xml/bind/Messages, name);
    }

    private Messages(String s, int i)
    {
        super(s, i);
    }

    public String toString()
    {
        return format(new Object[0]);
    }

    public transient String format(Object args[])
    {
        return MessageFormat.format(rb.getString(name()), args);
    }

    public static final Messages FAILED_TO_INITIALE_DATATYPE_FACTORY;
    private static final ResourceBundle rb = ResourceBundle.getBundle(com/sun/xml/bind/Messages.getName());
    private static final Messages $VALUES[];

    static 
    {
        FAILED_TO_INITIALE_DATATYPE_FACTORY = new Messages("FAILED_TO_INITIALE_DATATYPE_FACTORY", 0);
        $VALUES = (new Messages[] {
            FAILED_TO_INITIALE_DATATYPE_FACTORY
        });
    }
}
