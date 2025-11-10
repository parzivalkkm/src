// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package com.sun.xml.bind.v2.runtime.property;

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
        return (Messages)Enum.valueOf(com/sun/xml/bind/v2/runtime/property/Messages, name);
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

    public static final Messages UNSUBSTITUTABLE_TYPE;
    public static final Messages UNEXPECTED_JAVA_TYPE;
    private static final ResourceBundle rb = ResourceBundle.getBundle(com/sun/xml/bind/v2/runtime/property/Messages.getName());
    private static final Messages $VALUES[];

    static 
    {
        UNSUBSTITUTABLE_TYPE = new Messages("UNSUBSTITUTABLE_TYPE", 0);
        UNEXPECTED_JAVA_TYPE = new Messages("UNEXPECTED_JAVA_TYPE", 1);
        $VALUES = (new Messages[] {
            UNSUBSTITUTABLE_TYPE, UNEXPECTED_JAVA_TYPE
        });
    }
}
